//! Baby API Integration Tests
//!
//! Tests cover:
//! - GET /api/v1/families/:family_id/babies - 获取宝宝列表
//! - POST /api/v1/families/:family_id/babies - 创建宝宝
//! - GET /api/v1/babies/:id - 获取宝宝详情
//! - PUT /api/v1/babies/:id - 更新宝宝
//! - DELETE /api/v1/babies/:id - 删除宝宝
//! - GET /api/v1/babies/:id/growth-records - 获取成长记录
//! - POST /api/v1/babies/:id/growth-records - 添加成长记录
//! - GET /api/v1/babies/:id/vaccines - 获取疫苗记录
//! - POST /api/v1/babies/:id/vaccines - 添加疫苗记录
//! - GET /api/v1/babies/:id/checkups - 获取儿保记录
//! - POST /api/v1/babies/:id/checkups - 添加儿保记录

use axum::{
    body::Body,
    http::{Request, StatusCode},
    routing::{delete, get, post, put},
    Router,
};
use serde::{Deserialize, Serialize};
use serde_json::json;
use tower::ServiceExt;
use uuid::Uuid;

mod common;

fn create_test_router() -> Router {
    Router::new()
        .route("/api/v1/families/{family_id}/babies", get(list_babies))
        .route("/api/v1/families/{family_id}/babies", post(create_baby))
        .route("/api/v1/babies/{id}", get(get_baby))
        .route("/api/v1/babies/{id}", put(update_baby))
        .route("/api/v1/babies/{id}", delete(delete_baby))
        .route("/api/v1/babies/{id}/growth-records", get(list_growth_records))
        .route("/api/v1/babies/{id}/growth-records", post(add_growth_record))
        .route("/api/v1/babies/{id}/vaccines", get(list_vaccines))
        .route("/api/v1/babies/{id}/vaccines", post(add_vaccine))
        .route("/api/v1/babies/{id}/checkups", get(list_checkups))
        .route("/api/v1/babies/{id}/checkups", post(add_checkup))
}

// ============================================================================
// Handler Stubs (testing route matching only)
// ============================================================================

async fn list_babies(
    axum::extract::Path(params): axum::extract::Path<common::FamilyIdPath>,
) -> impl axum::response::IntoResponse {
    (StatusCode::OK, axum::Json(json!({ "babies": [], "family_id": params.family_id })))
}

async fn create_baby(
    axum::extract::Path(params): axum::extract::Path<common::FamilyIdPath>,
    axum::Json(req): axum::Json<common::CreateBabyRequest>,
) -> impl axum::response::IntoResponse {
    (StatusCode::CREATED, axum::Json(json!({
        "id": Uuid::new_v4().to_string(),
        "family_id": params.family_id,
        "name": req.name,
        "birth_date": req.birth_date,
        "gender": req.gender,
        "avatar_url": req.avatar_url,
        "created_at": "2024-01-01T00:00:00Z",
        "updated_at": "2024-01-01T00:00:00Z"
    })))
}

async fn get_baby(
    axum::extract::Path(params): axum::extract::Path<common::BabyIdPath>,
) -> impl axum::response::IntoResponse {
    (StatusCode::OK, axum::Json(json!({
        "id": params.id,
        "family_id": Uuid::new_v4().to_string(),
        "name": "TestBaby",
        "birth_date": "2024-01-01",
        "gender": "male",
        "avatar_url": null,
        "created_at": "2024-01-01T00:00:00Z",
        "updated_at": "2024-01-01T00:00:00Z"
    })))
}

async fn update_baby(
    axum::extract::Path(params): axum::extract::Path<common::BabyIdPath>,
    axum::Json(req): axum::Json<common::UpdateBabyRequest>,
) -> impl axum::response::IntoResponse {
    (StatusCode::OK, axum::Json(json!({
        "id": params.id,
        "family_id": Uuid::new_v4().to_string(),
        "name": req.name.unwrap_or_else(|| "UpdatedBaby".to_string()),
        "birth_date": req.birth_date,
        "gender": req.gender,
        "avatar_url": req.avatar_url,
        "created_at": "2024-01-01T00:00:00Z",
        "updated_at": "2024-01-01T00:00:00Z"
    })))
}

