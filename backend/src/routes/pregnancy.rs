use axum::{
    extract::State,
    routing::get,
    Router,
};
use std::sync::Arc;

use crate::handlers::pregnancy_handler::PregnancyHandler;
use crate::services::pregnancy_service::PregnancyService;
use crate::repositories::pregnancy_repository::PregnancyRepository;
use crate::error::AppError;

pub fn create_pregnancy_router(db: DatabaseConnection) -> Router {
    let repository = Arc::new(PregnancyRepository::new(db.clone()));
    let service = Arc::new(PregnancyService::new(repository));
    let handler = PregnancyHandler::new(service);

    Router::new()
        .route("/api/v1/pregnancies", get(|_| async { "pregnancies list" }))
        .route("/api/v1/pregnancies/active", get(|_| async { "active pregnancy" }))
        .route("/api/v1/pregnancies/:id", get(|_| async { "pregnancy detail" }))
        .route("/api/v1/pregnancies/:id/progress", get(|_| async { "pregnancy progress" }))
}

pub fn get_pregnancy_routes() -> Vec<(&'static str, axum::routing::MethodRouter)> {
    vec![
        ("/api/v1/pregnancies", get(|_| async { "list pregnancies" })),
        ("/api/v1/pregnancies/active", get(|_| async { "get active pregnancy" })),
        ("/api/v1/pregnancies/:id", get(|_| async { "get pregnancy by id" })),
        ("/api/v1/pregnancies/:id/progress", get(|_| async { "get pregnancy progress" })),
    ]
}
