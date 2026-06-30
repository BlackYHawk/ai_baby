use axum::{
    extract::{Path, Query, State},
    http::StatusCode,
    response::IntoResponse,
    routing::{delete as db_delete, get, post, put},
    Json, Router,
};
use std::sync::Arc;
use uuid::Uuid;

use crate::dto::pregnancy_dto::{
    CreatePregnancyDto, PregnancyQueryDto, UpdatePregnancyDto,
};
use crate::error::AppError;
use crate::services::pregnancy_service::PregnancyService;

#[derive(Clone)]
pub struct PregnancyState {
    pub service: Arc<PregnancyService>,
}

pub async fn create(
    State(state): State<PregnancyState>,
    Json(dto): Json<CreatePregnancyDto>,
) -> impl IntoResponse {
    let family_id = match dto.family_id {
        Some(id) => id,
        None => return Err(AppError::BadRequest("family_id required".to_string())),
    };
    let pregnancy = match state.service.create(family_id, dto).await {
        Ok(p) => p,
        Err(e) => return Err(e),
    };
    Ok((StatusCode::CREATED, Json(pregnancy)))
}

pub async fn list(
    State(state): State<PregnancyState>,
    Query(query): Query<PregnancyQueryDto>,
) -> impl IntoResponse {
    let family_id = match query.family_id {
        Some(id) => id,
        None => return Err(AppError::BadRequest("family_id required".to_string())),
    };
    let pregnancies = match state.service.get_by_family_id(family_id).await {
        Ok(p) => p,
        Err(e) => return Err(e),
    };
    Ok(Json(pregnancies))
}

pub async fn get_active(
    State(state): State<PregnancyState>,
    Query(query): Query<PregnancyQueryDto>,
) -> impl IntoResponse {
    let family_id = match query.family_id {
        Some(id) => id,
        None => return Err(AppError::BadRequest("family_id required".to_string())),
    };
    let pregnancy = match state.service.get_active_pregnancy(family_id).await {
        Ok(p) => p,
        Err(e) => return Err(e),
    };
    Ok(Json(pregnancy))
}

pub async fn get_by_id(
    State(state): State<PregnancyState>,
    Path(id): Path<String>,
) -> impl IntoResponse {
    let id = match Uuid::parse_str(&id) {
        Ok(id) => id,
        Err(_) => return Err(AppError::BadRequest("Invalid UUID".to_string())),
    };
    let pregnancy = match state.service.get_by_id(id).await {
        Ok(p) => p,
        Err(e) => return Err(e),
    };
    Ok(Json(pregnancy))
}

pub async fn update(
    State(state): State<PregnancyState>,
    Path(id): Path<String>,
    Json(dto): Json<UpdatePregnancyDto>,
) -> impl IntoResponse {
    let id = match Uuid::parse_str(&id) {
        Ok(id) => id,
        Err(_) => return Err(AppError::BadRequest("Invalid UUID".to_string())),
    };
    let pregnancy = match state.service.update(id, dto).await {
        Ok(p) => p,
        Err(e) => return Err(e),
    };
    Ok(Json(pregnancy))
}

pub async fn delete(
    State(state): State<PregnancyState>,
    Path(id): Path<String>,
) -> impl IntoResponse {
    let id = match Uuid::parse_str(&id) {
        Ok(id) => id,
        Err(_) => return Err(AppError::BadRequest("Invalid UUID".to_string())),
    };
    match state.service.delete(id).await {
        Ok(_) => Ok(StatusCode::NO_CONTENT),
        Err(e) => Err(e),
    }
}

pub async fn get_progress(
    State(state): State<PregnancyState>,
    Path(id): Path<String>,
) -> impl IntoResponse {
    let id = match Uuid::parse_str(&id) {
        Ok(id) => id,
        Err(_) => return Err(AppError::BadRequest("Invalid UUID".to_string())),
    };
    let progress = match state.service.get_progress(id).await {
        Ok(p) => p,
        Err(e) => return Err(e),
    };
    Ok(Json(progress))
}

pub fn routes(service: Arc<PregnancyService>) -> Router {
    Router::new()
        .route("/api/v1/pregnancies", post(create))
        .route("/api/v1/pregnancies", get(list))
        .route("/api/v1/pregnancies/active", get(get_active))
        .route("/api/v1/pregnancies/:id", get(get_by_id))
        .route("/api/v1/pregnancies/:id", put(update))
        .route("/api/v1/pregnancies/:id", db_delete(delete))
        .route("/api/v1/pregnancies/:id/progress", get(get_progress))
        .with_state(PregnancyState { service })
}
