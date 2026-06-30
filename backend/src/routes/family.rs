use axum::{
    routing::{get, post, put, delete},
    Router,
};
use crate::handlers::family_handler;

pub fn family_routes() -> Router {
    Router::new()
        .route("/families", post(family_handler::create_family))
        .route("/families/{id}", get(family_handler::get_family))
        .route("/families/{id}", put(family_handler::update_family))
        .route("/families/{id}", delete(family_handler::delete_family))
        .route("/families/{family_id}/members", post(family_handler::add_member))
        .route("/families/{family_id}/members", get(family_handler::get_members))
        .route("/families/{family_id}/members/{user_id}", put(family_handler::update_member_role))
        .route("/families/{family_id}/members/{user_id}", delete(family_handler::remove_member))
}
