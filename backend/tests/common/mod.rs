//! Common test utilities and types

use serde::{Deserialize, Serialize};
use uuid::Uuid;

/// Path parameter for family_id
#[derive(Debug, Deserialize)]
pub struct FamilyIdPath {
    pub family_id: Uuid,
}

/// Path parameter for baby_id
#[derive(Debug, Deserialize)]
pub struct BabyIdPath {
    pub id: Uuid,
}

/// Request to create a baby
#[derive(Debug, Deserialize)]
pub struct CreateBabyRequest {
    pub family_id: Uuid,
    pub name: String,
    #[serde(default)]
    pub birth_date: Option<String>,
    #[serde(default)]
    pub gender: Option<String>,
    #[serde(default)]
    pub avatar_url: Option<String>,
}

/// Request to update a baby
#[derive(Debug, Deserialize)]
pub struct UpdateBabyRequest {
    #[serde(default)]
    pub name: Option<String>,
    #[serde(default)]
    pub birth_date: Option<String>,
    #[serde(default)]
    pub gender: Option<String>,
    #[serde(default)]
    pub avatar_url: Option<String>,
}

/// Request to add a growth record
#[derive(Debug, Deserialize)]
pub struct AddGrowthRecordRequest {
    pub record_date: String,
    #[serde(default)]
    pub height_cm: Option<f32>,
    #[serde(default)]
    pub weight_kg: Option<f32>,
    #[serde(default)]
    pub head_circumference: Option<f32>,
    #[serde(default)]
    pub notes: Option<String>,
}

/// Request to add a vaccine record
#[derive(Debug, Deserialize)]
pub struct AddVaccineRequest {
    pub vaccine_name: String,
    pub vaccine_date: String,
    #[serde(default)]
    pub dose_number: Option<String>,
    #[serde(default)]
    pub batch_no: Option<String>,
    #[serde(default)]
    pub hospital: Option<String>,
    #[serde(default)]
    pub notes: Option<String>,
}

/// Request to add a checkup record
#[derive(Debug, Deserialize)]
pub struct AddCheckupRequest {
    pub checkup_date: String,
    #[serde(default)]
    pub age_months: Option<i32>,
    #[serde(default)]
    pub weight_kg: Option<f32>,
    #[serde(default)]
    pub height_cm: Option<f32>,
    #[serde(default)]
    pub head_circumference: Option<f32>,
    #[serde(default)]
    pub development_status: Option<String>,
    #[serde(default)]
    pub doctor_name: Option<String>,
    #[serde(default)]
    pub hospital: Option<String>,
    #[serde(default)]
    pub notes: Option<String>,
}

/// Baby response
#[derive(Debug, Serialize)]
pub struct BabyResponse {
    pub id: Uuid,
    pub family_id: Uuid,
    pub name: String,
    pub birth_date: Option<String>,
    pub gender: Option<String>,
    pub avatar_url: Option<String>,
    pub created_at: String,
    pub updated_at: String,
}

/// Growth record response
#[derive(Debug, Serialize)]
pub struct GrowthRecordResponse {
    pub id: Uuid,
    pub baby_id: Uuid,
    pub record_date: String,
    pub height_cm: Option<f32>,
    pub weight_kg: Option<f32>,
    pub head_circumference: Option<f32>,
    pub notes: Option<String>,
    pub created_at: String,
}

/// Vaccine response
#[derive(Debug, Serialize)]
pub struct VaccineResponse {
    pub id: Uuid,
    pub baby_id: Uuid,
    pub vaccine_name: String,
    pub vaccine_date: String,
    pub dose_number: Option<String>,
    pub batch_no: Option<String>,
    pub hospital: Option<String>,
    pub notes: Option<String>,
    pub created_at: String,
}

/// Checkup response
#[derive(Debug, Serialize)]
pub struct CheckupResponse {
    pub id: Uuid,
    pub baby_id: Uuid,
    pub checkup_date: String,
    pub age_months: Option<i32>,
    pub weight_kg: Option<f32>,
    pub height_cm: Option<f32>,
    pub head_circumference: Option<f32>,
    pub development_status: Option<String>,
    pub doctor_name: Option<String>,
    pub hospital: Option<String>,
    pub notes: Option<String>,
    pub created_at: String,
}
