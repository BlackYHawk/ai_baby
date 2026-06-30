use crate::error::{AppError, Result};
use crate::repositories::family_repository::FamilyRepository;
use crate::dto::family_dto::{
    FamilyDto, CreateFamilyRequest, UpdateFamilyRequest,
    FamilyMemberDto, AddFamilyMemberRequest, UpdateFamilyMemberRequest,
};
use sea_orm::DatabaseConnection;
use uuid::Uuid;

pub struct FamilyService {
    repo: FamilyRepository,
}

impl FamilyService {
    pub fn new(db: DatabaseConnection) -> Self {
        Self {
            repo: FamilyRepository::new(db),
        }
    }

    pub async fn create_family(&self, req: CreateFamilyRequest) -> Result<FamilyDto> {
        let family = self.repo.create_family(&req.name).await?;
        Ok(FamilyDto {
            id: family.id.to_string(),
            name: family.name,
            created_at: family.created_at,
        })
    }

    pub async fn get_family(&self, id: String) -> Result<FamilyDto> {
        let uuid = Uuid::parse_str(&id).map_err(|_| AppError::BadRequest("Invalid family ID".to_string()))?;
        let family = self.repo.get_family_by_id(uuid).await?
            .ok_or_else(|| AppError::NotFound("Family not found".to_string()))?;
        Ok(FamilyDto {
            id: family.id.to_string(),
            name: family.name,
            created_at: family.created_at,
        })
    }

    pub async fn update_family(&self, id: String, req: UpdateFamilyRequest) -> Result<FamilyDto> {
        let uuid = Uuid::parse_str(&id).map_err(|_| AppError::BadRequest("Invalid family ID".to_string()))?;
        let name = req.name.ok_or_else(|| AppError::BadRequest("Name is required".to_string()))?;
        let family = self.repo.update_family(uuid, &name).await?;
        Ok(FamilyDto {
            id: family.id.to_string(),
            name: family.name,
            created_at: family.created_at,
        })
    }

    pub async fn delete_family(&self, id: String) -> Result<()> {
        let uuid = Uuid::parse_str(&id).map_err(|_| AppError::BadRequest("Invalid family ID".to_string()))?;
        self.repo.delete_family(uuid).await?;
        Ok(())
    }

    pub async fn add_member(&self, family_id: String, req: AddFamilyMemberRequest) -> Result<FamilyMemberDto> {
        let fam_uuid = Uuid::parse_str(&family_id).map_err(|_| AppError::BadRequest("Invalid family ID".to_string()))?;
        let user_uuid = Uuid::parse_str(&req.user_id).map_err(|_| AppError::BadRequest("Invalid user ID".to_string()))?;
        let member = self.repo.add_member(fam_uuid, user_uuid, &req.role).await?;
        Ok(FamilyMemberDto {
            family_id: member.family_id.to_string(),
            user_id: member.user_id.to_string(),
            role: member.role,
            joined_at: member.joined_at,
        })
    }

    pub async fn get_members(&self, family_id: String) -> Result<Vec<FamilyMemberDto>> {
        let fam_uuid = Uuid::parse_str(&family_id).map_err(|_| AppError::BadRequest("Invalid family ID".to_string()))?;
        let members = self.repo.get_members_by_family_id(fam_uuid).await?;
        Ok(members
            .into_iter()
            .map(|m| FamilyMemberDto {
                family_id: m.family_id.to_string(),
                user_id: m.user_id.to_string(),
                role: m.role,
                joined_at: m.joined_at,
            })
            .collect())
    }

    pub async fn update_member_role(&self, family_id: String, user_id: String, req: UpdateFamilyMemberRequest) -> Result<FamilyMemberDto> {
        let fam_uuid = Uuid::parse_str(&family_id).map_err(|_| AppError::BadRequest("Invalid family ID".to_string()))?;
        let user_uuid = Uuid::parse_str(&user_id).map_err(|_| AppError::BadRequest("Invalid user ID".to_string()))?;
        let member = self.repo.update_member_role(fam_uuid, user_uuid, &req.role).await?;
        Ok(FamilyMemberDto {
            family_id: member.family_id.to_string(),
            user_id: member.user_id.to_string(),
            role: member.role,
            joined_at: member.joined_at,
        })
    }

    pub async fn remove_member(&self, family_id: String, user_id: String) -> Result<()> {
        let fam_uuid = Uuid::parse_str(&family_id).map_err(|_| AppError::BadRequest("Invalid family ID".to_string()))?;
        let user_uuid = Uuid::parse_str(&user_id).map_err(|_| AppError::BadRequest("Invalid user ID".to_string()))?;
        self.repo.remove_member(fam_uuid, user_uuid).await?;
        Ok(())
    }
}
