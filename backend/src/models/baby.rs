use sea_orm::entity::prelude::*;
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, DeriveEntityModel, Eq, Serialize, Deserialize)]
#[sea_orm(table_name = "babies")]
pub struct Model {
    #[sea_orm(primary_key)]
    pub id: Uuid,
    pub family_id: Uuid,
    pub name: String,
    pub birth_date: Option<ChronoDate>,
    pub gender: Option<String>,
    pub avatar_url: Option<String>,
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
    #[sea_orm(has_many = "super::growth_record::Entity")]
    GrowthRecord,
    #[sea_orm(has_many = "super::vaccine::Entity")]
    Vaccine,
    #[sea_orm(has_many = "super::checkup::Entity")]
    Checkup,
}

impl ActiveModelBehavior for ActiveModel {}

impl sea_orm::Related<super::family::Entity> for super::baby::Entity {
    fn to() -> sea_orm::RelationDef {
        super::baby::Relation::Family.def()
    }
}
