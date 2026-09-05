package com.aibaby.models

data class CheckupPre(
    val id: String,
    val userId: String,
    val checkupDate: String,
    val title: String,
    val hospital: String,
    val result: String? = null,
    val notes: String? = null
)
