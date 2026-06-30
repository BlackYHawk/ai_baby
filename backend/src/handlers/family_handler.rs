use axum::{
    extract::{Path, State},
    Json,
};
use std::sync::Arc;
use crate::error::Result;
use crate::dto::family_dto::*;
use crate::services::family_service::FamilyService;

pub async fn create_family(
    State(service): State<Arc<FamilyService>>,
    Json(req): Json<CreateFamilyRequest>,
) -> Result<Json<FamilyDto>> {
    let family = service.create_family(req).await?;
    Ok(Json(family))
}

pub async fn get_family(
    State(service): State<Arc<FamilyService>>,
    Path(id): Path<String>,
) -> Result<Json<FamilyDto>> {
    let family = service.get_family(id).await?;
    Ok(Json(family))
}

pub async fn update_family(
    State(service): State<Arc<FamilyService>>,
    Path(id): Path<String>,
    Json(req): Json<UpdateFamilyRequest>,
) -> Result<Json<FamilyDto>> {
    let family = service.update_family(id, req).await?;
    Ok(Json(family))
}

pub async fn delete_family(
    State(service): State<Arc<FamilyService>>,
    Path(id): Path<String>,
) -> Result<Json<()>> {
    service.delete_family(id).await?;
    Ok(Json(()))
}

pub async fn add_member(
    State(service): State<Arc<FamilyService>>,
    Path(family_id): Path<String>,
    Json(req): Json<AddFamilyMemberRequest>,
) -> Result<Json<FamilyMemberDto>> {
    let member = service.add_member(family_id, req).await?;
    Ok(Json(member))
}

pub async fn get_members(
    State(service): State<Arc<FamilyService>>,
    Path(family_id): Path<String>,
) -> Result<Json<Vec<FamilyMemberDto>>> {
    let members = service.get_members(family_id).await?;
    Ok(Json(members))
}

pub async fn update_member_role(
    State(service): State<Arc<FamilyService>>,
    Path((family_id, user_id)): Path<(String, String)>,
    Json(req): Json<UpdateFamilyMemberRequest>,
) -> Result<Json<FamilyMemberDto>> {
    let member = service.update_member_role(family_id, user_id, req).await?;
    Ok(Json(member))
}

pub async fn remove_member(
    State(service): State<Arc<FamilyService>>,
    Path((family_id, user_id)): Path<(String, String)>,
) -> Result<Json<()>> {
    service.remove_member(family_id, user_id).await?;
    Ok(Json(()))
}
