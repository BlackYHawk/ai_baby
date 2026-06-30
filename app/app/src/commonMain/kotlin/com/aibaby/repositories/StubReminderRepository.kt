package com.aibaby.repositories

import com.aibaby.models.AppResult
import com.aibaby.models.Reminder

class ReminderRepositoryImpl : ReminderRepository {
    override fun getReminders(familyId: String): AppResult<List<Reminder>> =
        AppResult.Success(emptyList())
    override fun getUpcomingReminders(familyId: String): AppResult<List<Reminder>> =
        AppResult.Success(emptyList())
    override fun addReminder(reminder: Reminder): AppResult<Reminder> =
        AppResult.Success(reminder)
    override fun markComplete(id: String): AppResult<Unit> = AppResult.Success(Unit)
    override fun deleteReminder(id: String): AppResult<Unit> = AppResult.Success(Unit)
}
