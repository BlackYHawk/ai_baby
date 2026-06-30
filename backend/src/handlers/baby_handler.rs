use serde::Deserialize;
use axum::{
    extract::{Path, State},
    http::StatusCode,
    response::IntoResponse,
    Json,
};
use uuid::Uuid;

use crate::dto::baby_dto::{
    AddCheckupRequest, AddGrowthRecordRequest, AddVaccineRequest, BabyResponse, CheckupResponse,
    CreateBabyRequest, GrowthRecordResponse, UpdateBabyRequest, VaccineResponse,
};
use crate::error::AppError;
use crate::handlers::article_handler::AppState;

#[derive(Debug, Deserialize)]
pub struct FamilyIdPath {
    pub family_id: Uuid,
}

#[derive(Debug, Deserialize)]
pub struct BabyIdPath {
    pub baby_id: Uuid,
}

pub async fn list_babies(
    State(state): State<AppState>,
    Path(FamilyIdPath { family_id }): Path<FamilyIdPath>,
) -> Result<impl IntoResponse, AppError> {
    let babies = crate::services::baby_service::BabyService::get_babies(&state.db, family_id).await?;
    Ok(Json(babies))
}

pub async fn get_baby(
    State(state): State<AppState>,
    Path(BabyIdPath { baby_id }): Path<BabyIdPath>,
) -> Result<impl IntoResponse, AppError> {
    let baby = crate::services::baby_service::BabyService::get_baby(&state.db, baby_id).await?;
    Ok(Json(baby))
}

pub async fn create_baby(
    State(state): State<AppState>,
    Path(FamilyIdPath { family_id }): Path<FamilyIdPath>,
    Json(req): Json<CreateBabyRequest>,
) -> Result<impl IntoResponse, AppError> {
    let baby = crate::services::baby_service::BabyService::create_baby(
        &state.db,
        family_id,
        req.name,
        req.birth_date,
        req.gender,
        req.avatar_url,
    )
    .await?;
    Ok((StatusCode::CREATED, Json(baby)))
}

pub async fn update_baby(
    State(state): State<AppState>,
    Path(BabyIdPath { baby_id }): Path<BabyIdPath>,
    Json(req): Json<UpdateBabyRequest>,
) -> Result<impl IntoResponse, AppError> {
    let baby = crate::services::baby_service::BabyService::update_baby(
        &state.db,
        baby_id,
        req.name,
        req.birth_date,
        req.gender,
        req.avatar_url,
    )
    .await?;
    Ok(Json(baby))
}

pub async fn delete_baby(
    State(state): State<AppState>,
    Path(BabyIdPath { baby_id }): Path<BabyIdPath>,
) -> Result<impl IntoResponse, AppError> {
    crate::services::baby_service::BabyService::delete_baby(&state.db, baby_id).await?;
    Ok(StatusCode::NO_CONTENT)
}

pub async fn list_growth_records(
    State(state): State<AppState>,
    Path(BabyIdPath { baby_id }): Path<BabyIdPath>,
) -> Result<impl IntoResponse, AppError> {
    let records =
        crate::services::baby_service::BabyService::get_growth_records(&state.db, baby_id).await?;
    Ok(Json(records))
}

pub async fn add_growth_record(
    State(state): State<AppState>,
    Path(BabyIdPath { baby_id }): Path<BabyIdPath>,
    Json(req): Json<AddGrowthRecordRequest>,
) -> Result<impl IntoResponse, AppError> {
    let record =
        crate::services::baby_service::BabyService::add_growth_record(&state.db, baby_id, req).await?;
    Ok((StatusCode::CREATED, Json(record)))
}

pub async fn list_vaccines(
    State(state): State<AppState>,
    Path(BabyIdPath { baby_id }): Path<BabyIdPath>,
) -> Result<impl IntoResponse, AppError> {
    let vaccines =
        crate::services::baby_service::BabyService::get_vaccines(&state.db, baby_id).await?;
    Ok(Json(vaccines))
}

pub async fn add_vaccine(
    State(state): State<AppState>,
    Path(BabyIdPath { baby_id }): Path<BabyIdPath>,
    Json(req): Json<AddVaccineRequest>,
) -> Result<impl IntoResponse, AppError> {
    let vaccine =
        crate::services::baby_service::BabyService::add_vaccine(&state.db, baby_id, req).await?;
    Ok((StatusCode::CREATED, Json(vaccine)))
}

pub async fn list_checkups(
    State(state): State<AppState>,
    Path(BabyIdPath { baby_id }): Path<BabyIdPath>,
) -> Result<impl IntoResponse, AppError> {
    let checkups =
        crate::services::baby_service::BabyService::get_checkups(&state.db, baby_id).await?;
    Ok(Json(checkups))
}

pub async fn add_checkup(
    State(state): State<AppState>,
    Path(BabyIdPath { baby_id }): Path<BabyIdPath>,
    Json(req): Json<AddCheckupRequest>,
) -> Result<impl IntoResponse, AppError> {
    let checkup =
        crate::services::baby_service::BabyService::add_checkup(&state.db, baby_id, req).await?;
    Ok((StatusCode::CREATED, Json(checkup)))
}
