use sea_orm::{
    ActiveModelTrait, DatabaseConnection, DbErr, DeleteResult, EntityTrait, QueryFilter,
    QueryOrder, ColumnTrait, Order,
};
use uuid::Uuid;
use crate::models::reminder::Entity as ReminderEntity;
use crate::models::reminder::Model as ReminderModel;
use crate::dto::reminder_dto::{CreateReminderRequest, UpdateReminderRequest};

pub struct ReminderRepository {
    db: DatabaseConnection,
}

impl ReminderRepository {
    pub fn new(db: DatabaseConnection) -> Self {
        Self { db }
    }

    pub async fn find_by_id(&self, id: Uuid) -> Result<Option<ReminderModel>, DbErr> {
        ReminderEntity::find_by_id(id).one(&self.db).await
    }

    pub async fn find_by_family_id(&self, family_id: Uuid) -> Result<Vec<ReminderModel>, DbErr> {
        use crate::models::reminder::Column;
        ReminderEntity::find()
            .filter(Column::FamilyId.eq(family_id))
            .order_by(Column::ScheduledAt, Order::Desc)
            .all(&self.db)
            .await
    }

    pub async fn find_by_family_and_type(
        &self,
        family_id: Uuid,
        reminder_type: &str,
    ) -> Result<Vec<ReminderModel>, DbErr> {
        use crate::models::reminder::Column;
        ReminderEntity::find()
            .filter(Column::FamilyId.eq(family_id))
            .filter(Column::ReminderType.eq(reminder_type))
            .order_by(Column::ScheduledAt, Order::Desc)
            .all(&self.db)
            .await
    }

    pub async fn find_pending_by_family(&self, family_id: Uuid) -> Result<Vec<ReminderModel>, DbErr> {
        use crate::models::reminder::Column;
        ReminderEntity::find()
            .filter(Column::FamilyId.eq(family_id))
            .filter(Column::IsCompleted.eq(false))
            .order_by(Column::ScheduledAt, Order::Asc)
            .all(&self.db)
            .await
    }

    pub async fn create(&self, dto: CreateReminderRequest) -> Result<ReminderModel, DbErr> {
        use crate::models::reminder::ActiveModel;
        let family_id = Uuid::parse_str(&dto.family_id)
            .map_err(|_| DbErr::Custom("Invalid family_id format".to_string()))?;
        let active_model = ActiveModel {
            id: sea_orm::Set(Uuid::new_v4()),
            family_id: sea_orm::Set(family_id),
            reminder_type: sea_orm::Set(dto.reminder_type),
            title: sea_orm::Set(dto.title),
            scheduled_at: sea_orm::Set(dto.scheduled_at),
            is_completed: sea_orm::Set(false),
            metadata: sea_orm::Set(dto.metadata.unwrap_or(serde_json::json!({}))),
            created_at: sea_orm::Set(chrono::Utc::now()),
        };
        active_model.insert(&self.db).await
    }

    pub async fn update(&self, id: Uuid, dto: UpdateReminderRequest) -> Result<ReminderModel, DbErr> {
        use crate::models::reminder::{Column, ActiveModel};
        let reminder = self.find_by_id(id).await?;
        if reminder.is_none() {
            return Err(DbErr::RecordNotFound(format!("Reminder {} not found", id)));
        }

        let mut active_model: ActiveModel = reminder.unwrap().into();
        if let Some(v) = dto.reminder_type {
            active_model.reminder_type = sea_orm::Set(v);
        }
        if let Some(v) = dto.title {
            active_model.title = sea_orm::Set(v);
        }
        if let Some(v) = dto.scheduled_at {
            active_model.scheduled_at = sea_orm::Set(v);
        }
        if let Some(v) = dto.metadata {
            active_model.metadata = sea_orm::Set(v);
        }

        active_model.update(&self.db).await
    }

    pub async fn mark_completed(&self, id: Uuid) -> Result<ReminderModel, DbErr> {
        use crate::models::reminder::ActiveModel;
        let reminder = self.find_by_id(id).await?;
        if reminder.is_none() {
            return Err(DbErr::RecordNotFound(format!("Reminder {} not found", id)));
        }

        let mut active_model: ActiveModel = reminder.unwrap().into();
        active_model.is_completed = sea_orm::Set(true);
        active_model.update(&self.db).await
    }

    pub async fn delete(&self, id: Uuid) -> Result<DeleteResult, DbErr> {
        use crate::models::reminder::Entity;
        Entity::delete_by_id(id).exec(&self.db).await
    }
}
use sea_orm::Set;