async fn delete_baby(
    axum::extract::Path(_params): axum::extract::Path<common::BabyIdPath>,
) -> impl axum::response::IntoResponse {
    StatusCode::NO_CONTENT
}

async fn list_growth_records(
    axum::extract::Path(params): axum::extract::Path<common::BabyIdPath>,
) -> impl axum::response::IntoResponse {
    (StatusCode::OK, axum::Json(json!({
        "growth_records": [],
        "baby_id": params.id
    })))
}

async fn add_growth_record(
    axum::extract::Path(params): axum::extract::Path<common::BabyIdPath>,
    axum::Json(req): axum::Json<common::AddGrowthRecordRequest>,
) -> impl axum::response::IntoResponse {
    (StatusCode::CREATED, axum::Json(json!({
        "id": Uuid::new_v4().to_string(),
        "baby_id": params.id,
        "record_date": req.record_date,
        "height_cm": req.height_cm,
        "weight_kg": req.weight_kg,
        "head_circumference": req.head_circumference,
        "notes": req.notes,
        "created_at": "2024-01-01T00:00:00Z"
    })))
}

async fn list_vaccines(
    axum::extract::Path(params): axum::extract::Path<common::BabyIdPath>,
) -> impl axum::response::IntoResponse {
    (StatusCode::OK, axum::Json(json!({
        "vaccines": [],
        "baby_id": params.id
    })))
}

async fn add_vaccine(
    axum::extract::Path(params): axum::extract::Path<common::BabyIdPath>,
    axum::Json(req): axum::Json<common::AddVaccineRequest>,
) -> impl axum::response::IntoResponse {
    (StatusCode::CREATED, axum::Json(json!({
        "id": Uuid::new_v4().to_string(),
        "baby_id": params.id,
        "vaccine_name": req.vaccine_name,
        "vaccine_date": req.vaccine_date,
        "dose_number": req.dose_number,
        "batch_no": req.batch_no,
        "hospital": req.hospital,
        "notes": req.notes,
        "created_at": "2024-01-01T00:00:00Z"
    })))
}

async fn list_checkups(
    axum::extract::Path(params): axum::extract::Path<common::BabyIdPath>,
) -> impl axum::response::IntoResponse {
    (StatusCode::OK, axum::Json(json!({
        "checkups": [],
        "baby_id": params.id
    })))
}

async fn add_checkup(
    axum::extract::Path(params): axum::extract::Path<common::BabyIdPath>,
    axum::Json(req): axum::Json<common::AddCheckupRequest>,
) -> impl axum::response::IntoResponse {
    (StatusCode::CREATED, axum::Json(json!({
        "id": Uuid::new_v4().to_string(),
        "baby_id": params.id,
        "checkup_date": req.checkup_date,
        "age_months": req.age_months,
        "weight_kg": req.weight_kg,
        "height_cm": req.height_cm,
        "head_circumference": req.head_circumference,
        "development_status": req.development_status,
        "doctor_name": req.doctor_name,
        "hospital": req.hospital,
        "notes": req.notes,
        "created_at": "2024-01-01T00:00:00Z"
    })))
}

// ============================================================================
// Test Cases: Baby CRUD
// ============================================================================

#[tokio::test]
async fn test_list_babies() {
    let app = create_test_router();
    let family_id = Uuid::new_v4();

    let response = app
        .oneshot(
            Request::builder()
                .method("GET")
                .uri(format!("/api/v1/families/{}/babies", family_id))
                .body(Body::empty())
                .unwrap(),
        )
        .await
        .unwrap();

    assert_eq!(response.status(), StatusCode::OK);
}

#[tokio::test]
async fn test_create_baby() {
    let app = create_test_router();
    let family_id = Uuid::new_v4();

    let request_body = json!({
        "family_id": family_id.to_string(),
        "name": "TestBaby",
        "birth_date": "2024-01-01",
        "gender": "male"
    });

    let response = app
        .oneshot(
            Request::builder()
                .method("POST")
                .uri(format!("/api/v1/families/{}/babies", family_id))
                .header("Content-Type", "application/json")
                .body(Body::from(request_body.to_string()))
                .unwrap(),
        )
        .await
        .unwrap();

    assert_eq!(response.status(), StatusCode::CREATED);
}

