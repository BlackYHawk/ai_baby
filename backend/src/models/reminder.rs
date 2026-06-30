use sea_orm::entity::prelude::*;
use sea_orm::JsonValue;
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, DeriveEntityModel, Eq, Serialize, Deserialize)]
#[sea_orm(table_name = "reminders")]
pub struct Model {
    #[sea_orm(primary_key)]
    pub id: Uuid,
    pub family_id: Uuid,
    pub reminder_type: String,
    pub title: String,
    pub scheduled_at: ChronoDateTimeUtc,
    pub is_completed: bool,
    #[sea_orm(column_type = "Json")]
    pub metadata: JsonValue,
    pub created_at: ChronoDateTimeUtc,
}

#[derive(Copy, Clone, Debug, EnumIter, DeriveRelation)]
pub enum Relation {
    #[sea_orm(
        belongs_to = "super::family::Entity",
        from = "Column::FamilyId",
        to = "super::family::Column::Id",
        on_update = "Cascade",
        on_delete = "Cascade"
    )]
    Family,
}

impl ActiveModelBehavior for ActiveModel {}

impl sea_orm::Related<super::family::Entity> for super::reminder::Entity {
    fn to() -> sea_orm::RelationDef {
        super::reminder::Relation::Family.def()
    }
}
