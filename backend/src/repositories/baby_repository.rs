use sea_orm::prelude::*;
use sea_orm::ActiveValue;
use sea_orm::QueryOrder;
use sea_orm::Order;
use uuid::Uuid;
use crate::models::baby::Entity as BabyEntity;
use crate::models::baby::Column as BabyColumn;
use crate::models::baby::ActiveModel as BabyActiveModel;
use crate::models::growth_record::Entity as GrowthRecordEntity;
use crate::models::growth_record::Column as GrowthRecordColumn;
use crate::models::growth_record::ActiveModel as GrowthRecordActiveModel;
use crate::models::vaccine::Entity as VaccineEntity;
use crate::models::vaccine::Column as VaccineColumn;
use crate::models::vaccine::ActiveModel as VaccineActiveModel;
use crate::models::checkup::Entity as CheckupEntity;
use crate::models::checkup::Column as CheckupColumn;
use crate::models::checkup::ActiveModel as CheckupActiveModel;

use crate::dto::baby_dto::{
    AddCheckupRequest, AddGrowthRecordRequest, AddVaccineRequest, BabyResponse, CheckupResponse,
    GrowthRecordResponse, VaccineResponse,
};
use crate::error::AppError;

pub struct BabyRepository;

impl BabyRepository {
    pub async fn find_by_family(
        db: &DatabaseConnection,
        family_id: Uuid,
    ) -> Result<Vec<BabyResponse>, AppError> {
        let babies = BabyEntity::find()
            .filter(BabyColumn::FamilyId.eq(family_id))
            .order_by(BabyColumn::CreatedAt, Order::Desc)
            .all(db)
            .await
            .map_err(|e| AppError::InternalError)?;

        Ok(babies
            .into_iter()
            .map(|b| BabyResponse {
                id: b.id,
                family_id: b.family_id,
                name: b.name,
                birth_date: b.birth_date.map(|d| d.to_string()),
                gender: b.gender,
                avatar_url: b.avatar_url,
                created_at: b.created_at.to_rfc3339(),
                updated_at: b.updated_at.to_rfc3339(),
            })
            .collect())
    }

    pub async fn find_by_id(
        db: &DatabaseConnection,
        id: Uuid,
    ) -> Result<Option<BabyResponse>, AppError> {
        let baby = BabyEntity::find_by_id(id)
            .one(db)
            .await
            .map_err(|e| AppError::InternalError)?;

        Ok(baby.map(|b| BabyResponse {
            id: b.id,
            family_id: b.family_id,
            name: b.name,
            birth_date: b.birth_date.map(|d| d.to_string()),
            gender: b.gender,
            avatar_url: b.avatar_url,
            created_at: b.created_at.to_rfc3339(),
            updated_at: b.updated_at.to_rfc3339(),
        }))
    }

    pub async fn create(
        db: &DatabaseConnection,
        family_id: Uuid,
        name: String,
        birth_date: Option<String>,
        gender: Option<String>,
        avatar_url: Option<String>,
    ) -> Result<BabyResponse, AppError> {
        let now = chrono::Utc::now();
        let birth_date_parsed = match birth_date {
            Some(ref d) => Some(chrono::NaiveDate::parse_from_str(d, "%Y-%m-%d")
                .map_err(|_| AppError::BadRequest("Invalid birth_date format".to_string()))?),
            None => None,
        };
        let baby = BabyActiveModel {
            id: ActiveValue::Set(Uuid::new_v4()),
            family_id: ActiveValue::Set(family_id),
            name: ActiveValue::Set(name),
            birth_date: ActiveValue::Set(birth_date_parsed),
            gender: ActiveValue::Set(gender),
            avatar_url: ActiveValue::Set(avatar_url),
            created_at: ActiveValue::Set(now),
            updated_at: ActiveValue::Set(now),
        };

        let baby = baby
            .insert(db)
            .await
            .map_err(|e| AppError::InternalError)?;

        Ok(BabyResponse {
            id: baby.id,
            family_id: baby.family_id,
            name: baby.name,
            birth_date: baby.birth_date.map(|d| d.to_string()),
            gender: baby.gender,
            avatar_url: baby.avatar_url,
            created_at: baby.created_at.to_rfc3339(),
            updated_at: baby.updated_at.to_rfc3339(),
        })
    }

