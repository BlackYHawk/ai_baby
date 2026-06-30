use axum::{routing, Router};

use crate::handlers::baby_handler as handler;
use crate::AppState;

pub fn routes() -> Router<AppState> {
    Router::new()
        .route("/families/{family_id}/babies", routing::get(handler::list_babies))
        .route(
            "/families/{family_id}/babies",
            routing::post(handler::create_baby),
        )
        .route("/babies/{baby_id}", routing::get(handler::get_baby))
        .route("/babies/{baby_id}", routing::put(handler::update_baby))
        .route("/babies/{baby_id}", routing::delete(handler::delete_baby))
        .route(
            "/babies/{baby_id}/growth-records",
            routing::get(handler::list_growth_records),
        )
        .route(
            "/babies/{baby_id}/growth-records",
            routing::post(handler::add_growth_record),
        )
        .route("/babies/{baby_id}/vaccines", routing::get(handler::list_vaccines))
        .route(
            "/babies/{baby_id}/vaccines",
            routing::post(handler::add_vaccine),
        )
        .route("/babies/{baby_id}/checkups", routing::get(handler::list_checkups))
        .route(
            "/babies/{baby_id}/checkups",
            routing::post(handler::add_checkup),
        )
}
