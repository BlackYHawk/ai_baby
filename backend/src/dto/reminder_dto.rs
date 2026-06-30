use serde::{Deserialize, Serialize};
use chrono::{DateTime, Utc};

#[derive(Debug, Default, Clone, Serialize, Deserialize)]
pub struct ReminderDto {
    pub id: String,
    pub family_id: String,
    pub reminder_type: String,
    pub title: String,
    pub scheduled_at: DateTime<Utc>,
    pub is_completed: bool,
    pub metadata: serde_json::Value,
    pub created_at: DateTime<Utc>,
}

#[derive(Debug, Deserialize)]
pub struct CreateReminderRequest {
    pub family_id: String,
    pub reminder_type: String,
    pub title: String,
    pub scheduled_at: DateTime<Utc>,
    pub metadata: Option<serde_json::Value>,
}

#[derive(Debug, Deserialize)]
pub struct UpdateReminderRequest {
    pub reminder_type: Option<String>,
    pub title: Option<String>,
    pub scheduled_at: Option<DateTime<Utc>>,
    pub is_completed: Option<bool>,
    pub metadata: Option<serde_json::Value>,
}

#[derive(Debug, Deserialize)]
pub struct ReminderQueryDto {
    pub family_id: Option<String>,
    pub is_completed: Option<bool>,
}
