package com.aibaby.models

data class Article(
    val id: String,
    val title: String,
    val summary: String?,
    val content: String?,
    val coverImageUrl: String?,
    val category: String,
    val tags: List<String> = emptyList(),
    val source: String?,
    val publishedAt: String?,
    val createdAt: String
)

enum class ArticleCategory(val displayName: String) {
    PREGNANCY_CARE("孕期护理"),
    BABY_FEEDING("宝宝喂养"),
    HEALTH_SCIENCE("健康科普"),
    EARLY_EDUCATION("早教启蒙")
}