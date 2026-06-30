package com.aibaby.repositories

import com.aibaby.models.AppResult
import com.aibaby.models.PregnancyPhoto

interface PhotoRepository {
    fun getPhotos(pregnancyId: String): AppResult<List<PregnancyPhoto>>
    fun addPhoto(photo: PregnancyPhoto): AppResult<PregnancyPhoto>
    fun deletePhoto(id: String): AppResult<Unit>
}
