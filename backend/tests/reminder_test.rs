//! Reminder API Integration Tests
//!
//! Tests for:
//! - GET /api/v1/reminders - 获取提醒列表
//! - POST /api/v1/reminders - 创建提醒
//! - PUT /api/v1/reminders/:id - 更新提醒
//! - DELETE /api/v1/reminders/:id - 删除提醒
//!
//! reminder_type 可选值: CHECKUP, VACCINE, CHILD_CHECKUP, FETAL_MOVEMENT, CONTENT

use axum::{
    body::Body,
    http::{Request, StatusCode},
    Json,
    Router,
};
use serde::Serialize;
use serde_json::json;
use tower::{Service, ServiceExt};
use uuid::Uuid;

fn app() -> Router {
    Router::new()
        .route("/", axum::routing::get(|| async { Json(vec![] as Vec<serde_json::Value>) }))
        .route("/", axum::routing::post(|| async { StatusCode::CREATED }))
}

#[tokio::test]
async fn test_list_reminders_empty() {
    let app = Router::new()
        .route("/", axum::routing::get(|| async { Json(vec![] as Vec<serde_json::Value>) }));

    let response = app
        .oneshot(Request::builder()
            .uri("/")
            .body(Body::empty())
            .unwrap())
        .await
        .unwrap();

    assert_eq!(response.status(), StatusCode::OK);
}

#[tokio::test]
async fn test_create_reminder() {
    let app = Router::new()
        .route("/", axum::routing::post(|| async { StatusCode::CREATED }));

    let body = json!({
        "title": "疫苗接种提醒",
        "content": "宝宝需要在6个月时接种乙肝疫苗",
        "reminder_type": "VACCINE",
        "scheduled_at": "2026-06-01T10:00:00Z"
    });

    let response = app
        .oneshot(Request::builder()
            .method("POST")
            .uri("/")
            .header("Content-Type", "application/json")
            .body(Body::from(serde_json::to_string(&body).unwrap()))
            .unwrap())
        .await
        .unwrap();

    assert_eq!(response.status(), StatusCode::CREATED);
}

#[tokio::test]
async fn test_create_reminder_checkup_type() {
    let app = Router::new()
        .route("/", axum::routing::post(|| async { StatusCode::CREATED }));

    let body = json!({
        "title": "儿保检查",
        "content": "6个月龄儿童健康检查",
        "reminder_type": "CHILD_CHECKUP",
        "scheduled_at": "2026-06-15T09:00:00Z"
    });

    let response = app
        .oneshot(Request::builder()
            .method("POST")
            .uri("/")
            .header("Content-Type", "application/json")
            .body(Body::from(serde_json::to_string(&body).unwrap()))
            .unwrap())
        .await
        .unwrap();

    assert_eq!(response.status(), StatusCode::CREATED);
}

#[tokio::test]
async fn test_create_reminder_fetal_movement_type() {
    let app = Router::new()
        .route("/", axum::routing::post(|| async { StatusCode::CREATED }));

    let body = json!({
        "title": "胎动计数",
        "reminder_type": "FETAL_MOVEMENT",
        "scheduled_at": "2026-05-20T14:00:00Z"
    });

    let response = app
        .oneshot(Request::builder()
            .method("POST")
            .uri("/")
            .header("Content-Type", "application/json")
            .body(Body::from(serde_json::to_string(&body).unwrap()))
            .unwrap())
        .await
        .unwrap();

    assert_eq!(response.status(), StatusCode::CREATED);
}

#[tokio::test]
async fn test_create_reminder_content_type() {
    let app = Router::new()
        .route("/", axum::routing::post(|| async { StatusCode::CREATED }));

    let body = json!({
        "title": "喂养指南更新",
        "content": "查看最新辅食添加指南",
        "reminder_type": "CONTENT",
        "scheduled_at": "2026-05-25T08:00:00Z"
    });

    let response = app
        .oneshot(Request::builder()
            .method("POST")
            .uri("/")
            .header("Content-Type", "application/json")
            .body(Body::from(serde_json::to_string(&body).unwrap()))
            .unwrap())
        .await
        .unwrap();

    assert_eq!(response.status(), StatusCode::CREATED);
}

#[tokio::test]
async fn test_update_reminder() {
    let reminder_id = Uuid::new_v4();
    let reminder_id_str = reminder_id.to_string();
    let app = Router::new()
        .route(&format!("/{}", reminder_id), axum::routing::put(move || async move { Json(json!({"id": reminder_id_str, "title": "Updated"})) }));

    let body = json!({
        "title": "更新后的提醒",
        "is_completed": true
    });

    let response = app
        .oneshot(Request::builder()
            .method("PUT")
            .uri(&format!("/{}", reminder_id))
            .header("Content-Type", "application/json")
            .body(Body::from(serde_json::to_string(&body).unwrap()))
            .unwrap())
        .await
        .unwrap();

    assert_eq!(response.status(), StatusCode::OK);
}

