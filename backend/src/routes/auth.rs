use axum::{
    routing::post,
    Router,
};

use crate::handlers::auth_handler::{self, AuthState};

pub fn auth_routes(state: AuthState) -> Router {
    Router::new()
        .route("/send-code", post(auth_handler::send_code))
        .route("/verify-phone", post(auth_handler::verify_phone))
        .route("/wechat-login", post(auth_handler::wechat_login))
        .with_state(state)
}
