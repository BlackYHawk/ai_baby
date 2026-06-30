use sea_orm::entity::prelude::*;
use sea_orm::JsonValue;
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, DeriveEntityModel, Eq, Serialize, Deserialize)]
#[sea_orm(table_name = "pregnancies")]
pub struct Model {
    #[sea_orm(primary_key)]
    pub id: Uuid,
    pub family_id: Uuid,
    pub mother_name: String,
    pub expected_due_date: Option<ChronoDate>,
    pub last_period_date: Option<ChronoDate>,
    #[sea_orm(column_type = "Json")]
    pub ultrasounds: JsonValue,
    pub status: String,
    pub ended_at: Option<ChronoDateTimeUtc>,
    pub created_at: ChronoDateTimeUtc,
    pub updated_at: ChronoDateTimeUtc,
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
    #[sea_orm(has_many = "super::fetal_movement::Entity")]
    FetalMovement,
}

impl ActiveModelBehavior for ActiveModel {}

impl sea_orm::Related<super::family::Entity> for super::pregnancy::Entity {
    fn to() -> sea_orm::RelationDef {
        super::pregnancy::Relation::Family.def()
    }
}
