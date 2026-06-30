use sea_orm::entity::prelude::*;
use sea_orm::{DatabaseConnection, DbErr, ActiveModelTrait, EntityTrait, QueryFilter};
use crate::models::family;
use crate::models::family::Entity as FamilyEntity;
use crate::models::family::Model as FamilyModel;
use crate::models::family_member;
use crate::models::family_member::Entity as FamilyMemberEntity;
use crate::models::family_member::Column as FamilyMemberColumn;
use crate::models::family_member::Model as FamilyMemberModel;
use chrono::Utc;
use sea_orm::Set;
use uuid::Uuid;

pub struct FamilyRepository {
    db: DatabaseConnection,
}

impl FamilyRepository {
    pub fn new(db: DatabaseConnection) -> Self {
        Self { db }
    }

    pub async fn create_family(&self, name: &str) -> Result<FamilyModel, DbErr> {
        let family = family::ActiveModel {
            id: Set(Uuid::new_v4()),
            name: Set(name.to_string()),
            created_at: Set(Utc::now()),
        };
        family.insert(&self.db).await
    }

    pub async fn get_family_by_id(&self, id: Uuid) -> Result<Option<FamilyModel>, DbErr> {
        FamilyEntity::find_by_id(id).one(&self.db).await
    }

    pub async fn update_family(&self, id: Uuid, name: &str) -> Result<FamilyModel, DbErr> {
        let family = FamilyEntity::find_by_id(id).one(&self.db).await?;
        if let Some(family) = family {
            let mut active_model: family::ActiveModel = family.into();
            active_model.name = Set(name.to_string());
            active_model.update(&self.db).await
        } else {
            Err(DbErr::RecordNotFound("Family not found".to_string()))
        }
    }

    pub async fn delete_family(&self, id: Uuid) -> Result<(), DbErr> {
        FamilyEntity::delete_by_id(id).exec(&self.db).await?;
        Ok(())
    }

    pub async fn add_member(&self, family_id: Uuid, user_id: Uuid, role: &str) -> Result<FamilyMemberModel, DbErr> {
        let member = family_member::ActiveModel {
            family_id: Set(family_id),
            user_id: Set(user_id),
            role: Set(role.to_string()),
            joined_at: Set(Utc::now()),
        };
        member.insert(&self.db).await
    }

    pub async fn get_members_by_family_id(&self, family_id: Uuid) -> Result<Vec<FamilyMemberModel>, DbErr> {
        FamilyMemberEntity::find()
            .filter(FamilyMemberColumn::FamilyId.eq(family_id))
            .all(&self.db)
            .await
    }

    pub async fn update_member_role(&self, family_id: Uuid, user_id: Uuid, role: &str) -> Result<FamilyMemberModel, DbErr> {
        let member = FamilyMemberEntity::find()
            .filter(FamilyMemberColumn::FamilyId.eq(family_id))
            .filter(FamilyMemberColumn::UserId.eq(user_id))
            .one(&self.db)
            .await?;

        if let Some(member) = member {
            let mut active_model: family_member::ActiveModel = member.into();
            active_model.role = Set(role.to_string());
            active_model.update(&self.db).await
        } else {
            Err(DbErr::RecordNotFound("Family member not found".to_string()))
        }
    }

    pub async fn remove_member(&self, family_id: Uuid, user_id: Uuid) -> Result<(), DbErr> {
        let member = FamilyMemberEntity::find()
            .filter(FamilyMemberColumn::FamilyId.eq(family_id))
            .filter(FamilyMemberColumn::UserId.eq(user_id))
            .one(&self.db)
            .await?
            .ok_or_else(|| DbErr::RecordNotFound("Family member not found".to_string()))?;
        let active_model: family_member::ActiveModel = member.into();
        FamilyMemberEntity::delete(active_model).exec(&self.db).await?;
        Ok(())
    }
}
