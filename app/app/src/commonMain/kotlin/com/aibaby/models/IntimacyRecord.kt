package com.aibaby.models

data class IntimacyRecord(
    val id: String,
    val userId: String,
    val date: String,
    val notes: String? = null
)
