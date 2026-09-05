package com.aibaby.repositories

import com.aibaby.models.AppResult
import com.aibaby.models.Pregnancy

class PregnancyRepositoryImpl : PregnancyRepository {
    override fun getActivePregnancy(familyId: String): AppResult<Pregnancy?> =
        AppResult.Success(null)
    override fun getAllPregnancies(familyId: String): AppResult<List<Pregnancy>> =
        AppResult.Success(emptyList())
    override fun createPregnancy(pregnancy: Pregnancy): AppResult<Pregnancy> =
        AppResult.Success(pregnancy)
    override fun updatePregnancy(pregnancy: Pregnancy): AppResult<Pregnancy> =
        AppResult.Success(pregnancy)
    override fun endPregnancy(id: String): AppResult<Unit> = AppResult.Success(Unit)
}
