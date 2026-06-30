use sea_orm::{
    ActiveModelTrait, DatabaseConnection, DbErr, DeleteResult, EntityTrait, QueryFilter,
    QueryOrder, ColumnTrait, Order,
};
use uuid::Uuid;
use crate::models::pregnancy::Entity as PregnancyEntity;
use crate::models::pregnancy::Model as PregnancyModel;
use crate::dto::pregnancy_dto::{CreatePregnancyDto, UpdatePregnancyDto};
use chrono::Utc;

pub struct PregnancyRepository {
    db: DatabaseConnection,
}

impl PregnancyRepository {
    pub fn new(db: DatabaseConnection) -> Self {
        Self { db }
    }

    pub async fn find_by_id(&self, id: Uuid) -> Result<Option<PregnancyModel>, DbErr> {
        PregnancyEntity::find_by_id(id).one(&self.db).await
    }

    pub async fn find_by_family_id(&self, family_id: Uuid) -> Result<Vec<PregnancyModel>, DbErr> {
        use crate::models::pregnancy::Column;
        PregnancyEntity::find()
            .filter(Column::FamilyId.eq(family_id))
            .order_by(Column::CreatedAt, Order::Desc)
            .all(&self.db)
            .await
    }

    pub async fn find_active_by_family_id(&self, family_id: Uuid) -> Result<Option<PregnancyModel>, DbErr> {
        use crate::models::pregnancy::Column;
        PregnancyEntity::find()
            .filter(Column::FamilyId.eq(family_id))
            .filter(Column::Status.eq("active"))
            .one(&self.db)
            .await
    }

    pub async fn create(&self, family_id: Uuid, dto: CreatePregnancyDto) -> Result<PregnancyModel, DbErr> {
        use crate::models::pregnancy::ActiveModel;
        let active_model = ActiveModel {
            id: sea_orm::Set(Uuid::new_v4()),
            family_id: sea_orm::Set(family_id),
            mother_name: sea_orm::Set(dto.mother_name),
            expected_due_date: sea_orm::Set(dto.expected_due_date),
            last_period_date: sea_orm::Set(dto.last_period_date),
            ultrasounds: sea_orm::Set(serde_json::json!([])),
            status: sea_orm::Set(dto.status.unwrap_or_else(|| "active".to_string())),
            ended_at: sea_orm::Set(None),
            created_at: sea_orm::Set(Utc::now()),
            updated_at: sea_orm::Set(Utc::now()),
        };
        active_model.insert(&self.db).await
    }

    pub async fn update(&self, id: Uuid, dto: UpdatePregnancyDto) -> Result<PregnancyModel, DbErr> {
        use crate::models::pregnancy::ActiveModel;
        let pregnancy = self.find_by_id(id).await?;
        if pregnancy.is_none() {
            return Err(DbErr::RecordNotFound(format!("Pregnancy {} not found", id)));
        }

        let mut active_model: ActiveModel = pregnancy.unwrap().into();
        if let Some(v) = dto.expected_due_date {
            active_model.expected_due_date = sea_orm::Set(Some(v));
        }
        if let Some(v) = dto.last_period_date {
            active_model.last_period_date = sea_orm::Set(Some(v));
        }
        if let Some(v) = dto.status {
            active_model.status = sea_orm::Set(v);
        }
        active_model.updated_at = sea_orm::Set(Utc::now());

        active_model.update(&self.db).await
    }

    pub async fn delete(&self, id: Uuid) -> Result<DeleteResult, DbErr> {
        PregnancyEntity::delete_by_id(id).exec(&self.db).await
    }
}
