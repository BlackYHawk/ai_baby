package com.aibaby.models

/**
 * Skeleton pregnancy record. JSON (de)serialisation helpers are intentionally
 * omitted here because the underlying Kuikly JSON API is being migrated off;
 * they will be re-added once the data layer is wired through sqldelight
 * (Task 32).
 */
data class Pregnancy(
    val id: String,
    val familyId: String,
    val motherName: String,
    val expectedDueDate: String?,
    val lastPeriodDate: String?,
    val ultrasounds: List<Ultrasound> = emptyList(),
    val fetalMovements: List<FetalMovement> = emptyList(),
    val status: String = "active",
    val endedAt: String? = null,
    val createdAt: String,
    val updatedAt: String,
)

data class Ultrasound(
    val id: String,
    val pregnancyId: String,
    val date: String,
    val gestationalWeek: Int,
    val description: String?,
    val imageUrls: List<String> = emptyList(),
    val createdAt: String,
)
