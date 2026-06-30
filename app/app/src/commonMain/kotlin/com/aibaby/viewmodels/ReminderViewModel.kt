package com.aibaby.viewmodels

import com.aibaby.models.AppResult
import com.aibaby.models.Reminder
import com.aibaby.repositories.ReminderRepository
import com.tencent.kuikly.lifecycle.ViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ReminderViewModel(
    private val reminderRepo: ReminderRepository,
    private val scope: CoroutineScope? = null
) : ViewModel() {
    private val coroutineScope: CoroutineScope
        get() = scope ?: CoroutineScope(SupervisorJob() + Dispatchers.Main)

    private val _reminders = MutableStateFlow<List<Reminder>>(emptyList())
    val reminders: StateFlow<List<Reminder>> = _reminders.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    fun load(familyId: String = "family-1") {
        coroutineScope.launch {
            _isLoading.value = true
            try {
                when (val result = reminderRepo.getReminders(familyId)) {
                    is AppResult.Success -> _reminders.value = result.data
                    is AppResult.Error -> _error.value = result.message
                }
            } finally { _isLoading.value = false }
        }
    }

    fun markComplete(id: String) {
        coroutineScope.launch {
            when (val result = reminderRepo.markComplete(id)) {
                is AppResult.Success -> load()
                is AppResult.Error -> _error.value = result.message
            }
        }
    }

    fun addReminder(reminder: Reminder) {
        coroutineScope.launch {
            when (val result = reminderRepo.addReminder(reminder)) {
                is AppResult.Success -> load()
                is AppResult.Error -> _error.value = result.message
            }
        }
    }

    fun deleteReminder(id: String) {
        coroutineScope.launch {
            when (val result = reminderRepo.deleteReminder(id)) {
                is AppResult.Success -> load()
                is AppResult.Error -> _error.value = result.message
            }
        }
    }
}
