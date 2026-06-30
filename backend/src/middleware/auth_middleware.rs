use axum::{
    extract::State,
    http::{HeaderValue, StatusCode},
    middleware::Next,
    response::Response,
    Router,
};
use http::Request;
use jsonwebtoken::{decode, DecodingKey, Validation};
use serde::{Deserialize, Serialize};
use std::sync::Arc;

const AUTHORIZATION_HEADER: &str = "Authorization";
const BEARER_PREFIX: &str = "Bearer ";

#[derive(Clone, Serialize, Deserialize)]
pub struct Claims {
    pub sub: String,
    pub exp: usize,
}

#[derive(Clone, Debug)]
pub struct UserId(pub String);

unsafe impl Send for UserId {}
unsafe impl Sync for UserId {}

#[derive(Clone)]
pub struct JwtConfig {
    secret: Arc<String>,
}

impl JwtConfig {
    pub fn new(secret: String) -> Self {
        Self {
            secret: Arc::new(secret),
        }
    }

    fn validate_token(&self, token: &str) -> Result<Claims, jsonwebtoken::errors::Error> {
        let validation = Validation::default();
        let token_data = decode::<Claims>(
            token,
            &DecodingKey::from_secret(self.secret.as_bytes()),
            &validation,
        )?;
        Ok(token_data.claims)
    }
}

pub fn extract_bearer_token(auth_header: &HeaderValue) -> Option<&str> {
    let header_str = auth_header.to_str().ok()?;
    if header_str.starts_with(BEARER_PREFIX) {
        Some(&header_str[BEARER_PREFIX.len()..])
    } else {
        None
    }
}

pub async fn auth_middleware(
    State(jwt_config): State<JwtConfig>,
    mut request: Request<axum::body::Body>,
    next: Next,
) -> Result<Response, StatusCode> {
    let auth_header = request
        .headers()
        .get(AUTHORIZATION_HEADER)
        .ok_or(StatusCode::UNAUTHORIZED)?;

    let token = extract_bearer_token(auth_header).ok_or(StatusCode::UNAUTHORIZED)?;

    let claims = jwt_config
        .validate_token(token)
        .map_err(|_| StatusCode::UNAUTHORIZED)?;

    let user_id = UserId(claims.sub);
    request.extensions_mut().insert(user_id);
    Ok(next.run(request).await)
}

pub fn auth_layer(jwt_secret: String) -> impl tower::Layer<Router> {
    let config = JwtConfig::new(jwt_secret);
    axum::middleware::from_fn_with_state::<_, JwtConfig, Router>(config, auth_middleware)
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn test_extract_bearer_token_valid() {
        let header = HeaderValue::from_static("Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.test");
        let token = extract_bearer_token(&header);
        assert_eq!(token, Some("eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.test"));
    }

    #[test]
    fn test_extract_bearer_token_missing_prefix() {
        let header = HeaderValue::from_static("Token123");
        let token = extract_bearer_token(&header);
        assert_eq!(token, None);
    }

    #[test]
    fn test_extract_bearer_token_invalid_header() {
        let header = HeaderValue::from_static("");
        let token = extract_bearer_token(&header);
        assert_eq!(token, None);
    }
}
