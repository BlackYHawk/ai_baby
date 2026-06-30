use axum::{
    extract::{Path, Query, State},
    http::StatusCode,
    response::IntoResponse,
    Json,
};
use uuid::Uuid;
use std::sync::Arc;
use crate::dto::reminder_dto::{
    CreateReminderDto, ReminderResponseDto, ReminderQueryDto, UpdateReminderDto,
};
use crate::error::AppError;
use crate::services::reminder_service::ReminderService;

#[derive(Clone)]
pub struct AppState {
    pub reminder_service: Arc<ReminderService>,
}

pub async fn list_reminders(
    State(state): State<AppState>,
    Query(query): Query<ReminderQueryDto>,
) -> Result<impl IntoResponse, AppError> {
    let reminders = if let Some(is_completed) = query.is_completed {
        if !is_completed {
            state.reminder_service.list_pending(query.family_id).await?
        } else {
            state.reminder_service.list_by_family(query.family_id).await?
        }
    } else {
        state.reminder_service.list_by_family(query.family_id).await?
    };

    Ok(Json(reminders))
}

pub async fn create_reminder(
    State(state): State<AppState>,
    Json(dto): Json<CreateReminderDto>,
) -> Result<impl IntoResponse, AppError> {
    let reminder = state.reminder_service.create(dto).await?;
    Ok((StatusCode::CREATED, Json(reminder)))
}

pub async fn get_reminder(
    State(state): State<AppState>,
    Path(id): Path<Uuid>,
) -> Result<impl IntoResponse, AppError> {
    let reminder = state.reminder_service.get_by_id(id).await?;
    Ok(Json(reminder))
}

pub async fn update_reminder(
    State(state): State<AppState>,
    Path(id): Path<Uuid>,
    Json(dto): Json<UpdateReminderDto>,
) -> Result<impl IntoResponse, AppError> {
    let reminder = state.reminder_service.update(id, dto).await?;
    Ok(Json(reminder))
}

pub async fn delete_reminder(
    State(state): State<AppState>,
    Path(id): Path<Uuid>,
) -> Result<impl IntoResponse, AppError> {
    state.reminder_service.delete(id).await?;
    Ok(StatusCode::NO_CONTENT)
}

pub async fn complete_reminder(
    State(state): State<AppState>,
    Path(id): Path<Uuid>,
) -> Result<impl IntoResponse, AppError> {
    let reminder = state.reminder_service.complete(id).await?;
    Ok(Json(reminder))
}
