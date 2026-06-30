use axum::{
    body::Body,
    extract::{Path, Query},
    http::StatusCode,
    routing::{delete, get, post, put},
    Json, Router,
};
use chrono::{DateTime, Utc};
use http::Request;
use serde::{Deserialize, Serialize};
use std::collections::HashMap;
use std::sync::LazyLock;
use tower::ServiceExt;

#[derive(Debug, Clone, Serialize, Deserialize)]
pub struct CreatePregnancyDto {
    pub user_id: i64,
    pub due_date: DateTime<Utc>,
    pub last_period_date: Option<DateTime<Utc>>,
    pub status: Option<String>,
}

#[derive(Debug, Clone, Serialize, Deserialize)]
pub struct UpdatePregnancyDto {
    pub due_date: Option<DateTime<Utc>>,
    pub last_period_date: Option<DateTime<Utc>>,
    pub status: Option<String>,
    pub current_week: Option<i32>,
    pub notes: Option<String>,
}

#[derive(Debug, Clone, Serialize, Deserialize)]
pub struct PregnancyResponseDto {
    pub id: i64,
    pub user_id: i64,
    pub due_date: DateTime<Utc>,
    pub last_period_date: Option<DateTime<Utc>>,
    pub status: String,
    pub current_week: Option<i32>,
    pub notes: Option<String>,
    pub created_at: DateTime<Utc>,
    pub updated_at: DateTime<Utc>,
}

#[derive(Debug, Clone, Serialize, Deserialize)]
pub struct PregnancyQueryDto {
    pub user_id: Option<i64>,
    pub status: Option<String>,
}

// Mock pregnancy storage for testing
static PREGNANCIES: LazyLock<std::sync::Mutex<HashMap<i64, PregnancyResponseDto>>> =
    LazyLock::new(|| std::sync::Mutex::new(HashMap::new()));
static NEXT_ID: LazyLock<std::sync::Mutex<i64>> = LazyLock::new(|| std::sync::Mutex::new(1));

fn reset_storage() {
    PREGNANCIES.lock().unwrap().clear();
    *NEXT_ID.lock().unwrap() = 1;
}

fn now() -> DateTime<Utc> {
    Utc::now()
}

async fn create_pregnancy(Json(dto): Json<CreatePregnancyDto>) -> (StatusCode, Json<PregnancyResponseDto>) {
    let id = {
        let mut next_id = NEXT_ID.lock().unwrap();
        let id = *next_id;
        *next_id += 1;
        id
    };

    let now_ts = now();
    let response = PregnancyResponseDto {
        id,
        user_id: dto.user_id,
        due_date: dto.due_date,
        last_period_date: dto.last_period_date,
        status: dto.status.unwrap_or_else(|| "active".to_string()),
        current_week: None,
        notes: None,
        created_at: now_ts,
        updated_at: now_ts,
    };

    PREGNANCIES.lock().unwrap().insert(id, response.clone());
    (StatusCode::CREATED, Json(response))
}

async fn list_pregnancies(Query(query): Query<PregnancyQueryDto>) -> Json<Vec<PregnancyResponseDto>> {
    let pregnancies: Vec<PregnancyResponseDto> = PREGNANCIES
        .lock()
        .unwrap()
        .values()
        .filter(|p| {
            query.user_id.map_or(true, |uid| p.user_id == uid)
                && query.status.as_ref().map_or(true, |s| p.status == *s)
        })
        .cloned()
        .collect();
    Json(pregnancies)
}

async fn get_pregnancy(Path(id): Path<i64>) -> Result<Json<PregnancyResponseDto>, StatusCode> {
    PREGNANCIES
        .lock()
        .unwrap()
        .get(&id)
        .cloned()
        .map(Json)
        .ok_or(StatusCode::NOT_FOUND)
}

async fn update_pregnancy(
    Path(id): Path<i64>,
    Json(dto): Json<UpdatePregnancyDto>,
) -> Result<Json<PregnancyResponseDto>, StatusCode> {
    let mut pregnancies = PREGNANCIES.lock().unwrap();
    let pregnancy = pregnancies.get_mut(&id).ok_or(StatusCode::NOT_FOUND)?;

    let updated = PregnancyResponseDto {
        id: pregnancy.id,
        user_id: pregnancy.user_id,
        due_date: dto.due_date.unwrap_or(pregnancy.due_date),
        last_period_date: dto.last_period_date.or(pregnancy.last_period_date.clone()),
        status: dto.status.unwrap_or_else(|| pregnancy.status.clone()),
        current_week: dto.current_week.or(pregnancy.current_week),
        notes: dto.notes.or(pregnancy.notes.clone()),
        created_at: pregnancy.created_at,
        updated_at: now(),
    };

    *pregnancy = updated.clone();
    Ok(Json(updated))
}

async fn delete_pregnancy(Path(id): Path<i64>) -> StatusCode {
    if PREGNANCIES.lock().unwrap().remove(&id).is_some() {
        StatusCode::NO_CONTENT
    } else {
        StatusCode::NOT_FOUND
    }
}

fn create_test_app() -> Router {
    Router::new()
        .route("/api/v1/pregnancies", post(create_pregnancy))
        .route("/api/v1/pregnancies", get(list_pregnancies))
        .route("/api/v1/pregnancies/{id}", get(get_pregnancy))
        .route("/api/v1/pregnancies/{id}", put(update_pregnancy))
        .route("/api/v1/pregnancies/{id}", delete(delete_pregnancy))
}

