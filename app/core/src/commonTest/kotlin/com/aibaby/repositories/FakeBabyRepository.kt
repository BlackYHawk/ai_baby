package com.aibaby.repositories

import com.aibaby.models.AppResult
import com.aibaby.models.Baby
import com.aibaby.models.Checkup
import com.aibaby.models.ErrorKind
import com.aibaby.models.GrowthRecord
import com.aibaby.models.Vaccine

/**
 * Test double for [BabyRepository] used by unit tests. Tests configure
 * the desired result via the `*Result` properties before exercising the
 * system under test.
 */
class FakeBabyRepository : BabyRepository {

    var getBabiesResult: AppResult<List<Baby>> = AppResult.Success(emptyList())
    var getBabyByIdResult: AppResult<Baby?> = AppResult.Success(null)
    var createBabyResult: AppResult<Baby>? = null
    var updateBabyResult: AppResult<Baby>? = null
    var deleteBabyResult: AppResult<Unit> = AppResult.Success(Unit)
    var getGrowthRecordsResult: AppResult<List<GrowthRecord>> = AppResult.Success(emptyList())
    var addGrowthRecordResult: AppResult<GrowthRecord>? = null
    var getVaccinesResult: AppResult<List<Vaccine>> = AppResult.Success(emptyList())
    var addVaccineResult: AppResult<Vaccine>? = null
    var getCheckupsResult: AppResult<List<Checkup>> = AppResult.Success(emptyList())
    var addCheckupResult: AppResult<Checkup>? = null

    override fun getBabies(familyId: String): AppResult<List<Baby>> = getBabiesResult
    override fun getBabyById(id: String): AppResult<Baby?> = getBabyByIdResult
    override fun createBaby(baby: Baby): AppResult<Baby> =
        createBabyResult ?: AppResult.Success(baby)
    override fun updateBaby(baby: Baby): AppResult<Baby> =
        updateBabyResult ?: AppResult.Success(baby)
    override fun deleteBaby(id: String): AppResult<Unit> = deleteBabyResult
    override fun getGrowthRecords(babyId: String): AppResult<List<GrowthRecord>> =
        getGrowthRecordsResult
    override fun addGrowthRecord(record: GrowthRecord): AppResult<GrowthRecord> =
        addGrowthRecordResult ?: AppResult.Success(record)
    override fun getVaccines(babyId: String): AppResult<List<Vaccine>> = getVaccinesResult
    override fun addVaccine(vaccine: Vaccine): AppResult<Vaccine> =
        addVaccineResult ?: AppResult.Success(vaccine)
    override fun getCheckups(babyId: String): AppResult<List<Checkup>> = getCheckupsResult
    override fun addCheckup(checkup: Checkup): AppResult<Checkup> =
        addCheckupResult ?: AppResult.Success(checkup)
}

/** Convenience helper for tests: produce a deterministic [Baby] fixture. */
fun sampleBaby(
    id: String = "baby-1",
    name: String = "小宝",
    familyId: String = "family-1",
): Baby = Baby(
    id = id,
    familyId = familyId,
    name = name,
    birthDate = null,
    gender = null,
    avatarUrl = null,
    createdAt = "2026-06-16T00:00:00Z",
    updatedAt = "2026-06-16T00:00:00Z",
)

/** Convenience helper for producing a network-style error result. */
fun networkError(message: String = "timeout"): AppResult.Error =
    AppResult.Error(ErrorKind.Network, message)
