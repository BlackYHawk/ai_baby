use serde::{Deserialize, Serialize};
use uuid::Uuid;

#[derive(Debug, Deserialize)]
pub struct CreateBabyRequest {
    pub family_id: Uuid,
    pub name: String,
    pub birth_date: Option<String>,
    pub gender: Option<String>,
    pub avatar_url: Option<String>,
}

#[derive(Debug, Deserialize)]
pub struct UpdateBabyRequest {
    pub name: Option<String>,
    pub birth_date: Option<String>,
    pub gender: Option<String>,
    pub avatar_url: Option<String>,
}

#[derive(Debug, Deserialize)]
pub struct AddGrowthRecordRequest {
    pub record_date: String,
    pub height_cm: Option<f32>,
    pub weight_kg: Option<f32>,
    pub head_circumference: Option<f32>,
    pub notes: Option<String>,
}

#[derive(Debug, Deserialize)]
pub struct AddVaccineRequest {
    pub vaccine_name: String,
    pub vaccine_date: String,
    pub dose_number: Option<String>,
    pub batch_no: Option<String>,
    pub hospital: Option<String>,
    pub notes: Option<String>,
}

#[derive(Debug, Deserialize)]
pub struct AddCheckupRequest {
    pub checkup_date: String,
    pub age_months: Option<i32>,
    pub weight_kg: Option<f32>,
    pub height_cm: Option<f32>,
    pub head_circumference: Option<f32>,
    pub development_status: Option<String>,
    pub doctor_name: Option<String>,
    pub hospital: Option<String>,
    pub notes: Option<String>,
}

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

#[derive(Debug, Serialize)]
pub struct ApiResponse<T> {
    pub success: bool,
    pub data: Option<T>,
    pub error: Option<String>,
}

impl<T> ApiResponse<T> {
    pub fn success(data: T) -> Self {
        Self {
            success: true,
            data: Some(data),
            error: None,
        }
    }

    pub fn error(msg: &str) -> Self {
        Self {
            success: false,
            data: None,
            error: Some(msg.to_string()),
        }
    }
}
