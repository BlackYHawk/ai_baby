use serde::{Deserialize, Serialize};
use chrono::{DateTime, Utc, NaiveDate};
use uuid::Uuid;

#[derive(Debug, Clone, Serialize, Deserialize)]
pub struct CreatePregnancyDto {
    pub family_id: Option<Uuid>,
    pub mother_name: String,
    pub expected_due_date: Option<NaiveDate>,
    pub last_period_date: Option<NaiveDate>,
    pub status: Option<String>,
}

#[derive(Debug, Clone, Serialize, Deserialize)]
pub struct UpdatePregnancyDto {
    pub expected_due_date: Option<NaiveDate>,
    pub last_period_date: Option<NaiveDate>,
    pub status: Option<String>,
}

#[derive(Debug, Clone, Serialize, Deserialize)]
pub struct PregnancyResponseDto {
    pub id: String,
    pub family_id: String,
    pub mother_name: String,
    pub expected_due_date: Option<NaiveDate>,
    pub last_period_date: Option<NaiveDate>,
    pub status: String,
    pub created_at: DateTime<Utc>,
    pub updated_at: DateTime<Utc>,
}

#[derive(Debug, Clone, Serialize, Deserialize)]
pub struct PregnancyProgressDto {
    pub pregnancy_id: String,
    pub current_week: i32,
    pub days_remaining: i32,
    pub progress_percentage: f32,
    pub trimester: i32,
    pub trimester_week_range: (i32, i32),
    pub milestones: Vec<PregnancyMilestoneDto>,
}

#[derive(Debug, Clone, Serialize, Deserialize)]
pub struct PregnancyMilestoneDto {
    pub week: i32,
    pub title: String,
    pub description: String,
    pub is_completed: bool,
}

#[derive(Debug, Clone, Serialize, Deserialize)]
pub struct PregnancyQueryDto {
    pub family_id: Option<Uuid>,
    pub status: Option<String>,
}
