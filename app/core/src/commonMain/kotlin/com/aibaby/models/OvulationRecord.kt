package com.aibaby.models

data class OvulationRecord(
    val id: String,
    val userId: String,
    val date: String,
    val method: String,
    val result: String? = null,
    val notes: String? = null
)
