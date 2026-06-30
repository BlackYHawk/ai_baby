use axum::{
    routing::{get, post, put, delete},
    Router,
};

use crate::handlers::article_handler;

pub fn article_routes() -> Router {
    Router::new()
        .route("/", get(article_handler::list_articles))
        .route("/", post(article_handler::create_article))
        .route("/{id}", get(article_handler::get_article))
        .route("/{id}", put(article_handler::update_article))
        .route("/{id}", delete(article_handler::delete_article))
        .route("/categories", get(article_handler::list_categories))
        .route("/recommend", get(article_handler::get_recommended))
        .route("/daily", get(article_handler::get_daily))
}