    pub async fn update(
        db: &DatabaseConnection,
        id: Uuid,
        name: Option<String>,
        birth_date: Option<String>,
        gender: Option<String>,
        avatar_url: Option<String>,
    ) -> Result<BabyResponse, AppError> {
        let baby = BabyEntity::find_by_id(id)
            .one(db)
            .await
            .map_err(|e| AppError::InternalError)?
            .ok_or_else(|| AppError::NotFound("Baby not found".to_string()))?;

        let mut baby_model: BabyActiveModel = baby.into();
        if name.is_some() {
            baby_model.name = ActiveValue::Set(name.unwrap());
        }
        if let Some(ref d) = birth_date {
            baby_model.birth_date = ActiveValue::Set(Some(chrono::NaiveDate::parse_from_str(d, "%Y-%m-%d")
                .map_err(|_| AppError::BadRequest("Invalid birth_date format".to_string()))?));
        }
        if gender.is_some() {
            baby_model.gender = ActiveValue::Set(gender);
        }
        if avatar_url.is_some() {
            baby_model.avatar_url = ActiveValue::Set(avatar_url);
        }
        baby_model.updated_at = ActiveValue::Set(chrono::Utc::now());

        let baby = baby_model
            .update(db)
            .await
            .map_err(|e| AppError::InternalError)?;

        Ok(BabyResponse {
            id: baby.id,
            family_id: baby.family_id,
            name: baby.name,
            birth_date: baby.birth_date.map(|d| d.to_string()),
            gender: baby.gender,
            avatar_url: baby.avatar_url,
            created_at: baby.created_at.to_rfc3339(),
            updated_at: baby.updated_at.to_rfc3339(),
        })
    }

    pub async fn delete(db: &DatabaseConnection, id: Uuid) -> Result<(), AppError> {
        let baby = BabyEntity::find_by_id(id)
            .one(db)
            .await
            .map_err(|e| AppError::InternalError)?
            .ok_or_else(|| AppError::NotFound("Baby not found".to_string()))?;

        let baby_model: BabyActiveModel = baby.into();
        baby_model
            .delete(db)
            .await
            .map_err(|e| AppError::InternalError)?;

        Ok(())
    }

    pub async fn get_growth_records(
        db: &DatabaseConnection,
        baby_id: Uuid,
    ) -> Result<Vec<GrowthRecordResponse>, AppError> {
        let records = GrowthRecordEntity::find()
            .filter(GrowthRecordColumn::BabyId.eq(baby_id))
            .order_by(GrowthRecordColumn::RecordDate, Order::Desc)
            .all(db)
            .await
            .map_err(|e| AppError::InternalError)?;

        Ok(records
            .into_iter()
            .map(|r| GrowthRecordResponse {
                id: r.id,
                baby_id: r.baby_id,
                record_date: r.record_date.to_string(),
                height_cm: r.height_cm.map(|d| d.to_string().parse::<f32>().unwrap_or(0.0)),
                weight_kg: r.weight_kg.map(|d| d.to_string().parse::<f32>().unwrap_or(0.0)),
                head_circumference: r.head_circumference.map(|d| d.to_string().parse::<f32>().unwrap_or(0.0)),
                notes: r.notes,
                created_at: r.created_at.to_rfc3339(),
            })
            .collect())
    }

