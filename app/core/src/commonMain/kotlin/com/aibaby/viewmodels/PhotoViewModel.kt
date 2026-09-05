package com.aibaby.viewmodels

import com.aibaby.models.AppResult
import com.aibaby.models.PregnancyPhoto
import com.aibaby.repositories.PhotoRepository
import com.tencent.kuikly.lifecycle.ViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class PhotoViewModel(
    private val repo: PhotoRepository,
    private val scope: CoroutineScope? = null,
) : ViewModel() {

    private val coroutineScope: CoroutineScope
        get() = scope ?: CoroutineScope(SupervisorJob() + Dispatchers.Main)

    private val _photos = MutableStateFlow<List<PregnancyPhoto>>(emptyList())
    val photos: StateFlow<List<PregnancyPhoto>> = _photos.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    fun load(pregnancyId: String = "preg-1") {
        coroutineScope.launch {
            _isLoading.value = true
            try {
                when (val r = repo.getPhotos(pregnancyId)) {
                    is AppResult.Success -> _photos.value = r.data
                    is AppResult.Error -> _error.value = r.message
                }
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun addPhoto(photo: PregnancyPhoto) {
        coroutineScope.launch {
            when (val r = repo.addPhoto(photo)) {
                is AppResult.Success -> _photos.value = _photos.value + r.data
                is AppResult.Error -> _error.value = r.message
            }
        }
    }
}
