use serde::{Deserialize, Serialize};
use sea_orm::entity::prelude::ChronoDateTimeUtc;
use uuid::Uuid;

use crate::dto::baby_dto::ApiResponse;

#[derive(Debug, Clone, Serialize, Deserialize)]
pub struct ArticleQuery {
    pub category: Option<String>,
    pub page: Option<u32>,
    pub limit: Option<u32>,
}

impl Default for ArticleQuery {
    fn default() -> Self {
        Self {
            category: None,
            page: Some(1),
            limit: Some(20),
        }
    }
}

#[derive(Debug, Clone, Serialize, Deserialize)]
pub struct ArticleResponse {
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

#[derive(Debug, Clone, Serialize, Deserialize)]
pub struct ArticleListResponse {
    pub articles: Vec<ArticleResponse>,
    pub total: i64,
    pub page: u32,
    pub limit: u32,
}

impl ArticleListResponse {
    pub fn new(articles: Vec<ArticleResponse>, total: i64, page: u32, limit: u32) -> Self {
        Self {
            articles,
            total,
            page,
            limit,
        }
    }
}

#[derive(Debug, Clone, Serialize, Deserialize)]
pub struct CreateArticleRequest {
    pub title: String,
    pub summary: Option<String>,
    pub content: Option<String>,
    pub cover_image_url: Option<String>,
    pub category: Option<String>,
    pub tags: Option<String>,
    pub source: Option<String>,
}

#[derive(Debug, Clone, Serialize, Deserialize)]
pub struct UpdateArticleRequest {
    pub title: Option<String>,
    pub summary: Option<String>,
    pub content: Option<String>,
    pub cover_image_url: Option<String>,
    pub category: Option<String>,
    pub tags: Option<String>,
    pub source: Option<String>,
}

pub type ArticleApiResponse<T> = ApiResponse<T>;