    pub async fn add_growth_record(
        db: &DatabaseConnection,
        baby_id: Uuid,
        req: AddGrowthRecordRequest,
    ) -> Result<GrowthRecordResponse, AppError> {
        let record_date = chrono::NaiveDate::parse_from_str(&req.record_date, "%Y-%m-%d")
            .map_err(|_| AppError::BadRequest("Invalid record_date format".to_string()))?;
        let record = GrowthRecordActiveModel {
            id: ActiveValue::Set(Uuid::new_v4()),
            baby_id: ActiveValue::Set(baby_id),
            record_date: ActiveValue::Set(record_date),
            height_cm: ActiveValue::Set(req.height_cm.map(|v| Decimal::from_f64_retain(v as f64).unwrap_or(Decimal::ZERO))),
            weight_kg: ActiveValue::Set(req.weight_kg.map(|v| Decimal::from_f64_retain(v as f64).unwrap_or(Decimal::ZERO))),
            head_circumference: ActiveValue::Set(req.head_circumference.map(|v| Decimal::from_f64_retain(v as f64).unwrap_or(Decimal::ZERO))),
            notes: ActiveValue::Set(req.notes),
            created_at: ActiveValue::Set(chrono::Utc::now()),
        };

        let record = record
            .insert(db)
            .await
            .map_err(|e| AppError::InternalError)?;

        Ok(GrowthRecordResponse {
            id: record.id,
            baby_id: record.baby_id,
            record_date: record.record_date.to_string(),
            height_cm: record.height_cm.map(|d| d.to_string().parse::<f32>().unwrap_or(0.0)),
            weight_kg: record.weight_kg.map(|d| d.to_string().parse::<f32>().unwrap_or(0.0)),
            head_circumference: record.head_circumference.map(|d| d.to_string().parse::<f32>().unwrap_or(0.0)),
            notes: record.notes,
            created_at: record.created_at.to_rfc3339(),
        })
    }

    pub async fn get_vaccines(
        db: &DatabaseConnection,
        baby_id: Uuid,
    ) -> Result<Vec<VaccineResponse>, AppError> {
        let vaccines = VaccineEntity::find()
            .filter(VaccineColumn::BabyId.eq(baby_id))
            .order_by(VaccineColumn::VaccineDate, Order::Desc)
            .all(db)
            .await
            .map_err(|e| AppError::InternalError)?;

        Ok(vaccines
            .into_iter()
            .map(|v| VaccineResponse {
                id: v.id,
                baby_id: v.baby_id,
                vaccine_name: v.vaccine_name,
                vaccine_date: v.vaccine_date.to_string(),
                dose_number: v.dose_number,
                batch_no: v.batch_no,
                hospital: v.hospital,
                notes: v.notes,
                created_at: v.created_at.to_rfc3339(),
            })
            .collect())
    }

    pub async fn add_vaccine(
        db: &DatabaseConnection,
        baby_id: Uuid,
        req: AddVaccineRequest,
    ) -> Result<VaccineResponse, AppError> {
        let vaccine_date = chrono::NaiveDate::parse_from_str(&req.vaccine_date, "%Y-%m-%d")
            .map_err(|_| AppError::BadRequest("Invalid vaccine_date format".to_string()))?;
        let vaccine = VaccineActiveModel {
            id: ActiveValue::Set(Uuid::new_v4()),
            baby_id: ActiveValue::Set(baby_id),
            vaccine_name: ActiveValue::Set(req.vaccine_name),
            vaccine_date: ActiveValue::Set(vaccine_date),
            dose_number: ActiveValue::Set(req.dose_number),
            batch_no: ActiveValue::Set(req.batch_no),
            hospital: ActiveValue::Set(req.hospital),
            notes: ActiveValue::Set(req.notes),
            created_at: ActiveValue::Set(chrono::Utc::now()),
        };

        let vaccine = vaccine
            .insert(db)
            .await
            .map_err(|e| AppError::InternalError)?;

        Ok(VaccineResponse {
            id: vaccine.id,
            baby_id: vaccine.baby_id,
            vaccine_name: vaccine.vaccine_name,
            vaccine_date: vaccine.vaccine_date.to_string(),
            dose_number: vaccine.dose_number,
            batch_no: vaccine.batch_no,
            hospital: vaccine.hospital,
            notes: vaccine.notes,
            created_at: vaccine.created_at.to_rfc3339(),
        })
    }

