package com.aibaby.repositories

import com.aibaby.models.AppResult
import com.aibaby.models.Baby
import com.aibaby.models.Checkup
import com.aibaby.models.ErrorKind
import com.aibaby.models.GrowthRecord
import com.aibaby.models.Vaccine

/**
 * In-memory stub implementation of [BabyRepository] used until the
 * sqldelight-backed implementation lands in Task 32. All write operations
 * are no-ops; all read operations return empty results. This keeps the
 * app launchable while the real persistence layer is being built.
 */
class BabyRepositoryImpl : BabyRepository {
    override fun getBabies(familyId: String): AppResult<List<Baby>> =
        AppResult.Success(emptyList())
    override fun getBabyById(id: String): AppResult<Baby?> = AppResult.Success(null)
    override fun createBaby(baby: Baby): AppResult<Baby> = AppResult.Success(baby)
    override fun updateBaby(baby: Baby): AppResult<Baby> = AppResult.Success(baby)
    override fun deleteBaby(id: String): AppResult<Unit> = AppResult.Success(Unit)
    override fun getGrowthRecords(babyId: String): AppResult<List<GrowthRecord>> =
        AppResult.Success(emptyList())
    override fun addGrowthRecord(record: GrowthRecord): AppResult<GrowthRecord> =
        AppResult.Success(record)
    override fun getVaccines(babyId: String): AppResult<List<Vaccine>> =
        AppResult.Success(emptyList())
    override fun addVaccine(vaccine: Vaccine): AppResult<Vaccine> =
        AppResult.Success(vaccine)
    override fun getCheckups(babyId: String): AppResult<List<Checkup>> =
        AppResult.Success(emptyList())
    override fun addCheckup(checkup: Checkup): AppResult<Checkup> =
        AppResult.Success(checkup)
}
