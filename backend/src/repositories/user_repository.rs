use sea_orm::entity::prelude::*;
use crate::models::user::Entity as UserEntity;
use crate::models::user::Model as UserModel;
use thiserror::Error;

#[derive(Error, Debug)]
pub enum UserRepositoryError {
    #[error("Database error: {0}")]
    Database(#[from] sea_orm::DbErr),
    #[error("User not found")]
    NotFound,
}

pub struct UserRepository;

impl UserRepository {
    pub async fn find_by_phone(
        db: &DatabaseConnection,
        phone: &str,
    ) -> Result<Option<UserModel>, UserRepositoryError> {
        let user = UserEntity::find()
            .filter(crate::models::user::Column::Phone.eq(phone))
            .one(db)
            .await?;
        Ok(user)
    }

    pub async fn find_by_id(
        db: &DatabaseConnection,
        id: &str,
    ) -> Result<Option<UserModel>, UserRepositoryError> {
        let uuid = Uuid::parse_str(id).map_err(|_| UserRepositoryError::NotFound)?;
        let user = UserEntity::find_by_id(uuid).one(db).await?;
        Ok(user)
    }

    pub async fn find_by_wechat_openid(
        db: &DatabaseConnection,
        openid: &str,
    ) -> Result<Option<UserModel>, UserRepositoryError> {
        let user = UserEntity::find()
            .filter(crate::models::user::Column::WechatOpenid.eq(openid))
            .one(db)
            .await?;
        Ok(user)
    }

    pub async fn create(
        db: &DatabaseConnection,
        phone: &str,
    ) -> Result<UserModel, UserRepositoryError> {
        let now = chrono::Utc::now();
        let user = crate::models::user::ActiveModel {
            id: Set(Uuid::new_v4()),
            phone: Set(Some(phone.to_string())),
            wechat_openid: Set(None),
            nickname: Set(None),
            avatar_url: Set(None),
            password_hash: Set(None),
            created_at: Set(now),
            updated_at: Set(now),
        }
        .insert(db)
        .await?;
        Ok(user)
    }
}
use sea_orm::Set;