    pub async fn get_checkups(
        db: &DatabaseConnection,
        baby_id: Uuid,
    ) -> Result<Vec<CheckupResponse>, AppError> {
        let checkups = CheckupEntity::find()
            .filter(CheckupColumn::BabyId.eq(baby_id))
            .order_by(CheckupColumn::CheckupDate, Order::Desc)
            .all(db)
            .await
            .map_err(|e| AppError::InternalError)?;

        Ok(checkups
            .into_iter()
            .map(|c| CheckupResponse {
                id: c.id,
                baby_id: c.baby_id,
                checkup_date: c.checkup_date.to_string(),
                age_months: c.age_months,
                weight_kg: c.weight_kg.map(|d| d.to_string().parse::<f32>().unwrap_or(0.0)),
                height_cm: c.height_cm.map(|d| d.to_string().parse::<f32>().unwrap_or(0.0)),
                head_circumference: c.head_circumference.map(|d| d.to_string().parse::<f32>().unwrap_or(0.0)),
                development_status: c.development_status,
                doctor_name: c.doctor_name,
                hospital: c.hospital,
                notes: c.notes,
                created_at: c.created_at.to_rfc3339(),
            })
            .collect())
    }

    pub async fn add_checkup(
        db: &DatabaseConnection,
        baby_id: Uuid,
        req: AddCheckupRequest,
    ) -> Result<CheckupResponse, AppError> {
        let checkup_date = chrono::NaiveDate::parse_from_str(&req.checkup_date, "%Y-%m-%d")
            .map_err(|_| AppError::BadRequest("Invalid checkup_date format".to_string()))?;
        let checkup = CheckupActiveModel {
            id: ActiveValue::Set(Uuid::new_v4()),
            baby_id: ActiveValue::Set(baby_id),
            checkup_date: ActiveValue::Set(checkup_date),
            age_months: ActiveValue::Set(req.age_months),
            weight_kg: ActiveValue::Set(req.weight_kg.map(|v| Decimal::from_f64_retain(v as f64).unwrap_or(Decimal::ZERO))),
            height_cm: ActiveValue::Set(req.height_cm.map(|v| Decimal::from_f64_retain(v as f64).unwrap_or(Decimal::ZERO))),
            head_circumference: ActiveValue::Set(req.head_circumference.map(|v| Decimal::from_f64_retain(v as f64).unwrap_or(Decimal::ZERO))),
            development_status: ActiveValue::Set(req.development_status),
            doctor_name: ActiveValue::Set(req.doctor_name),
            hospital: ActiveValue::Set(req.hospital),
            notes: ActiveValue::Set(req.notes),
            created_at: ActiveValue::Set(chrono::Utc::now()),
        };

        let checkup = checkup
            .insert(db)
            .await
            .map_err(|e| AppError::InternalError)?;

        Ok(CheckupResponse {
            id: checkup.id,
            baby_id: checkup.baby_id,
            checkup_date: checkup.checkup_date.to_string(),
            age_months: checkup.age_months,
            weight_kg: checkup.weight_kg.map(|d| d.to_string().parse::<f32>().unwrap_or(0.0)),
            height_cm: checkup.height_cm.map(|d| d.to_string().parse::<f32>().unwrap_or(0.0)),
            head_circumference: checkup.head_circumference.map(|d| d.to_string().parse::<f32>().unwrap_or(0.0)),
            development_status: checkup.development_status,
            doctor_name: checkup.doctor_name,
            hospital: checkup.hospital,
            notes: checkup.notes,
            created_at: checkup.created_at.to_rfc3339(),
        })
    }
}
