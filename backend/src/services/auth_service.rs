use chrono::{Duration, Utc};
use jsonwebtoken::{decode, encode, DecodingKey, EncodingKey, Header, Validation};
use sea_orm::DatabaseConnection;
use serde::{Deserialize, Serialize};
use std::sync::Arc;
use std::time::Duration as StdDuration;
use thiserror::Error;
use tokio::sync::RwLock;
use std::collections::HashMap;

use crate::dto::auth_dto::AuthResponse;
use crate::error::AppError;
use crate::repositories::user_repository::{UserRepository, UserRepositoryError};

const TEST_CODE: &str = "123456";
const TOKEN_EXPIRY_HOURS: i64 = 24 * 7;

#[derive(Error, Debug)]
pub enum AuthServiceError {
    #[error("Invalid credentials")]
    InvalidCredentials,
    #[error("User not found")]
    UserNotFound,
    #[error("Token generation failed: {0}")]
    TokenError(#[from] jsonwebtoken::errors::Error),
    #[error("Repository error: {0}")]
    RepositoryError(#[from] UserRepositoryError),
    #[error("Invalid verification code")]
    InvalidCode,
    #[error("WeChat login failed")]
    WeChatLoginFailed,
}

#[derive(Clone)]
pub struct AuthService {
    jwt_secret: Arc<String>,
    code_store: Arc<RwLock<HashMap<String, (String, std::time::Instant)>>>,
}

#[derive(Debug, Serialize, Deserialize)]
pub struct Claims {
    pub sub: String,
    pub exp: usize,
    pub phone: String,
}

impl AuthService {
    pub fn new(jwt_secret: String) -> Self {
        Self {
            jwt_secret: Arc::new(jwt_secret),
            code_store: Arc::new(RwLock::new(HashMap::new())),
        }
    }

    pub fn generate_token(&self, user_id: &str, phone: &str) -> Result<String, AuthServiceError> {
        let expiration = Utc::now()
            .checked_add_signed(Duration::hours(TOKEN_EXPIRY_HOURS))
            .expect("valid timestamp")
            .timestamp() as usize;

        let claims = Claims {
            sub: user_id.to_string(),
            exp: expiration,
            phone: phone.to_string(),
        };

        let token = encode(
            &Header::default(),
            &claims,
            &EncodingKey::from_secret(self.jwt_secret.as_bytes()),
        )?;

        Ok(token)
    }

    pub fn verify_token(&self, token: &str) -> Result<Claims, AuthServiceError> {
        let validation = Validation::default();
        let token_data = decode::<Claims>(
            token,
            &DecodingKey::from_secret(self.jwt_secret.as_bytes()),
            &validation,
        )?;
        Ok(token_data.claims)
    }

    pub async fn send_verification_code(&self, phone: &str) -> Result<(), AuthServiceError> {
        let mut store = self.code_store.write().await;
        store.insert(
            phone.to_string(),
            (TEST_CODE.to_string(), std::time::Instant::now()),
        );
        tracing::info!("Verification code for {}: {}", phone, TEST_CODE);
        Ok(())
    }

    pub async fn verify_phone_code(
        &self,
        db: &DatabaseConnection,
        phone: &str,
        code: &str,
    ) -> Result<(crate::models::user::Model, String), AuthServiceError> {
        let store = self.code_store.read().await;
        let is_valid = store.get(phone).map(|(stored_code, timestamp)| {
            *stored_code == code && timestamp.elapsed() < StdDuration::from_secs(300)
        }).unwrap_or(false);
        drop(store);

        if !is_valid {
            return Err(AuthServiceError::InvalidCode);
        }

        let user = UserRepository::find_by_phone(db, phone).await?
            .ok_or(AuthServiceError::UserNotFound)?;

        let token = self.generate_token(&user.id.to_string(), user.phone.as_deref().unwrap_or(""))?;
        Ok((user, token))
    }

    pub async fn wechat_login(
        &self,
        _code: &str,
    ) -> Result<AuthResponse, AuthServiceError> {
        Err(AuthServiceError::WeChatLoginFailed)
    }
}

impl From<AuthServiceError> for AppError {
    fn from(err: AuthServiceError) -> Self {
        match err {
            AuthServiceError::InvalidCredentials => AppError::Unauthorized,
            AuthServiceError::UserNotFound => AppError::NotFound("User not found".to_string()),
            AuthServiceError::TokenError(_) => AppError::Unauthorized,
            AuthServiceError::RepositoryError(_) => AppError::InternalError,
            AuthServiceError::InvalidCode => AppError::BadRequest("Invalid verification code".to_string()),
            AuthServiceError::WeChatLoginFailed => AppError::BadRequest("WeChat login failed".to_string()),
        }
    }
}