#[tokio::test]
async fn test_get_baby() {
    let app = create_test_router();
    let baby_id = Uuid::new_v4();

    let response = app
        .oneshot(
            Request::builder()
                .method("GET")
                .uri(format!("/api/v1/babies/{}", baby_id))
                .body(Body::empty())
                .unwrap(),
        )
        .await
        .unwrap();

    assert_eq!(response.status(), StatusCode::OK);
}

#[tokio::test]
async fn test_update_baby() {
    let app = create_test_router();
    let baby_id = Uuid::new_v4();

    let request_body = json!({
        "name": "UpdatedBaby",
        "birth_date": "2024-02-01"
    });

    let response = app
        .oneshot(
            Request::builder()
                .method("PUT")
                .uri(format!("/api/v1/babies/{}", baby_id))
                .header("Content-Type", "application/json")
                .body(Body::from(request_body.to_string()))
                .unwrap(),
        )
        .await
        .unwrap();

    assert_eq!(response.status(), StatusCode::OK);
}

#[tokio::test]
async fn test_delete_baby() {
    let app = create_test_router();
    let baby_id = Uuid::new_v4();

    let response = app
        .oneshot(
            Request::builder()
                .method("DELETE")
                .uri(format!("/api/v1/babies/{}", baby_id))
                .body(Body::empty())
                .unwrap(),
        )
        .await
        .unwrap();

    assert_eq!(response.status(), StatusCode::NO_CONTENT);
}

// ============================================================================
// Test Cases: Growth Records
// ============================================================================

#[tokio::test]
async fn test_list_growth_records() {
    let app = create_test_router();
    let baby_id = Uuid::new_v4();

    let response = app
        .oneshot(
            Request::builder()
                .method("GET")
                .uri(format!("/api/v1/babies/{}/growth-records", baby_id))
                .body(Body::empty())
                .unwrap(),
        )
        .await
        .unwrap();

    assert_eq!(response.status(), StatusCode::OK);
}

#[tokio::test]
async fn test_add_growth_record() {
    let app = create_test_router();
    let baby_id = Uuid::new_v4();

    let request_body = json!({
        "record_date": "2024-01-15",
        "height_cm": 75.5,
        "weight_kg": 10.2,
        "head_circumference": 45.0,
        "notes": "Monthly check"
    });

    let response = app
        .oneshot(
            Request::builder()
                .method("POST")
                .uri(format!("/api/v1/babies/{}/growth-records", baby_id))
                .header("Content-Type", "application/json")
                .body(Body::from(request_body.to_string()))
                .unwrap(),
        )
        .await
        .unwrap();

    assert_eq!(response.status(), StatusCode::CREATED);
}

// ============================================================================
// Test Cases: Vaccines
// ============================================================================

#[tokio::test]
async fn test_list_vaccines() {
    let app = create_test_router();
    let baby_id = Uuid::new_v4();

    let response = app
        .oneshot(
            Request::builder()
                .method("GET")
                .uri(format!("/api/v1/babies/{}/vaccines", baby_id))
                .body(Body::empty())
                .unwrap(),
        )
        .await
        .unwrap();

    assert_eq!(response.status(), StatusCode::OK);
}

#[tokio::test]
async fn test_add_vaccine() {
    let app = create_test_router();
    let baby_id = Uuid::new_v4();

    let request_body = json!({
        "vaccine_name": "MMR",
        "vaccine_date": "2024-03-15",
        "dose_number": "1st",
        "hospital": "Children's Hospital",
        "notes": "No adverse reactions"
    });

    let response = app
        .oneshot(
            Request::builder()
                .method("POST")
                .uri(format!("/api/v1/babies/{}/vaccines", baby_id))
                .header("Content-Type", "application/json")
                .body(Body::from(request_body.to_string()))
                .unwrap(),
        )
        .await
        .unwrap();

    assert_eq!(response.status(), StatusCode::CREATED);
}

// ============================================================================
// Test Cases: Checkups
// ============================================================================

