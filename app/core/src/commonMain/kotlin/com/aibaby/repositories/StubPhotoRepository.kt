package com.aibaby.repositories

import com.aibaby.models.AppResult
import com.aibaby.models.PregnancyPhoto

class StubPhotoRepository : PhotoRepository {
    override fun getPhotos(pregnancyId: String): AppResult<List<PregnancyPhoto>> = AppResult.Success(emptyList())
    override fun addPhoto(photo: PregnancyPhoto): AppResult<PregnancyPhoto> = AppResult.Success(photo)
    override fun deletePhoto(id: String): AppResult<Unit> = AppResult.Success(Unit)
}
