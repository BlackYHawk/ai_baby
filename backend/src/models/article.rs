use sea_orm::entity::prelude::*;
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, DeriveEntityModel, Eq, Serialize, Deserialize)]
#[sea_orm(table_name = "articles")]
pub struct Model {
    #[sea_orm(primary_key)]
    pub id: Uuid,
    pub title: String,
    pub summary: Option<String>,
    pub content: Option<String>,
    pub cover_image_url: Option<String>,
    pub category: Option<String>,
    pub tags: Option<String>,
    pub source: Option<String>,
    pub published_at: Option<ChronoDateTimeUtc>,
    pub created_at: ChronoDateTimeUtc,
}

#[derive(Copy, Clone, Debug, EnumIter, DeriveRelation)]
pub enum Relation {}

impl ActiveModelBehavior for ActiveModel {}

impl From<Model> for crate::dto::article_dto::ArticleResponse {
    fn from(entity: Model) -> Self {
        Self {
            id: entity.id,
            title: entity.title,
            summary: entity.summary,
            content: entity.content,
            cover_image_url: entity.cover_image_url,
            category: entity.category,
            tags: entity.tags,
            source: entity.source,
            published_at: entity.published_at,
            created_at: entity.created_at,
        }
    }
}