#[tokio::test]
async fn test_list_checkups() {
    let app = create_test_router();
    let baby_id = Uuid::new_v4();

    let response = app
        .oneshot(
            Request::builder()
                .method("GET")
                .uri(format!("/api/v1/babies/{}/checkups", baby_id))
                .body(Body::empty())
                .unwrap(),
        )
        .await
        .unwrap();

    assert_eq!(response.status(), StatusCode::OK);
}

#[tokio::test]
async fn test_add_checkup() {
    let app = create_test_router();
    let baby_id = Uuid::new_v4();

    let request_body = json!({
        "checkup_date": "2024-03-20",
        "age_months": 6,
        "weight_kg": 8.5,
        "height_cm": 68.0,
        "head_circumference": 43.0,
        "development_status": "Normal",
        "doctor_name": "Dr. Smith",
        "hospital": "Children's Clinic",
        "notes": "Healthy baby"
    });

    let response = app
        .oneshot(
            Request::builder()
                .method("POST")
                .uri(format!("/api/v1/babies/{}/checkups", baby_id))
                .header("Content-Type", "application/json")
                .body(Body::from(request_body.to_string()))
                .unwrap(),
        )
        .await
        .unwrap();

    assert_eq!(response.status(), StatusCode::CREATED);
}

// ============================================================================
// Edge Cases: Minimal Fields
// ============================================================================

#[tokio::test]
async fn test_create_baby_with_minimal_fields() {
    let app = create_test_router();
    let family_id = Uuid::new_v4();

    let request_body = json!({
        "family_id": family_id.to_string(),
        "name": "MinimalBaby"
    });

    let response = app
        .oneshot(
            Request::builder()
                .method("POST")
                .uri(format!("/api/v1/families/{}/babies", family_id))
                .header("Content-Type", "application/json")
                .body(Body::from(request_body.to_string()))
                .unwrap(),
        )
        .await
        .unwrap();

    assert_eq!(response.status(), StatusCode::CREATED);
}

#[tokio::test]
async fn test_update_baby_partial() {
    let app = create_test_router();
    let baby_id = Uuid::new_v4();

    let request_body = json!({
        "name": "PartiallyUpdatedBaby"
    });

    let response = app
        .oneshot(
            Request::builder()
                .method("PUT")
                .uri(format!("/api/v1/babies/{}", baby_id))
                .header("Content-Type", "application/json")
                .body(Body::from(request_body.to_string()))
                .unwrap(),
        )
        .await
        .unwrap();

    assert_eq!(response.status(), StatusCode::OK);
}

#[tokio::test]
async fn test_add_growth_record_minimal() {
    let app = create_test_router();
    let baby_id = Uuid::new_v4();

    let request_body = json!({
        "record_date": "2024-01-15"
    });

    let response = app
        .oneshot(
            Request::builder()
                .method("POST")
                .uri(format!("/api/v1/babies/{}/growth-records", baby_id))
                .header("Content-Type", "application/json")
                .body(Body::from(request_body.to_string()))
                .unwrap(),
        )
        .await
        .unwrap();

    assert_eq!(response.status(), StatusCode::CREATED);
}

#[tokio::test]
async fn test_add_vaccine_minimal() {
    let app = create_test_router();
    let baby_id = Uuid::new_v4();

    let request_body = json!({
        "vaccine_name": "Hepatitis B",
        "vaccine_date": "2024-01-01"
    });

    let response = app
        .oneshot(
            Request::builder()
                .method("POST")
                .uri(format!("/api/v1/babies/{}/vaccines", baby_id))
                .header("Content-Type", "application/json")
                .body(Body::from(request_body.to_string()))
                .unwrap(),
        )
        .await
        .unwrap();

    assert_eq!(response.status(), StatusCode::CREATED);
}

#[tokio::test]
async fn test_add_checkup_minimal() {
    let app = create_test_router();
    let baby_id = Uuid::new_v4();

    let request_body = json!({
        "checkup_date": "2024-01-15"
    });

    let response = app
        .oneshot(
            Request::builder()
                .method("POST")
                .uri(format!("/api/v1/babies/{}/checkups", baby_id))
                .header("Content-Type", "application/json")
                .body(Body::from(request_body.to_string()))
                .unwrap(),
        )
        .await
        .unwrap();

    assert_eq!(response.status(), StatusCode::CREATED);
}
