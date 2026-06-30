use uuid::Uuid;

use crate::dto::baby_dto::{
    AddCheckupRequest, AddGrowthRecordRequest, AddVaccineRequest, BabyResponse, CheckupResponse,
    GrowthRecordResponse, VaccineResponse,
};
use crate::error::AppError;

pub struct BabyService;

impl BabyService {
    pub async fn get_babies(
        db: &sea_orm::DatabaseConnection,
        family_id: Uuid,
    ) -> Result<Vec<BabyResponse>, AppError> {
        crate::repositories::baby_repository::BabyRepository::find_by_family(db, family_id).await
    }

    pub async fn get_baby(
        db: &sea_orm::DatabaseConnection,
        id: Uuid,
    ) -> Result<BabyResponse, AppError> {
        crate::repositories::baby_repository::BabyRepository::find_by_id(db, id)
            .await?
            .ok_or(AppError::NotFound("Baby not found".to_string()))
    }

    pub async fn create_baby(
        db: &sea_orm::DatabaseConnection,
        family_id: Uuid,
        name: String,
        birth_date: Option<String>,
        gender: Option<String>,
        avatar_url: Option<String>,
    ) -> Result<BabyResponse, AppError> {
        if name.trim().is_empty() {
            return Err(AppError::BadRequest("Name cannot be empty".to_string()));
        }
        crate::repositories::baby_repository::BabyRepository::create(
            db, family_id, name, birth_date, gender, avatar_url,
        )
        .await
    }

    pub async fn update_baby(
        db: &sea_orm::DatabaseConnection,
        id: Uuid,
        name: Option<String>,
        birth_date: Option<String>,
        gender: Option<String>,
        avatar_url: Option<String>,
    ) -> Result<BabyResponse, AppError> {
        if let Some(ref n) = name {
            if n.trim().is_empty() {
                return Err(AppError::BadRequest("Name cannot be empty".to_string()));
            }
        }
        crate::repositories::baby_repository::BabyRepository::update(
            db, id, name, birth_date, gender, avatar_url,
        )
        .await
    }

    pub async fn delete_baby(db: &sea_orm::DatabaseConnection, id: Uuid) -> Result<(), AppError> {
        crate::repositories::baby_repository::BabyRepository::delete(db, id).await
    }

    pub async fn get_growth_records(
        db: &sea_orm::DatabaseConnection,
        baby_id: Uuid,
    ) -> Result<Vec<GrowthRecordResponse>, AppError> {
        crate::repositories::baby_repository::BabyRepository::get_growth_records(db, baby_id).await
    }

    pub async fn add_growth_record(
        db: &sea_orm::DatabaseConnection,
        baby_id: Uuid,
        req: AddGrowthRecordRequest,
    ) -> Result<GrowthRecordResponse, AppError> {
        if req.record_date.trim().is_empty() {
            return Err(AppError::BadRequest(
                "Record date cannot be empty".to_string(),
            ));
        }
        crate::repositories::baby_repository::BabyRepository::add_growth_record(db, baby_id, req)
            .await
    }

    pub async fn get_vaccines(
        db: &sea_orm::DatabaseConnection,
        baby_id: Uuid,
    ) -> Result<Vec<VaccineResponse>, AppError> {
        crate::repositories::baby_repository::BabyRepository::get_vaccines(db, baby_id).await
    }

    pub async fn add_vaccine(
        db: &sea_orm::DatabaseConnection,
        baby_id: Uuid,
        req: AddVaccineRequest,
    ) -> Result<VaccineResponse, AppError> {
        if req.vaccine_name.trim().is_empty() {
            return Err(AppError::BadRequest(
                "Vaccine name cannot be empty".to_string(),
            ));
        }
        if req.vaccine_date.trim().is_empty() {
            return Err(AppError::BadRequest(
                "Vaccine date cannot be empty".to_string(),
            ));
        }
        crate::repositories::baby_repository::BabyRepository::add_vaccine(db, baby_id, req).await
    }

    pub async fn get_checkups(
        db: &sea_orm::DatabaseConnection,
        baby_id: Uuid,
    ) -> Result<Vec<CheckupResponse>, AppError> {
        crate::repositories::baby_repository::BabyRepository::get_checkups(db, baby_id).await
    }

    pub async fn add_checkup(
        db: &sea_orm::DatabaseConnection,
        baby_id: Uuid,
        req: AddCheckupRequest,
    ) -> Result<CheckupResponse, AppError> {
        if req.checkup_date.trim().is_empty() {
            return Err(AppError::BadRequest(
                "Checkup date cannot be empty".to_string(),
            ));
        }
        crate::repositories::baby_repository::BabyRepository::add_checkup(db, baby_id, req).await
    }
}
