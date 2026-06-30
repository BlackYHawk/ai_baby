use axum::{
    extract::{Path, Query, State},
    http::StatusCode,
    response::IntoResponse,
    Json,
};
use sea_orm::DatabaseConnection;
use uuid::Uuid;

use crate::dto::article_dto::{ArticleQuery, ArticleListResponse, CreateArticleRequest, UpdateArticleRequest};
use crate::dto::baby_dto::ApiResponse;
use crate::services::article_service::ArticleService;
use crate::error::AppError;

#[derive(Clone)]
pub struct AppState {
    pub db: DatabaseConnection,
}

pub async fn list_articles(
    State(db): State<DatabaseConnection>,
    Query(query): Query<ArticleQuery>,
) -> Result<impl IntoResponse, AppError> {
    let service = ArticleService::new(db);
    let result = service.get_articles(query).await?;
    Ok(Json(ApiResponse::success(result)))
}

pub async fn get_article(
    State(db): State<DatabaseConnection>,
    Path(id): Path<Uuid>,
) -> Result<impl IntoResponse, AppError> {
    let service = ArticleService::new(db);
    let article = service.get_article_by_id(id).await?;
    match article {
        Some(a) => Ok(Json(ApiResponse::success(a))),
        None => Err(AppError::NotFound("Article not found".to_string())),
    }
}

pub async fn get_daily(
    State(db): State<DatabaseConnection>,
) -> Result<impl IntoResponse, AppError> {
    let service = ArticleService::new(db);
    let article = service.get_daily_article().await?;
    match article {
        Some(a) => Ok(Json(ApiResponse::success(a))),
        None => Err(AppError::NotFound("Daily article not found".to_string())),
    }
}

pub async fn create_article(
    State(db): State<DatabaseConnection>,
    Json(req): Json<CreateArticleRequest>,
) -> Result<impl IntoResponse, AppError> {
    let service = ArticleService::new(db);
    let article = service.create_article(req).await?;
    Ok((StatusCode::CREATED, Json(ApiResponse::success(article))))
}

pub async fn update_article(
    State(db): State<DatabaseConnection>,
    Path(id): Path<Uuid>,
    Json(req): Json<UpdateArticleRequest>,
) -> Result<impl IntoResponse, AppError> {
    let service = ArticleService::new(db);
    let article = service.update_article(id, req).await?;
    Ok(Json(ApiResponse::success(article)))
}

pub async fn delete_article(
    State(db): State<DatabaseConnection>,
    Path(id): Path<Uuid>,
) -> Result<impl IntoResponse, AppError> {
    let service = ArticleService::new(db);
    service.delete_article(id).await?;
    Ok(StatusCode::NO_CONTENT)
}

pub async fn list_categories(
    State(db): State<DatabaseConnection>,
) -> Result<impl IntoResponse, AppError> {
    let categories = vec![
        "孕期指南", "宝宝护理", "营养辅食", "健康科普", "早教启蒙", "产后恢复"
    ];
    Ok(Json(ApiResponse::success(categories)))
}

pub async fn get_recommended(
    State(db): State<DatabaseConnection>,
    Query(query): Query<ArticleQuery>,
) -> Result<impl IntoResponse, AppError> {
    let service = ArticleService::new(db);
    let result = service.get_articles(query).await?;
    Ok(Json(ApiResponse::success(result)))
}
