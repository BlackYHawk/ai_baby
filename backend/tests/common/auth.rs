use jsonwebtoken::{encode, EncodingKey, Header};
use serde::{Deserialize, Serialize};

#[derive(Clone, Serialize, Deserialize)]
pub struct Claims {
    pub sub: String,
    pub exp: usize,
}

pub fn generate_test_token(user_id: &str, jwt_secret: &str) -> String {
    let expiration = chrono::Utc::now()
        .checked_add_signed(chrono::Duration::hours(24))
        .expect("valid timestamp")
        .timestamp() as usize;

    let claims = Claims {
        sub: user_id.to_string(),
        exp: expiration,
    };

    encode(
        &Header::default(),
        &claims,
        &EncodingKey::from_secret(jwt_secret.as_bytes()),
    )
    .expect("valid token")
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn test_generate_test_token() {
        let user_id = "test-user-123";
        let jwt_secret = "test-secret-key";

        let token = generate_test_token(user_id, jwt_secret);
        assert!(!token.is_empty());

        let parts: Vec<&str> = token.split('.').collect();
        assert_eq!(parts.len(), 3);
    }

    #[test]
    fn test_generate_test_token_different_users() {
        let jwt_secret = "test-secret-key";

        let token1 = generate_test_token("user-1", jwt_secret);
        let token2 = generate_test_token("user-2", jwt_secret);

        assert_ne!(token1, token2);
    }
}
