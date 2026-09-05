package com.aibaby.repositories

import com.aibaby.models.AppResult
import com.aibaby.models.Reminder

interface ReminderRepository {
    fun getReminders(familyId: String): AppResult<List<Reminder>>
    fun getUpcomingReminders(familyId: String): AppResult<List<Reminder>>
    fun addReminder(reminder: Reminder): AppResult<Reminder>
    fun markComplete(id: String): AppResult<Unit>
    fun deleteReminder(id: String): AppResult<Unit>
}
