package com.aibaby.models

data class Reminder(
    val id: String,
    val familyId: String,
    val reminderType: ReminderType,
    val title: String,
    val scheduledAt: String,
    val isCompleted: Boolean = false,
    val metadata: Map<String, Any> = emptyMap(),
    val createdAt: String
)

enum class ReminderType(val displayName: String, val defaultTiming: String) {
    CHECKUP("产检提醒", "产检前1天+当天"),
    VACCINE("疫苗提醒", "接种前3天+当天"),
    CHILD_CHECKUP("儿保提醒", "儿保前3天+当天"),
    FETAL_MOVEMENT("胎动计数", "每天20:00"),
    CONTENT("内容推送", "每天09:00")
}
