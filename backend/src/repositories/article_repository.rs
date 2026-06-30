use sea_orm::entity::prelude::*;
use sea_orm::{DatabaseConnection, EntityTrait, QueryFilter, QuerySelect, Condition, QueryOrder, Set, Order};
use uuid::Uuid;

use crate::models::article::Entity as ArticleEntity;
use crate::models::article::Column as ArticleColumn;
use crate::dto::article_dto::{ArticleQuery, ArticleResponse, CreateArticleRequest, UpdateArticleRequest};
use crate::error::{AppError, Result};

pub struct ArticleRepository {
    db: DatabaseConnection,
}

impl ArticleRepository {
    pub fn new(db: DatabaseConnection) -> Self {
        Self { db }
    }

    pub async fn find_all(&self, query: &ArticleQuery) -> Result<(Vec<ArticleResponse>, i64)> {
        let page = query.page.unwrap_or(1).max(1);
        let limit = query.limit.unwrap_or(20).min(100);
        let offset = (page - 1) * limit;

        let mut condition = Condition::all();
        if let Some(ref category) = query.category {
            condition = condition.add(ArticleColumn::Category.eq(category));
        }

        let articles: Vec<crate::models::article::Model> = ArticleEntity::find()
            .filter(condition.clone())
            .order_by(ArticleColumn::CreatedAt, Order::Desc)
            .offset(offset as u64)
            .limit(limit as u64)
            .all(&self.db)
            .await?;

        let total = ArticleEntity::find()
            .filter(condition)
            .count(&self.db)
            .await?;

        let responses: Vec<ArticleResponse> = articles.into_iter().map(ArticleResponse::from).collect();
        Ok((responses, total as i64))
    }

    pub async fn find_by_id(&self, id: Uuid) -> Result<Option<ArticleResponse>> {
        let article = ArticleEntity::find_by_id(id).one(&self.db).await?;
        Ok(article.map(ArticleResponse::from))
    }

    pub async fn find_daily(&self) -> Result<Option<ArticleResponse>> {
        let article: Option<crate::models::article::Model> = ArticleEntity::find()
            .filter(ArticleColumn::Tags.like("%daily%"))
            .order_by(ArticleColumn::PublishedAt, Order::Desc)
            .limit(1)
            .one(&self.db)
            .await?;
        Ok(article.map(ArticleResponse::from))
    }

    pub async fn create(&self, req: CreateArticleRequest) -> Result<ArticleResponse> {
        let active_model = crate::models::article::ActiveModel {
            id: Set(Uuid::new_v4()),
            title: Set(req.title),
            summary: Set(req.summary),
            content: Set(req.content),
            cover_image_url: Set(req.cover_image_url),
            category: Set(req.category),
            tags: Set(req.tags),
            source: Set(req.source),
            published_at: Set(None),
            created_at: Set(chrono::Utc::now()),
        };

        let result = active_model.insert(&self.db).await?;
        let article = ArticleEntity::find_by_id(result.id).one(&self.db).await?;
        article.map(ArticleResponse::from).ok_or(AppError::InternalError)
    }

    pub async fn update(&self, id: Uuid, req: UpdateArticleRequest) -> Result<ArticleResponse> {
        let article = ArticleEntity::find_by_id(id).one(&self.db).await?
            .ok_or_else(|| AppError::NotFound("Article not found".to_string()))?;

        let mut active_model: crate::models::article::ActiveModel = article.into();

        if let Some(title) = req.title {
            active_model.title = Set(title);
        }
        if let Some(summary) = req.summary {
            active_model.summary = Set(Some(summary));
        }
        if let Some(content) = req.content {
            active_model.content = Set(Some(content));
        }
        if let Some(cover_image_url) = req.cover_image_url {
            active_model.cover_image_url = Set(Some(cover_image_url));
        }
        if let Some(category) = req.category {
            active_model.category = Set(Some(category));
        }
        if let Some(tags) = req.tags {
            active_model.tags = Set(Some(tags));
        }
        if let Some(source) = req.source {
            active_model.source = Set(Some(source));
        }

        let result = active_model.update(&self.db).await?;
        let updated = ArticleEntity::find_by_id(result.id).one(&self.db).await?;
        updated.map(ArticleResponse::from).ok_or(AppError::InternalError)
    }

    pub async fn delete(&self, id: Uuid) -> Result<()> {
        let article = ArticleEntity::find_by_id(id).one(&self.db).await?
            .ok_or_else(|| AppError::NotFound("Article not found".to_string()))?;

        let active_model: crate::models::article::ActiveModel = article.into();
        active_model.delete(&self.db).await?;
        Ok(())
    }
}
