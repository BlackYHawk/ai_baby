package com.aibaby.models

import com.tencent.kuikly.core.nvi.serialization.json.JSONObject

data class Baby(
    val id: String,
    val familyId: String,
    val name: String,
    val birthDate: String?,
    val gender: String?,
    val avatarUrl: String?,
    val createdAt: String,
    val updatedAt: String
) {
    val age: String
        get() = if (birthDate == null) "未设置生日" else "已设置生日"

    fun toJson(): JSONObject = JSONObject().apply {
        put("id", id)
        put("family_id", familyId)
        put("name", name)
        put("birth_date", birthDate)
        put("gender", gender)
        put("avatar_url", avatarUrl)
        put("created_at", createdAt)
        put("updated_at", updatedAt)
    }
}

data class GrowthRecord(
    val id: String,
    val babyId: String,
    val recordDate: String,
    val heightCm: Float?,
    val weightKg: Float?,
    val headCircumference: Float?,
    val notes: String?,
    val createdAt: String = ""
) {
    fun toJson(): JSONObject = JSONObject().apply {
        put("id", id)
        put("baby_id", babyId)
        put("record_date", recordDate)
        put("height_cm", heightCm)
        put("weight_kg", weightKg)
        put("head_circumference", headCircumference)
        put("notes", notes)
    }
}

data class Vaccine(
    val id: String,
    val babyId: String,
    val vaccineName: String,
    val vaccineDate: String,
    val doseNumber: Int,
    val batchNo: String?,
    val hospital: String?,
    val notes: String?,
    val createdAt: String = ""
) {
    fun toJson(): JSONObject = JSONObject().apply {
        put("id", id)
        put("baby_id", babyId)
        put("vaccine_name", vaccineName)
        put("vaccine_date", vaccineDate)
        put("dose_number", doseNumber)
        put("batch_no", batchNo)
        put("hospital", hospital)
        put("notes", notes)
    }
}

data class Checkup(
    val id: String,
    val babyId: String,
    val checkupDate: String,
    val ageMonths: Int?,
    val weightKg: Float?,
    val heightCm: Float?,
    val headCircumference: Float?,
    val developmentStatus: String?,
    val doctorName: String?,
    val hospital: String?,
    val notes: String?,
    val createdAt: String = ""
) {
    fun toJson(): JSONObject = JSONObject().apply {
        put("id", id)
        put("baby_id", babyId)
        put("checkup_date", checkupDate)
        put("age_months", ageMonths)
        put("weight_kg", weightKg)
        put("height_cm", heightCm)
        put("head_circumference", headCircumference)
        put("development_status", developmentStatus)
        put("doctor_name", doctorName)
        put("hospital", hospital)
        put("notes", notes)
    }
}

data class FetalMovement(
    val id: String,
    val pregnancyId: String,
    val count: Int,
    val recordedAt: String,
    val notes: String? = null
) {
    fun toJson(): JSONObject = JSONObject().apply {
        put("id", id)
        put("pregnancy_id", pregnancyId)
        put("count", count)
        put("recorded_at", recordedAt)
        put("notes", notes)
    }
}
