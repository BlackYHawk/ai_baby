use sea_orm::entity::prelude::*;
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, DeriveEntityModel, Eq, Serialize, Deserialize)]
#[sea_orm(table_name = "families")]
pub struct Model {
    #[sea_orm(primary_key)]
    pub id: Uuid,
    pub name: String,
    pub created_at: ChronoDateTimeUtc,
}

#[derive(Copy, Clone, Debug, EnumIter, DeriveRelation)]
pub enum Relation {
    #[sea_orm(has_many = "super::baby::Entity")]
    Baby,
    #[sea_orm(has_many = "super::pregnancy::Entity")]
    Pregnancy,
    #[sea_orm(has_many = "super::reminder::Entity")]
    Reminder,
}

impl ActiveModelBehavior for ActiveModel {}
