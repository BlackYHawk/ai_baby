use sqlx::{postgres::PgPoolOptions, PgPool};
use std::time::Duration;

pub async fn create_test_pool(database_url: &str) -> Result<PgPool, sqlx::Error> {
    PgPoolOptions::new()
        .max_connections(5)
        .acquire_timeout(Duration::from_secs(30))
        .connect(database_url)
        .await
}

pub async fn truncate_tables(pool: &PgPool) -> Result<(), sqlx::Error> {
    sqlx::query(
        r#"
        TRUNCATE TABLE
            users, families, family_members, babies,
            growth_records, vaccines, checkups,
            pregnancies, fetal_movements,
            reminders, articles
        CASCADE
        "#,
    )
    .execute(pool)
    .await?;
    Ok(())
}

#[cfg(test)]
mod tests {
    use super::*;

    #[tokio::test]
    #[ignore]
    async fn test_create_test_pool() {
        let database_url = std::env::var("DATABASE_URL")
            .unwrap_or_else(|_| "postgres://localhost:5432/ai_baby_test".to_string());

        let pool = create_test_pool(&database_url).await;
        assert!(pool.is_ok());

        if let Ok(pool) = pool {
            pool.close().await;
        }
    }
}
