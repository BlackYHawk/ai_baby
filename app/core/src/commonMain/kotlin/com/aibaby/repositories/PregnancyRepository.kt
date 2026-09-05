package com.aibaby.repositories

import com.aibaby.models.AppResult
import com.aibaby.models.Pregnancy

interface PregnancyRepository {
    fun getActivePregnancy(familyId: String): AppResult<Pregnancy?>
    fun getAllPregnancies(familyId: String): AppResult<List<Pregnancy>>
    fun createPregnancy(pregnancy: Pregnancy): AppResult<Pregnancy>
    fun updatePregnancy(pregnancy: Pregnancy): AppResult<Pregnancy>
    fun endPregnancy(id: String): AppResult<Unit>
}
