package com.aibaby.viewmodels

import com.aibaby.models.AppResult
import com.aibaby.models.User
import com.aibaby.repositories.UserRepository
import com.tencent.kuikly.lifecycle.ViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class SettingsViewModel(
    private val userRepo: UserRepository,
    private val scope: CoroutineScope? = null
) : ViewModel() {
    private val coroutineScope: CoroutineScope
        get() = scope ?: CoroutineScope(SupervisorJob() + Dispatchers.Main)

    private val _user = MutableStateFlow<User?>(null)
    val user: StateFlow<User?> = _user.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    fun loadUser() {
        coroutineScope.launch {
            _isLoading.value = true
            try {
                when (val result = userRepo.getCurrentUser()) {
                    is AppResult.Success -> _user.value = result.data
                    is AppResult.Error -> {}
                }
            } finally { _isLoading.value = false }
        }
    }

    fun logout() {
        coroutineScope.launch {
            userRepo.logout()
            _user.value = null
        }
    }
}
