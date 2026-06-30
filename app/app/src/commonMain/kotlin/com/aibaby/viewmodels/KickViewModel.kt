package com.aibaby.viewmodels

import com.aibaby.models.AppResult
import com.aibaby.models.KickRecord
import com.aibaby.repositories.KickRepository
import com.tencent.kuikly.lifecycle.ViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class KickViewModel(
    private val repo: KickRepository,
    private val scope: CoroutineScope? = null,
) : ViewModel() {

    private val coroutineScope: CoroutineScope
        get() = scope ?: CoroutineScope(SupervisorJob() + Dispatchers.Main)

    private val _todayKicks = MutableStateFlow<List<KickRecord>>(emptyList())
    val todayKicks: StateFlow<List<KickRecord>> = _todayKicks.asStateFlow()

    private val _records = MutableStateFlow<List<KickRecord>>(emptyList())
    val records: StateFlow<List<KickRecord>> = _records.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    fun load(pregnancyId: String = "preg-1") {
        coroutineScope.launch {
            _isLoading.value = true
            try {
                when (val r = repo.getTodayKicks(pregnancyId)) {
                    is AppResult.Success -> _todayKicks.value = r.data
                    is AppResult.Error -> _error.value = r.message
                }
                when (val r = repo.getKickRecords(pregnancyId)) {
                    is AppResult.Success -> _records.value = r.data
                    is AppResult.Error -> _error.value = r.message
                }
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun recordKick(record: KickRecord) {
        coroutineScope.launch {
            when (val r = repo.addKickRecord(record)) {
                is AppResult.Success -> _todayKicks.value = _todayKicks.value + r.data
                is AppResult.Error -> _error.value = r.message
            }
        }
    }
}
