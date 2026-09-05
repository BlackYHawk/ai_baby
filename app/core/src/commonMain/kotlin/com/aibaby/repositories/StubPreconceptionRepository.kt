package com.aibaby.repositories

import com.aibaby.models.AppResult
import com.aibaby.models.BBTRecord
import com.aibaby.models.CheckupPre
import com.aibaby.models.IntimacyRecord
import com.aibaby.models.OvulationRecord

class StubPreconceptionRepository : PreconceptionRepository {
    override fun getBBTRecords(userId: String): AppResult<List<BBTRecord>> = AppResult.Success(emptyList())
    override fun addBBTRecord(record: BBTRecord): AppResult<BBTRecord> = AppResult.Success(record)
    override fun getOvulationRecords(userId: String): AppResult<List<OvulationRecord>> = AppResult.Success(emptyList())
    override fun addOvulationRecord(record: OvulationRecord): AppResult<OvulationRecord> = AppResult.Success(record)
    override fun getIntimacyRecords(userId: String): AppResult<List<IntimacyRecord>> = AppResult.Success(emptyList())
    override fun addIntimacyRecord(record: IntimacyRecord): AppResult<IntimacyRecord> = AppResult.Success(record)
    override fun getCheckupPreRecords(userId: String): AppResult<List<CheckupPre>> = AppResult.Success(emptyList())
    override fun addCheckupPreRecord(record: CheckupPre): AppResult<CheckupPre> = AppResult.Success(record)
}
