use crate::dto::pregnancy_dto::{
    CreatePregnancyDto, PregnancyProgressDto, PregnancyResponseDto,
    PregnancyMilestoneDto, UpdatePregnancyDto,
};
use crate::error::AppError;
use crate::repositories::pregnancy_repository::PregnancyRepository;
use chrono::Utc;
use std::sync::Arc;
use uuid::Uuid;

pub struct PregnancyService {
    repository: Arc<PregnancyRepository>,
}

impl PregnancyService {
    pub fn new(repository: Arc<PregnancyRepository>) -> Self {
        Self { repository }
    }

    pub async fn create(&self, family_id: Uuid, dto: CreatePregnancyDto) -> Result<PregnancyResponseDto, AppError> {
        let pregnancy = self.repository.create(family_id, dto).await
            .map_err(|_e| AppError::InternalError)?;

        Ok(PregnancyResponseDto {
            id: pregnancy.id.to_string(),
            family_id: pregnancy.family_id.to_string(),
            mother_name: pregnancy.mother_name,
            expected_due_date: pregnancy.expected_due_date,
            last_period_date: pregnancy.last_period_date,
            status: pregnancy.status,
            created_at: pregnancy.created_at,
            updated_at: pregnancy.updated_at,
        })
    }

    pub async fn get_by_id(&self, id: Uuid) -> Result<PregnancyResponseDto, AppError> {
        let pregnancy = self.repository.find_by_id(id).await
            .map_err(|_e| AppError::InternalError)?
            .ok_or_else(|| AppError::NotFound("Pregnancy not found".to_string()))?;

        Ok(PregnancyResponseDto {
            id: pregnancy.id.to_string(),
            family_id: pregnancy.family_id.to_string(),
            mother_name: pregnancy.mother_name,
            expected_due_date: pregnancy.expected_due_date,
            last_period_date: pregnancy.last_period_date,
            status: pregnancy.status,
            created_at: pregnancy.created_at,
            updated_at: pregnancy.updated_at,
        })
    }

    pub async fn get_by_family_id(&self, family_id: Uuid) -> Result<Vec<PregnancyResponseDto>, AppError> {
        let pregnancies = self.repository.find_by_family_id(family_id).await
            .map_err(|_e| AppError::InternalError)?;

        Ok(pregnancies.into_iter().map(|p| PregnancyResponseDto {
            id: p.id.to_string(),
            family_id: p.family_id.to_string(),
            mother_name: p.mother_name,
            expected_due_date: p.expected_due_date,
            last_period_date: p.last_period_date,
            status: p.status,
            created_at: p.created_at,
            updated_at: p.updated_at,
        }).collect())
    }

    pub async fn get_active_pregnancy(&self, family_id: Uuid) -> Result<Option<PregnancyResponseDto>, AppError> {
        let pregnancy = self.repository.find_active_by_family_id(family_id).await
            .map_err(|_e| AppError::InternalError)?;

        Ok(pregnancy.map(|p| PregnancyResponseDto {
            id: p.id.to_string(),
            family_id: p.family_id.to_string(),
            mother_name: p.mother_name,
            expected_due_date: p.expected_due_date,
            last_period_date: p.last_period_date,
            status: p.status,
            created_at: p.created_at,
            updated_at: p.updated_at,
        }))
    }

    pub async fn update(&self, id: Uuid, dto: UpdatePregnancyDto) -> Result<PregnancyResponseDto, AppError> {
        let pregnancy = self.repository.update(id, dto).await
            .map_err(|_e| AppError::InternalError)?;

        Ok(PregnancyResponseDto {
            id: pregnancy.id.to_string(),
            family_id: pregnancy.family_id.to_string(),
            mother_name: pregnancy.mother_name,
            expected_due_date: pregnancy.expected_due_date,
            last_period_date: pregnancy.last_period_date,
            status: pregnancy.status,
            created_at: pregnancy.created_at,
            updated_at: pregnancy.updated_at,
        })
    }

    pub async fn delete(&self, id: Uuid) -> Result<(), AppError> {
        self.repository.delete(id).await
            .map_err(|_e| AppError::InternalError)?;
        Ok(())
    }

    pub async fn get_progress(&self, id: Uuid) -> Result<PregnancyProgressDto, AppError> {
        let pregnancy = self.repository.find_by_id(id).await
            .map_err(|_e| AppError::InternalError)?
            .ok_or_else(|| AppError::NotFound("Pregnancy not found".to_string()))?;

        let now = Utc::now();
        let due_date = pregnancy.expected_due_date
            .ok_or_else(|| AppError::BadRequest("Due date not set".to_string()))?;

        // Calculate days from due date
        let now_date = now.date_naive();
        let days_elapsed = (now_date - due_date).num_days();
        let days_total = 280;
        let days_remaining = if days_elapsed >= 0 {
            (days_total - days_elapsed as i32).max(0)
        } else {
            days_total + (-days_elapsed) as i32
        };

        let current_week = ((280 - days_remaining) / 7).max(0);
        let progress_percentage = ((days_elapsed.max(0) as f32 / days_total as f32) * 100.0).min(100.0);

        let trimester = match current_week {
            0..=12 => 1,
            13..=26 => 2,
            _ => 3,
        };

        let trimester_week_range = match trimester {
            1 => (1, 12),
            2 => (13, 26),
            _ => (27, 40),
        };

        let milestones = self.get_milestones(current_week);

        Ok(PregnancyProgressDto {
            pregnancy_id: pregnancy.id.to_string(),
            current_week,
            days_remaining,
            progress_percentage,
            trimester,
            trimester_week_range,
            milestones,
        })
    }

    fn get_milestones(&self, current_week: i32) -> Vec<PregnancyMilestoneDto> {
        let all_milestones = vec![
            (4, "Heartbeat begins", "Baby's heart starts beating"),
            (8, "Embryo becomes fetus", "Major development stage reached"),
            (12, "First trimester ends", "Risk of miscarriage decreases"),
            (20, "Gender revealed", "Halfway through pregnancy"),
            (24, "Viability milestone", "Baby may survive outside womb"),
            (28, "Third trimester begins", "Final stretch"),
            (32, "Braxton Hicks", "Practice contractions begin"),
            (37, "Full term", "Baby is now considered full term"),
            (40, "Due date", "Expected delivery date"),
        ];

        all_milestones.into_iter().map(|(week, title, desc)| {
            PregnancyMilestoneDto {
                week,
                title: title.to_string(),
                description: desc.to_string(),
                is_completed: current_week >= week,
            }
        }).collect()
    }
}
