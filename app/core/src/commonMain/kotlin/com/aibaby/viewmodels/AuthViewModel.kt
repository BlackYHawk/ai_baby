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

class AuthViewModel(
    private val userRepo: UserRepository,
    private val scope: CoroutineScope? = null
) : ViewModel() {
    private val coroutineScope: CoroutineScope
        get() = scope ?: CoroutineScope(SupervisorJob() + Dispatchers.Main)

    private val _user = MutableStateFlow<User?>(null)
    val user: StateFlow<User?> = _user.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    private val _codeSent = MutableStateFlow(false)
    val codeSent: StateFlow<Boolean> = _codeSent.asStateFlow()

    fun sendCode(phone: String) {
        coroutineScope.launch {
            when (val result = userRepo.sendVerificationCode(phone)) {
                is AppResult.Success -> _codeSent.value = true
                is AppResult.Error -> _error.value = result.message
            }
        }
    }

    fun login(phone: String, code: String) {
        coroutineScope.launch {
            _isLoading.value = true
            try {
                when (val result = userRepo.login(phone, code)) {
                    is AppResult.Success -> _user.value = result.data
                    is AppResult.Error -> _error.value = result.message
                }
            } finally { _isLoading.value = false }
        }
    }

    fun register(phone: String, code: String) {
        coroutineScope.launch {
            _isLoading.value = true
            try {
                when (val result = userRepo.register(phone, code)) {
                    is AppResult.Success -> _user.value = result.data
                    is AppResult.Error -> _error.value = result.message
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

    fun clearError() { _error.value = null }
}