#[tokio::test]
async fn test_create_pregnancy() {
    reset_storage();

    let due_date = Utc::now();
    let app = create_test_app();

    let response = app
        .oneshot(
            Request::builder()
                .method("POST")
                .uri("/api/v1/pregnancies")
                .header("Content-Type", "application/json")
                .body(Body::from(format!(r#"{{"user_id":1,"due_date":"{}"}}"#, due_date.to_rfc3339())))
                .unwrap(),
        )
        .await
        .unwrap();

    assert_eq!(response.status(), StatusCode::CREATED);
}

#[tokio::test]
async fn test_list_pregnancies() {
    reset_storage();

    let due_date = Utc::now();
    let app = create_test_app();

    // Create a pregnancy first
    let _ = app
        .clone()
        .oneshot(
            Request::builder()
                .method("POST")
                .uri("/api/v1/pregnancies")
                .header("Content-Type", "application/json")
                .body(Body::from(format!(r#"{{"user_id":1,"due_date":"{}"}}"#, due_date.to_rfc3339())))
                .unwrap(),
        )
        .await
        .unwrap();

    // List pregnancies
    let response = app
        .oneshot(
            Request::builder()
                .method("GET")
                .uri("/api/v1/pregnancies?user_id=1")
                .body(Body::empty())
                .unwrap(),
        )
        .await
        .unwrap();

    assert_eq!(response.status(), StatusCode::OK);
}

#[tokio::test]
async fn test_get_pregnancy() {
    reset_storage();

    let due_date = Utc::now();
    let app = create_test_app();

    // Create a pregnancy first
    let response = app
        .clone()
        .oneshot(
            Request::builder()
                .method("POST")
                .uri("/api/v1/pregnancies")
                .header("Content-Type", "application/json")
                .body(Body::from(format!(r#"{{"user_id":1,"due_date":"{}"}}"#, due_date.to_rfc3339())))
                .unwrap(),
        )
        .await
        .unwrap();

    let body = axum::body::to_bytes(response.into_body(), 1024 * 1024).await.unwrap();
    let created: PregnancyResponseDto = serde_json::from_slice(&body).unwrap();

    // Get pregnancy by id
    let response = app
        .oneshot(
            Request::builder()
                .method("GET")
                .uri(format!("/api/v1/pregnancies/{}", created.id))
                .body(Body::empty())
                .unwrap(),
        )
        .await
        .unwrap();

    assert_eq!(response.status(), StatusCode::OK);
}

#[tokio::test]
async fn test_get_pregnancy_not_found() {
    let app = create_test_app();

    let response = app
        .oneshot(
            Request::builder()
                .method("GET")
                .uri("/api/v1/pregnancies/999")
                .body(Body::empty())
                .unwrap(),
        )
        .await
        .unwrap();

    assert_eq!(response.status(), StatusCode::NOT_FOUND);
}

#[tokio::test]
async fn test_update_pregnancy() {
    reset_storage();

    let due_date = Utc::now();
    let app = create_test_app();

    // Create a pregnancy first
    let response = app
        .clone()
        .oneshot(
            Request::builder()
                .method("POST")
                .uri("/api/v1/pregnancies")
                .header("Content-Type", "application/json")
                .body(Body::from(format!(r#"{{"user_id":1,"due_date":"{}"}}"#, due_date.to_rfc3339())))
                .unwrap(),
        )
        .await
        .unwrap();

    let body = axum::body::to_bytes(response.into_body(), 1024 * 1024).await.unwrap();
    let created: PregnancyResponseDto = serde_json::from_slice(&body).unwrap();

    // Update pregnancy
    let response = app
        .oneshot(
            Request::builder()
                .method("PUT")
                .uri(format!("/api/v1/pregnancies/{}", created.id))
                .header("Content-Type", "application/json")
                .body(Body::from(r#"{"status":"completed","notes":"Updated notes"}"#))
                .unwrap(),
        )
        .await
        .unwrap();

    assert_eq!(response.status(), StatusCode::OK);
}

#[tokio::test]
async fn test_delete_pregnancy() {
    reset_storage();

    let due_date = Utc::now();
    let app = create_test_app();

    // Create a pregnancy first
    let response = app
        .clone()
        .oneshot(
            Request::builder()
                .method("POST")
                .uri("/api/v1/pregnancies")
                .header("Content-Type", "application/json")
                .body(Body::from(format!(r#"{{"user_id":1,"due_date":"{}"}}"#, due_date.to_rfc3339())))
                .unwrap(),
        )
        .await
        .unwrap();

    let body = axum::body::to_bytes(response.into_body(), 1024 * 1024).await.unwrap();
    let created: PregnancyResponseDto = serde_json::from_slice(&body).unwrap();

    // Delete pregnancy
    let response = app
        .clone()
        .oneshot(
            Request::builder()
                .method("DELETE")
                .uri(format!("/api/v1/pregnancies/{}", created.id))
                .body(Body::empty())
                .unwrap(),
        )
        .await
        .unwrap();

    assert_eq!(response.status(), StatusCode::NO_CONTENT);

    // Verify it's deleted
    let response = app
        .clone()
        .oneshot(
            Request::builder()
                .method("GET")
                .uri(format!("/api/v1/pregnancies/{}", created.id))
                .body(Body::empty())
                .unwrap(),
        )
        .await
        .unwrap();

    assert_eq!(response.status(), StatusCode::NOT_FOUND);
}

#[tokio::test]
async fn test_delete_pregnancy_not_found() {
    let app = create_test_app();

    let response = app
        .oneshot(
            Request::builder()
                .method("DELETE")
                .uri("/api/v1/pregnancies/999")
                .body(Body::empty())
                .unwrap(),
        )
        .await
        .unwrap();

    assert_eq!(response.status(), StatusCode::NOT_FOUND);
}