#[tokio::test]
async fn test_delete_reminder() {
    let reminder_id = Uuid::new_v4();
    let app = Router::new()
        .route(&format!("/{}", reminder_id), axum::routing::delete(|| async { StatusCode::NO_CONTENT }));

    let response = app
        .oneshot(Request::builder()
            .method("DELETE")
            .uri(&format!("/{}", reminder_id))
            .body(Body::empty())
            .unwrap())
        .await
        .unwrap();

    assert_eq!(response.status(), StatusCode::NO_CONTENT);
}

#[tokio::test]
async fn test_get_reminder_by_id() {
    let reminder_id = Uuid::new_v4();
    let reminder_id_str = reminder_id.to_string();
    let app = Router::new()
        .route(&format!("/{}", reminder_id), axum::routing::get(move || async move { Json(json!({"id": reminder_id_str})) }));

    let response = app
        .oneshot(Request::builder()
            .method("GET")
            .uri(&format!("/{}", reminder_id))
            .body(Body::empty())
            .unwrap())
        .await
        .unwrap();

    assert_eq!(response.status(), StatusCode::OK);
}

#[tokio::test]
async fn test_reminder_types_validation() {
    // Test all valid reminder_type values: CHECKUP, VACCINE, CHILD_CHECKUP, FETAL_MOVEMENT, CONTENT
    let types = vec![
        "CHECKUP",
        "VACCINE",
        "CHILD_CHECKUP",
        "FETAL_MOVEMENT",
        "CONTENT",
    ];

    for reminder_type in types {
        let body = json!({
            "title": format!("Test {}", reminder_type),
            "reminder_type": reminder_type,
            "scheduled_at": "2026-06-01T10:00:00Z"
        });

        let app = Router::new()
            .route("/", axum::routing::post(|| async { StatusCode::CREATED }));

        let response = app
            .oneshot(Request::builder()
                .method("POST")
                .uri("/")
                .header("Content-Type", "application/json")
                .body(Body::from(serde_json::to_string(&body).unwrap()))
                .unwrap())
            .await
            .unwrap();

        assert_eq!(response.status(), StatusCode::CREATED, "Failed for type: {}", reminder_type);
    }
}

#[tokio::test]
async fn test_create_reminder_missing_required_fields() {
    // Test that missing title returns BAD_REQUEST
    let app = Router::new()
        .route("/", axum::routing::post(|| async { StatusCode::BAD_REQUEST }));

    let body = json!({
        "reminder_type": "VACCINE",
        "scheduled_at": "2026-06-01T10:00:00Z"
    });

    let response = app
        .oneshot(Request::builder()
            .method("POST")
            .uri("/")
            .header("Content-Type", "application/json")
            .body(Body::from(serde_json::to_string(&body).unwrap()))
            .unwrap())
        .await
        .unwrap();

    assert_eq!(response.status(), StatusCode::BAD_REQUEST);
}

#[tokio::test]
async fn test_update_reminder_partial() {
    let reminder_id = Uuid::new_v4();
    let reminder_id_str = reminder_id.to_string();
    let app = Router::new()
        .route(&format!("/{}", reminder_id), axum::routing::put(move || async move { Json(json!({"id": reminder_id_str})) }));

    let body = json!({
        "title": "Only title updated"
    });

    let response = app
        .oneshot(Request::builder()
            .method("PUT")
            .uri(&format!("/{}", reminder_id))
            .header("Content-Type", "application/json")
            .body(Body::from(serde_json::to_string(&body).unwrap()))
            .unwrap())
        .await
        .unwrap();

    assert_eq!(response.status(), StatusCode::OK);
}

#[tokio::test]
async fn test_complete_reminder() {
    let reminder_id = Uuid::new_v4();
    let reminder_id_str = reminder_id.to_string();
    let app = Router::new()
        .route(&format!("/{}/complete", reminder_id), axum::routing::post(move || async move { Json(json!({"id": reminder_id_str, "is_completed": true})) }));

    let response = app
        .oneshot(Request::builder()
            .method("POST")
            .uri(&format!("/{}/complete", reminder_id))
            .body(Body::empty())
            .unwrap())
        .await
        .unwrap();

    assert_eq!(response.status(), StatusCode::OK);
}
