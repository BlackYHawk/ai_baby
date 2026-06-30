package com.aibaby.models

data class BBTRecord(
    val id: String,
    val userId: String,
    val date: String,
    val temperature: Float,
    val notes: String? = null
)
