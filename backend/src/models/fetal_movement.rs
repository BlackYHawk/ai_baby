use sea_orm::entity::prelude::*;
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, DeriveEntityModel, Eq, Serialize, Deserialize)]
#[sea_orm(table_name = "fetal_movements")]
pub struct Model {
    #[sea_orm(primary_key)]
    pub id: Uuid,
    pub pregnancy_id: Uuid,
    pub record_date: ChronoDate,
    pub count: Option<i32>,
    pub duration: Option<i32>,
    pub notes: Option<String>,
    pub created_at: ChronoDateTimeUtc,
}

#[derive(Copy, Clone, Debug, EnumIter, DeriveRelation)]
pub enum Relation {
    #[sea_orm(
        belongs_to = "super::pregnancy::Entity",
        from = "Column::PregnancyId",
        to = "super::pregnancy::Column::Id",
        on_update = "Cascade",
        on_delete = "Cascade"
    )]
    Pregnancy,
}

impl ActiveModelBehavior for ActiveModel {}

impl sea_orm::Related<super::pregnancy::Entity> for super::fetal_movement::Entity {
    fn to() -> sea_orm::RelationDef {
        super::fetal_movement::Relation::Pregnancy.def()
    }
}