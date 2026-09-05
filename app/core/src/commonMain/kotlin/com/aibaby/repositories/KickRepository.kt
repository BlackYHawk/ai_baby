package com.aibaby.repositories

import com.aibaby.models.AppResult
import com.aibaby.models.KickRecord

interface KickRepository {
    fun getKickRecords(pregnancyId: String): AppResult<List<KickRecord>>
    fun addKickRecord(record: KickRecord): AppResult<KickRecord>
    fun getTodayKicks(pregnancyId: String): AppResult<List<KickRecord>>
}
