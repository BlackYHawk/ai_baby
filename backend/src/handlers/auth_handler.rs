use axum::{
    extract::State,
    Json,
};
use sea_orm::DatabaseConnection;
use std::sync::Arc;

use crate::dto::auth_dto::{SendCodeRequest, VerifyCodeRequest, WechatLoginRequest, AuthResponse};
use crate::error::AppError;
use crate::services::auth_service::AuthService;

#[derive(Clone)]
pub struct AuthState {
    pub auth_service: Arc<AuthService>,
    pub db: DatabaseConnection,
}

pub async fn send_code(
    State(state): State<AuthState>,
    Json(payload): Json<SendCodeRequest>,
) -> Result<Json<serde_json::Value>, AppError> {
    state
        .auth_service
        .send_verification_code(&payload.phone)
        .await?;

    Ok(Json(serde_json::json!({
        "success": true,
        "message": "Verification code sent"
    })))
}

pub async fn verify_phone(
    State(state): State<AuthState>,
    Json(payload): Json<VerifyCodeRequest>,
) -> Result<Json<AuthResponse>, AppError> {
    let (user, token) = state
        .auth_service
        .verify_phone_code(&state.db, &payload.phone, &payload.code)
        .await?;

    let user_response = crate::dto::auth_dto::UserResponse {
        id: user.id.to_string(),
        phone: user.phone.unwrap_or_default(),
        nickname: user.nickname,
        avatar_url: user.avatar_url,
        family_id: None,
    };

    Ok(Json(AuthResponse {
        token,
        user: user_response,
    }))
}

pub async fn wechat_login(
    State(state): State<AuthState>,
    Json(payload): Json<WechatLoginRequest>,
) -> Result<Json<AuthResponse>, AppError> {
    let response = state
        .auth_service
        .wechat_login(&payload.code)
        .await?;

    Ok(Json(response))
}
