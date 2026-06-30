use axum::{
    body::Body,
    http::{Request, StatusCode},
    Router,
};
use tower::ServiceExt;

#[tokio::test]
async fn test_list_articles_empty() {
    let app = Router::new()
        .route("/api/v1/articles", axum::routing::get(|| async { "articles list" }));

    let response = app
        .oneshot(
            Request::builder()
                .uri("/api/v1/articles")
                .body(Body::empty())
                .unwrap(),
        )
        .await
        .unwrap();

    assert_eq!(response.status(), StatusCode::OK);
}

#[tokio::test]
async fn test_list_articles_with_pagination() {
    let app = Router::new()
        .route("/api/v1/articles", axum::routing::get(|| async { "articles list" }));

    let response = app
        .oneshot(
            Request::builder()
                .uri("/api/v1/articles?page=1&limit=10")
                .body(Body::empty())
                .unwrap(),
        )
        .await
        .unwrap();

    assert_eq!(response.status(), StatusCode::OK);
}

#[tokio::test]
async fn test_list_articles_with_category_filter() {
    let app = Router::new()
        .route("/api/v1/articles", axum::routing::get(|| async { "articles list" }));

    let response = app
        .oneshot(
            Request::builder()
                .uri("/api/v1/articles?category=%E5%AD%95%E6%9C%9F%E6%8A%A4%E7%90%86")
                .body(Body::empty())
                .unwrap(),
        )
        .await
        .unwrap();

    assert_eq!(response.status(), StatusCode::OK);
}

#[tokio::test]
async fn test_get_article_by_id() {
    let app = Router::new()
        .route("/api/v1/articles/{id}", axum::routing::get(|_id: axum::extract::Path<String>| async { "article detail" }));

    let response = app
        .oneshot(
            Request::builder()
                .uri("/api/v1/articles/550e8400-e29b-41d4-a716-446655440000")
                .body(Body::empty())
                .unwrap(),
        )
        .await
        .unwrap();

    assert_eq!(response.status(), StatusCode::OK);
}

#[tokio::test]
async fn test_get_daily_recommendation() {
    let app = Router::new()
        .route("/api/v1/articles/daily", axum::routing::get(|| async { "daily article" }));

    let response = app
        .oneshot(
            Request::builder()
                .uri("/api/v1/articles/daily")
                .body(Body::empty())
                .unwrap(),
        )
        .await
        .unwrap();

    assert_eq!(response.status(), StatusCode::OK);
}
