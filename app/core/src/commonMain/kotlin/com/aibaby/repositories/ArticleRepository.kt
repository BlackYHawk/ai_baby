package com.aibaby.repositories

import com.aibaby.models.AppResult
import com.aibaby.models.Article

/**
 * Skeleton repository interface for article data.
 *
 * The full implementation will be wired via sqldelight in Task 32. For now,
 * this interface allows the rest of the app to be compiled and tested with
 * a [FakeArticleRepository] in unit tests.
 */
interface ArticleRepository {
    fun getAllArticles(): AppResult<List<Article>>
    fun getArticlesByCategory(category: String): AppResult<List<Article>>
    fun getArticleById(id: String): AppResult<Article?>
    fun getDailyArticle(): AppResult<Article?>
    fun save(article: Article): AppResult<Article>
    fun saveAll(articles: List<Article>): AppResult<List<Article>>
}
