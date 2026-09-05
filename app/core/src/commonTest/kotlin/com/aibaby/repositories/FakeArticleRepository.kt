package com.aibaby.repositories

import com.aibaby.models.AppResult
import com.aibaby.models.Article

/**
 * Test double for [ArticleRepository] used by unit tests.
 */
class FakeArticleRepository : ArticleRepository {
    var getAllArticlesResult: AppResult<List<Article>> = AppResult.Success(emptyList())
    var getArticlesByCategoryResult: AppResult<List<Article>> = AppResult.Success(emptyList())
    var getArticleByIdResult: AppResult<Article?> = AppResult.Success(null)
    var getDailyArticleResult: AppResult<Article?> = AppResult.Success(null)
    var saveResult: AppResult<Article>? = null
    var saveAllResult: AppResult<List<Article>>? = null

    override fun getAllArticles(): AppResult<List<Article>> = getAllArticlesResult
    override fun getArticlesByCategory(category: String): AppResult<List<Article>> =
        getArticlesByCategoryResult
    override fun getArticleById(id: String): AppResult<Article?> = getArticleByIdResult
    override fun getDailyArticle(): AppResult<Article?> = getDailyArticleResult
    override fun save(article: Article): AppResult<Article> =
        saveResult ?: AppResult.Success(article)
    override fun saveAll(articles: List<Article>): AppResult<List<Article>> =
        saveAllResult ?: AppResult.Success(articles)
}

/** Convenience helper for tests: produce a deterministic [Article] fixture. */
fun sampleArticle(
    id: String = "article-1",
    title: String = "新生儿护理指南",
    category: String = "BABY_FEEDING",
): Article = Article(
    id = id,
    title = title,
    summary = "summary",
    content = "content",
    coverImageUrl = null,
    category = category,
    tags = emptyList(),
    source = null,
    publishedAt = "2026-06-16T00:00:00Z",
    createdAt = "2026-06-16T00:00:00Z",
)
