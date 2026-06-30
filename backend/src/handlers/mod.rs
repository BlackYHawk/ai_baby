pub mod auth_handler;
pub mod family_handler;
pub mod baby_handler;
pub mod pregnancy_handler;
pub mod article_handler;

pub mod reminder_handler {
    use axum::{
        extract::{Path, Query, State},
        http::StatusCode,
        response::IntoResponse,
        Json,
    };
    use std::sync::Arc;
    use uuid::Uuid;
    use crate::dto::reminder_dto::*;
    use crate::error::{AppError, Result};

    #[derive(Clone)]
    pub struct AppState {
        pub reminder_service: Arc<crate::services::reminder_service::ReminderService>,
    }

    pub async fn list_reminders(
        State(state): State<AppState>,
        Query(query): Query<ReminderQueryDto>,
    ) -> std::result::Result<impl IntoResponse, AppError> {
        let family_id = query.family_id.clone().unwrap_or_default();
        let family_uuid = Uuid::parse_str(&family_id)
            .map_err(|_| AppError::BadRequest("Invalid family_id format".to_string()))?;
        let reminders = if let Some(is_completed) = query.is_completed {
            if !is_completed {
                state.reminder_service.list_pending(family_uuid).await?
            } else {
                state.reminder_service.list_by_family(family_uuid).await?
            }
        } else {
            state.reminder_service.list_by_family(family_uuid).await?
        };
        Ok(Json(reminders))
    }

    pub async fn create_reminder(
        State(state): State<AppState>,
        Json(dto): Json<CreateReminderRequest>,
    ) -> std::result::Result<impl IntoResponse, AppError> {
        let reminder = state.reminder_service.create(dto).await?;
        Ok((StatusCode::CREATED, Json(reminder)))
    }

    pub async fn get_reminder(
        State(state): State<AppState>,
        Path(id): Path<String>,
    ) -> std::result::Result<impl IntoResponse, AppError> {
        let id = Uuid::parse_str(&id)
            .map_err(|_| AppError::BadRequest("Invalid id format".to_string()))?;
        let reminder = state.reminder_service.get_by_id(id).await?;
        Ok(Json(reminder))
    }

    pub async fn update_reminder(
        State(state): State<AppState>,
        Path(id): Path<String>,
        Json(dto): Json<UpdateReminderRequest>,
    ) -> std::result::Result<impl IntoResponse, AppError> {
        let id = Uuid::parse_str(&id)
            .map_err(|_| AppError::BadRequest("Invalid id format".to_string()))?;
        let reminder = state.reminder_service.update(id, dto).await?;
        Ok(Json(reminder))
    }

    pub async fn delete_reminder(
        State(state): State<AppState>,
        Path(id): Path<String>,
    ) -> std::result::Result<impl IntoResponse, AppError> {
        let id = Uuid::parse_str(&id)
            .map_err(|_| AppError::BadRequest("Invalid id format".to_string()))?;
        state.reminder_service.delete(id).await?;
        Ok(StatusCode::NO_CONTENT)
    }

    pub async fn complete_reminder(
        State(state): State<AppState>,
        Path(id): Path<String>,
    ) -> std::result::Result<impl IntoResponse, AppError> {
        let id = Uuid::parse_str(&id)
            .map_err(|_| AppError::BadRequest("Invalid id format".to_string()))?;
        let reminder = state.reminder_service.complete(id).await?;
        Ok(Json(reminder))
    }
}
