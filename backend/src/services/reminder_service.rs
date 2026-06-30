use crate::dto::reminder_dto::{
    CreateReminderRequest, ReminderDto, UpdateReminderRequest,
};
use crate::error::AppError;
use crate::repositories::reminder_repository::ReminderRepository;
use std::sync::Arc;
use uuid::Uuid;

pub struct ReminderService {
    repository: Arc<ReminderRepository>,
}

impl ReminderService {
    pub fn new(repository: Arc<ReminderRepository>) -> Self {
        Self { repository }
    }

    pub async fn create(&self, dto: CreateReminderRequest) -> Result<ReminderDto, AppError> {
        let reminder = self.repository.create(dto).await
            .map_err(|e| AppError::InternalError)?;

        Ok(ReminderDto {
            id: reminder.id.to_string(),
            family_id: reminder.family_id.to_string(),
            reminder_type: reminder.reminder_type,
            title: reminder.title,
            scheduled_at: reminder.scheduled_at,
            is_completed: reminder.is_completed,
            metadata: reminder.metadata,
            created_at: reminder.created_at,
        })
    }

    pub async fn get_by_id(&self, id: Uuid) -> Result<ReminderDto, AppError> {
        let reminder = self.repository.find_by_id(id).await
            .map_err(|e| AppError::InternalError)?
            .ok_or_else(|| AppError::NotFound("Reminder not found".to_string()))?;

        Ok(ReminderDto {
            id: reminder.id.to_string(),
            family_id: reminder.family_id.to_string(),
            reminder_type: reminder.reminder_type,
            title: reminder.title,
            scheduled_at: reminder.scheduled_at,
            is_completed: reminder.is_completed,
            metadata: reminder.metadata,
            created_at: reminder.created_at,
        })
    }

    pub async fn list_by_family(&self, family_id: Uuid) -> Result<Vec<ReminderDto>, AppError> {
        let reminders = self.repository.find_by_family_id(family_id).await
            .map_err(|e| AppError::InternalError)?;

        Ok(reminders.into_iter().map(|r| ReminderDto {
            id: r.id.to_string(),
            family_id: r.family_id.to_string(),
            reminder_type: r.reminder_type,
            title: r.title,
            scheduled_at: r.scheduled_at,
            is_completed: r.is_completed,
            metadata: r.metadata,
            created_at: r.created_at,
        }).collect())
    }

    pub async fn list_pending(&self, family_id: Uuid) -> Result<Vec<ReminderDto>, AppError> {
        let reminders = self.repository.find_pending_by_family(family_id).await
            .map_err(|e| AppError::InternalError)?;

        Ok(reminders.into_iter().map(|r| ReminderDto {
            id: r.id.to_string(),
            family_id: r.family_id.to_string(),
            reminder_type: r.reminder_type,
            title: r.title,
            scheduled_at: r.scheduled_at,
            is_completed: r.is_completed,
            metadata: r.metadata,
            created_at: r.created_at,
        }).collect())
    }

    pub async fn update(&self, id: Uuid, dto: UpdateReminderRequest) -> Result<ReminderDto, AppError> {
        let reminder = self.repository.update(id, dto).await
            .map_err(|e| AppError::InternalError)?;

        Ok(ReminderDto {
            id: reminder.id.to_string(),
            family_id: reminder.family_id.to_string(),
            reminder_type: reminder.reminder_type,
            title: reminder.title,
            scheduled_at: reminder.scheduled_at,
            is_completed: reminder.is_completed,
            metadata: reminder.metadata,
            created_at: reminder.created_at,
        })
    }

    pub async fn complete(&self, id: Uuid) -> Result<ReminderDto, AppError> {
        let reminder = self.repository.mark_completed(id).await
            .map_err(|e| AppError::InternalError)?;

        Ok(ReminderDto {
            id: reminder.id.to_string(),
            family_id: reminder.family_id.to_string(),
            reminder_type: reminder.reminder_type,
            title: reminder.title,
            scheduled_at: reminder.scheduled_at,
            is_completed: reminder.is_completed,
            metadata: reminder.metadata,
            created_at: reminder.created_at,
        })
    }

    pub async fn delete(&self, id: Uuid) -> Result<(), AppError> {
        self.repository.delete(id).await
            .map_err(|e| AppError::InternalError)?;
        Ok(())
    }
}
