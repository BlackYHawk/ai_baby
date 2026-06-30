package com.aibaby.repositories

import com.aibaby.models.AppResult
import com.aibaby.models.Article

/**
 * In-memory stub implementation of [ArticleRepository] used until the
 * sqldelight-backed implementation lands in Task 32. All operations are
 * no-ops that echo the input back. This keeps the app launchable while
 * the real persistence layer is being built.
 */
class ArticleRepositoryImpl : ArticleRepository {
    override fun getAllArticles(): AppResult<List<Article>> = AppResult.Success(emptyList())
    override fun getArticlesByCategory(category: String): AppResult<List<Article>> =
        AppResult.Success(emptyList())
    override fun getArticleById(id: String): AppResult<Article?> = AppResult.Success(null)
    override fun getDailyArticle(): AppResult<Article?> = AppResult.Success(null)
    override fun save(article: Article): AppResult<Article> = AppResult.Success(article)
    override fun saveAll(articles: List<Article>): AppResult<List<Article>> =
        AppResult.Success(articles)
}
