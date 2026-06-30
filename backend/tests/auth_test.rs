//! Auth API Integration Tests
//!
//! Tests for:
//! - POST /api/v1/auth/phone/send - Send verification code
//! - POST /api/v1/auth/phone/verify - Verify phone code (code=123456)
//! - POST /api/v1/auth/wechat/login - WeChat login

use axum::{
    body::Body,
    Router,
    routing::post,
};
use http::{Request, StatusCode};
use tower::ServiceExt;
use std::sync::Arc;

use ai_baby_backend::{
    dto::auth_dto::{SendCodeRequest, VerifyCodeRequest, WechatLoginRequest},
    handlers::auth_handler::{AuthState, send_code, verify_phone, wechat_login},
    services::auth_service::AuthService,
};

async fn create_test_router() -> Router {
    let auth_service = Arc::new(AuthService::new("test-secret-key".to_string()));

    let state = AuthState {
        auth_service: auth_service.clone(),
        db: create_test_db_connection().await,
    };

    Router::new()
        .route("/send-code", post(send_code))
        .route("/verify-phone", post(verify_phone))
        .route("/wechat-login", post(wechat_login))
        .with_state(state)
}

async fn create_test_db_connection() -> sea_orm::DatabaseConnection {
    // For integration tests, we use an in-memory SQLite database
    // In production, this would connect to a test database
    todo!("Implement test database connection")
}

#[tokio::test]
async fn test_send_code_success() {
    // Arrange
    let auth_service = Arc::new(AuthService::new("test-secret-key".to_string()));
    let state = AuthState {
        auth_service,
        db: create_test_db_connection().await,
    };

    let app = Router::new()
        .route("/send-code", post(send_code))
        .with_state(state);

    let request = SendCodeRequest {
        phone: "+1234567890".to_string(),
    };

    // Act
    let response = app
        .oneshot(
            Request::builder()
                .method("POST")
                .uri("/send-code")
                .header("Content-Type", "application/json")
                .body(Body::from(serde_json::to_string(&request).unwrap()))
                .unwrap(),
        )
        .await
        .unwrap();

    // Assert
    assert_eq!(response.status(), StatusCode::OK);
}

#[tokio::test]
async fn test_send_code_invalid_phone() {
    // Arrange
    let auth_service = Arc::new(AuthService::new("test-secret-key".to_string()));
    let state = AuthState {
        auth_service,
        db: create_test_db_connection().await,
    };

    let app = Router::new()
        .route("/send-code", post(send_code))
        .with_state(state);

    let request = SendCodeRequest {
        phone: "".to_string(), // Invalid empty phone
    };

    // Act
    let response = app
        .oneshot(
            Request::builder()
                .method("POST")
                .uri("/send-code")
                .header("Content-Type", "application/json")
                .body(Body::from(serde_json::to_string(&request).unwrap()))
                .unwrap(),
        )
        .await
        .unwrap();

    // Assert - should return bad request for invalid phone
    assert_eq!(response.status(), StatusCode::BAD_REQUEST);
}

#[tokio::test]
async fn test_verify_phone_success() {
    // Arrange
    let auth_service = Arc::new(AuthService::new("test-secret-key".to_string()));

    // First send a code
    auth_service
        .send_verification_code("+1234567890")
        .await
        .unwrap();

    let state = AuthState {
        auth_service,
        db: create_test_db_connection().await,
    };

    let app = Router::new()
        .route("/verify-phone", post(verify_phone))
        .with_state(state);

    let request = VerifyCodeRequest {
        phone: "+1234567890".to_string(),
        code: "123456".to_string(), // Test code from auth_service
    };

    // Act
    let response = app
        .oneshot(
            Request::builder()
                .method("POST")
                .uri("/verify-phone")
                .header("Content-Type", "application/json")
                .body(Body::from(serde_json::to_string(&request).unwrap()))
                .unwrap(),
        )
        .await
        .unwrap();

    // Assert
    // Note: This will fail if no user exists in the test database
    // In a real integration test, you would seed the database first
    assert_eq!(response.status(), StatusCode::OK);
}

#[tokio::test]
async fn test_verify_phone_invalid_code() {
    // Arrange
    let auth_service = Arc::new(AuthService::new("test-secret-key".to_string()));

    // First send a code
    auth_service
        .send_verification_code("+1234567890")
        .await
        .unwrap();

    let state = AuthState {
        auth_service,
        db: create_test_db_connection().await,
    };

    let app = Router::new()
        .route("/verify-phone", post(verify_phone))
        .with_state(state);

    let request = VerifyCodeRequest {
        phone: "+1234567890".to_string(),
        code: "000000".to_string(), // Wrong code
    };

    // Act
    let response = app
        .oneshot(
            Request::builder()
                .method("POST")
                .uri("/verify-phone")
                .header("Content-Type", "application/json")
                .body(Body::from(serde_json::to_string(&request).unwrap()))
                .unwrap(),
        )
        .await
        .unwrap();

    // Assert - should return bad request for invalid code
    assert_eq!(response.status(), StatusCode::BAD_REQUEST);
}

#[tokio::test]
async fn test_wechat_login_not_implemented() {
    // Arrange
    let auth_service = Arc::new(AuthService::new("test-secret-key".to_string()));
    let state = AuthState {
        auth_service,
        db: create_test_db_connection().await,
    };

    let app = Router::new()
        .route("/wechat-login", post(wechat_login))
        .with_state(state);

    let request = WechatLoginRequest {
        code: "test_wechat_code".to_string(),
    };

    // Act
    let response = app
        .oneshot(
            Request::builder()
                .method("POST")
                .uri("/wechat-login")
                .header("Content-Type", "application/json")
                .body(Body::from(serde_json::to_string(&request).unwrap()))
                .unwrap(),
        )
        .await
        .unwrap();

    // Assert - WeChat login is not implemented yet
    assert_eq!(response.status(), StatusCode::BAD_REQUEST);
}

#[tokio::test]
async fn test_auth_endpoints_content_type() {
    // Arrange
    let auth_service = Arc::new(AuthService::new("test-secret-key".to_string()));
    let state = AuthState {
        auth_service,
        db: create_test_db_connection().await,
    };

    let app = Router::new()
        .route("/send-code", post(send_code))
        .with_state(state);

    let request = SendCodeRequest {
        phone: "+1234567890".to_string(),
    };

    // Act - send without content-type header
    let response = app
        .oneshot(
            Request::builder()
                .method("POST")
                .uri("/send-code")
                .body(Body::from(serde_json::to_string(&request).unwrap()))
                .unwrap(),
        )
        .await
        .unwrap();

    // Assert - should still work as JSON
    assert_eq!(response.status(), StatusCode::OK);
}
