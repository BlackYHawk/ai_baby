package com.aibaby.models

data class KickRecord(
    val id: String,
    val pregnancyId: String,
    val count: Int,
    val recordedAt: String,
    val notes: String? = null
)
