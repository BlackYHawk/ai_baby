package com.aibaby.viewmodels

import com.aibaby.models.AppResult
import com.aibaby.models.BBTRecord
import com.aibaby.models.CheckupPre
import com.aibaby.models.IntimacyRecord
import com.aibaby.models.OvulationRecord
import com.aibaby.repositories.PreconceptionRepository
import com.tencent.kuikly.lifecycle.ViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class PreconceptionViewModel(
    private val repo: PreconceptionRepository,
    private val scope: CoroutineScope? = null,
) : ViewModel() {

    private val coroutineScope: CoroutineScope
        get() = scope ?: CoroutineScope(SupervisorJob() + Dispatchers.Main)

    private val _bbtRecords = MutableStateFlow<List<BBTRecord>>(emptyList())
    val bbtRecords: StateFlow<List<BBTRecord>> = _bbtRecords.asStateFlow()

    private val _ovulationRecords = MutableStateFlow<List<OvulationRecord>>(emptyList())
    val ovulationRecords: StateFlow<List<OvulationRecord>> = _ovulationRecords.asStateFlow()

    private val _intimacyRecords = MutableStateFlow<List<IntimacyRecord>>(emptyList())
    val intimacyRecords: StateFlow<List<IntimacyRecord>> = _intimacyRecords.asStateFlow()

    private val _checkupRecords = MutableStateFlow<List<CheckupPre>>(emptyList())
    val checkupRecords: StateFlow<List<CheckupPre>> = _checkupRecords.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    fun load(userId: String = "user-1") {
        coroutineScope.launch {
            _isLoading.value = true
            try {
                when (val r = repo.getBBTRecords(userId)) {
                    is AppResult.Success -> _bbtRecords.value = r.data
                    is AppResult.Error -> _error.value = r.message
                }
                when (val r = repo.getOvulationRecords(userId)) {
                    is AppResult.Success -> _ovulationRecords.value = r.data
                    is AppResult.Error -> _error.value = r.message
                }
                when (val r = repo.getIntimacyRecords(userId)) {
                    is AppResult.Success -> _intimacyRecords.value = r.data
                    is AppResult.Error -> _error.value = r.message
                }
                when (val r = repo.getCheckupPreRecords(userId)) {
                    is AppResult.Success -> _checkupRecords.value = r.data
                    is AppResult.Error -> _error.value = r.message
                }
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun addBBT(record: BBTRecord) {
        coroutineScope.launch {
            when (val r = repo.addBBTRecord(record)) {
                is AppResult.Success -> _bbtRecords.value = _bbtRecords.value + r.data
                is AppResult.Error -> _error.value = r.message
            }
        }
    }

    fun addOvulation(record: OvulationRecord) {
        coroutineScope.launch {
            when (val r = repo.addOvulationRecord(record)) {
                is AppResult.Success -> _ovulationRecords.value = _ovulationRecords.value + r.data
                is AppResult.Error -> _error.value = r.message
            }
        }
    }

    fun addIntimacy(record: IntimacyRecord) {
        coroutineScope.launch {
            when (val r = repo.addIntimacyRecord(record)) {
                is AppResult.Success -> _intimacyRecords.value = _intimacyRecords.value + r.data
                is AppResult.Error -> _error.value = r.message
            }
        }
    }

    fun addCheckup(record: CheckupPre) {
        coroutineScope.launch {
            when (val r = repo.addCheckupPreRecord(record)) {
                is AppResult.Success -> _checkupRecords.value = _checkupRecords.value + r.data
                is AppResult.Error -> _error.value = r.message
            }
        }
    }
}
