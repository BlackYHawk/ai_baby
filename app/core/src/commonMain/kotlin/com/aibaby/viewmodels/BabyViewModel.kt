package com.aibaby.viewmodels

import com.aibaby.models.*
import com.aibaby.repositories.BabyRepository
import com.tencent.kuikly.lifecycle.ViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class BabyViewModel(
    private val babyRepo: BabyRepository,
    private val scope: CoroutineScope? = null
) : ViewModel() {
    private val coroutineScope: CoroutineScope
        get() = scope ?: CoroutineScope(SupervisorJob() + Dispatchers.Main)

    private val _babies = MutableStateFlow<List<Baby>>(emptyList())
    val babies: StateFlow<List<Baby>> = _babies.asStateFlow()

    private val _selectedBaby = MutableStateFlow<Baby?>(null)
    val selectedBaby: StateFlow<Baby?> = _selectedBaby.asStateFlow()

    private val _growthRecords = MutableStateFlow<List<GrowthRecord>>(emptyList())
    val growthRecords: StateFlow<List<GrowthRecord>> = _growthRecords.asStateFlow()

    private val _vaccines = MutableStateFlow<List<Vaccine>>(emptyList())
    val vaccines: StateFlow<List<Vaccine>> = _vaccines.asStateFlow()

    private val _checkups = MutableStateFlow<List<Checkup>>(emptyList())
    val checkups: StateFlow<List<Checkup>> = _checkups.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    fun loadBabies(familyId: String = "family-1") {
        coroutineScope.launch {
            _isLoading.value = true
            try {
                when (val result = babyRepo.getBabies(familyId)) {
                    is AppResult.Success -> _babies.value = result.data
                    is AppResult.Error -> _error.value = result.message
                }
            } finally { _isLoading.value = false }
        }
    }

    fun selectBaby(baby: Baby) {
        _selectedBaby.value = baby
        loadBabyDetails(baby.id)
    }

    private fun loadBabyDetails(babyId: String) {
        coroutineScope.launch {
            when (val result = babyRepo.getGrowthRecords(babyId)) {
                is AppResult.Success -> _growthRecords.value = result.data
                is AppResult.Error -> {}
            }
            when (val result = babyRepo.getVaccines(babyId)) {
                is AppResult.Success -> _vaccines.value = result.data
                is AppResult.Error -> {}
            }
            when (val result = babyRepo.getCheckups(babyId)) {
                is AppResult.Success -> _checkups.value = result.data
                is AppResult.Error -> {}
            }
        }
    }

    fun addGrowthRecord(record: GrowthRecord) {
        coroutineScope.launch {
            when (val result = babyRepo.addGrowthRecord(record)) {
                is AppResult.Success -> loadBabyDetails(record.babyId)
                is AppResult.Error -> _error.value = result.message
            }
        }
    }

    fun addVaccine(vaccine: Vaccine) {
        coroutineScope.launch {
            when (val result = babyRepo.addVaccine(vaccine)) {
                is AppResult.Success -> loadBabyDetails(vaccine.babyId)
                is AppResult.Error -> _error.value = result.message
            }
        }
    }

    fun addCheckup(checkup: Checkup) {
        coroutineScope.launch {
            when (val result = babyRepo.addCheckup(checkup)) {
                is AppResult.Success -> loadBabyDetails(checkup.babyId)
                is AppResult.Error -> _error.value = result.message
            }
        }
    }
}
