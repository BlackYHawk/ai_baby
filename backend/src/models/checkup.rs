use sea_orm::entity::prelude::*;
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, DeriveEntityModel, Eq, Serialize, Deserialize)]
#[sea_orm(table_name = "checkups")]
pub struct Model {
    #[sea_orm(primary_key)]
    pub id: Uuid,
    pub baby_id: Uuid,
    pub checkup_date: ChronoDate,
    pub age_months: Option<i32>,
    pub weight_kg: Option<Decimal>,
    pub height_cm: Option<Decimal>,
    pub head_circumference: Option<Decimal>,
    pub development_status: Option<String>,
    pub doctor_name: Option<String>,
    pub hospital: Option<String>,
    pub notes: Option<String>,
    pub created_at: ChronoDateTimeUtc,
}

#[derive(Copy, Clone, Debug, EnumIter, DeriveRelation)]
pub enum Relation {
    #[sea_orm(
        belongs_to = "super::baby::Entity",
        from = "Column::BabyId",
        to = "super::baby::Column::Id",
        on_update = "Cascade",
        on_delete = "Cascade"
    )]
    Baby,
}

impl ActiveModelBehavior for ActiveModel {}

impl sea_orm::Related<super::baby::Entity> for super::checkup::Entity {
    fn to() -> sea_orm::RelationDef {
        super::checkup::Relation::Baby.def()
    }
}
