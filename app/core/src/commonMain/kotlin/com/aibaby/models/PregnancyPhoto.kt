package com.aibaby.models

data class PregnancyPhoto(
    val id: String,
    val pregnancyId: String,
    val week: Int,
    val imageUrl: String,
    val caption: String? = null,
    val createdAt: String
)
