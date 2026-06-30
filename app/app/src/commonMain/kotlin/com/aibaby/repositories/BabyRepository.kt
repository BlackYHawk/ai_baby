package com.aibaby.repositories

import com.aibaby.models.AppResult
import com.aibaby.models.Baby
import com.aibaby.models.Checkup
import com.aibaby.models.GrowthRecord
import com.aibaby.models.Vaccine

/**
 * Skeleton repository interface for baby-related data.
 *
 * The full SQLite-backed implementation will be wired via sqldelight in Task 32.
 * For now, this interface allows the rest of the app (ViewModels, screens) to be
 * compiled and tested with a [FakeBabyRepository] in unit tests.
 */
interface BabyRepository {
    fun getBabies(familyId: String): AppResult<List<Baby>>
    fun getBabyById(id: String): AppResult<Baby?>
    fun createBaby(baby: Baby): AppResult<Baby>
    fun updateBaby(baby: Baby): AppResult<Baby>
    fun deleteBaby(id: String): AppResult<Unit>
    fun getGrowthRecords(babyId: String): AppResult<List<GrowthRecord>>
    fun addGrowthRecord(record: GrowthRecord): AppResult<GrowthRecord>
    fun getVaccines(babyId: String): AppResult<List<Vaccine>>
    fun addVaccine(vaccine: Vaccine): AppResult<Vaccine>
    fun getCheckups(babyId: String): AppResult<List<Checkup>>
    fun addCheckup(checkup: Checkup): AppResult<Checkup>
}
