use sea_orm::entity::prelude::*;
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, DeriveEntityModel, Eq, Serialize, Deserialize)]
#[sea_orm(table_name = "users")]
pub struct Model {
    #[sea_orm(primary_key)]
    pub id: Uuid,
    #[sea_orm(unique, nullable)]
    pub phone: Option<String>,
    #[sea_orm(unique, nullable)]
    pub wechat_openid: Option<String>,
    #[sea_orm(nullable)]
    pub nickname: Option<String>,
    #[sea_orm(nullable)]
    pub avatar_url: Option<String>,
    #[sea_orm(nullable)]
    pub password_hash: Option<String>,
    pub created_at: ChronoDateTimeUtc,
    pub updated_at: ChronoDateTimeUtc,
}

#[derive(Copy, Clone, Debug, EnumIter, DeriveRelation)]
pub enum Relation {}

impl ActiveModelBehavior for ActiveModel {}
