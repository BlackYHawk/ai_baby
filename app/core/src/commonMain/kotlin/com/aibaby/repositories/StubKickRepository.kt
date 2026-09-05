package com.aibaby.repositories

import com.aibaby.models.AppResult
import com.aibaby.models.KickRecord

class StubKickRepository : KickRepository {
    override fun getKickRecords(pregnancyId: String): AppResult<List<KickRecord>> = AppResult.Success(emptyList())
    override fun addKickRecord(record: KickRecord): AppResult<KickRecord> = AppResult.Success(record)
    override fun getTodayKicks(pregnancyId: String): AppResult<List<KickRecord>> = AppResult.Success(emptyList())
}
