use sea_orm::DatabaseConnection;
use uuid::Uuid;

use crate::dto::article_dto::{ArticleQuery, ArticleResponse, ArticleListResponse, CreateArticleRequest, UpdateArticleRequest};
use crate::repositories::article_repository::ArticleRepository;
use crate::error::Result;

pub struct ArticleService {
    repository: ArticleRepository,
}

impl ArticleService {
    pub fn new(db: DatabaseConnection) -> Self {
        Self {
            repository: ArticleRepository::new(db),
        }
    }

    pub async fn get_articles(&self, query: ArticleQuery) -> Result<ArticleListResponse> {
        let page = query.page.unwrap_or(1);
        let limit = query.limit.unwrap_or(20);

        let (articles, total) = self.repository.find_all(&query).await?;
        Ok(ArticleListResponse::new(articles, total, page, limit))
    }

    pub async fn get_article_by_id(&self, id: Uuid) -> Result<Option<ArticleResponse>> {
        self.repository.find_by_id(id).await
    }

    pub async fn get_daily_article(&self) -> Result<Option<ArticleResponse>> {
        self.repository.find_daily().await
    }

    pub async fn get_articles_by_category(&self, category: String, page: Option<u32>, limit: Option<u32>) -> Result<ArticleListResponse> {
        let query = ArticleQuery {
            category: Some(category),
            page,
            limit,
        };
        let (articles, total) = self.repository.find_all(&query).await?;
        Ok(ArticleListResponse::new(articles, total, page.unwrap_or(1), limit.unwrap_or(20)))
    }

    pub async fn create_article(&self, req: CreateArticleRequest) -> Result<ArticleResponse> {
        self.repository.create(req).await
    }

    pub async fn update_article(&self, id: Uuid, req: UpdateArticleRequest) -> Result<ArticleResponse> {
        self.repository.update(id, req).await
    }

    pub async fn delete_article(&self, id: Uuid) -> Result<()> {
        self.repository.delete(id).await
    }
}
