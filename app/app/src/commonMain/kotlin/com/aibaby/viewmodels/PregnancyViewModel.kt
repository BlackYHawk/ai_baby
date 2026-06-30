package com.aibaby.viewmodels

import com.aibaby.models.AppResult
import com.aibaby.models.Pregnancy
import com.aibaby.repositories.PregnancyRepository
import com.tencent.kuikly.lifecycle.ViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class PregnancyViewModel(
    private val pregnancyRepo: PregnancyRepository,
    private val scope: CoroutineScope? = null
) : ViewModel() {
    private val coroutineScope: CoroutineScope
        get() = scope ?: CoroutineScope(SupervisorJob() + Dispatchers.Main)

    private val _pregnancy = MutableStateFlow<Pregnancy?>(null)
    val pregnancy: StateFlow<Pregnancy?> = _pregnancy.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    fun load(familyId: String = "family-1") {
        coroutineScope.launch {
            _isLoading.value = true
            try {
                when (val result = pregnancyRepo.getActivePregnancy(familyId)) {
                    is AppResult.Success -> _pregnancy.value = result.data
                    is AppResult.Error -> _error.value = result.message
                }
            } finally { _isLoading.value = false }
        }
    }

    fun endPregnancy(id: String) {
        coroutineScope.launch {
            when (val result = pregnancyRepo.endPregnancy(id)) {
                is AppResult.Success -> _pregnancy.value = null
                is AppResult.Error -> _error.value = result.message
            }
        }
    }
}
