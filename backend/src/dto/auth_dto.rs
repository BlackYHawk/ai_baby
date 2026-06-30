use serde::{Deserialize, Serialize};

#[derive(Debug, Clone, Deserialize, Serialize)]
pub struct SendCodeRequest {
    pub phone: String,
}

#[derive(Debug, Clone, Deserialize, Serialize)]
pub struct VerifyCodeRequest {
    pub phone: String,
    pub code: String,
}

#[derive(Debug, Clone, Deserialize, Serialize)]
pub struct WechatLoginRequest {
    pub code: String,
}

#[derive(Debug, Clone, Serialize)]
pub struct AuthResponse {
    pub token: String,
    pub user: UserResponse,
}

#[derive(Debug, Clone, Serialize)]
pub struct UserResponse {
    pub id: String,
    pub phone: String,
    pub nickname: Option<String>,
    pub avatar_url: Option<String>,
    pub family_id: Option<String>,
}
