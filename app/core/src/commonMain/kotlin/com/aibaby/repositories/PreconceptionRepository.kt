package com.aibaby.repositories

import com.aibaby.models.AppResult
import com.aibaby.models.BBTRecord
import com.aibaby.models.CheckupPre
import com.aibaby.models.IntimacyRecord
import com.aibaby.models.OvulationRecord

interface PreconceptionRepository {
    fun getBBTRecords(userId: String): AppResult<List<BBTRecord>>
    fun addBBTRecord(record: BBTRecord): AppResult<BBTRecord>
    fun getOvulationRecords(userId: String): AppResult<List<OvulationRecord>>
    fun addOvulationRecord(record: OvulationRecord): AppResult<OvulationRecord>
    fun getIntimacyRecords(userId: String): AppResult<List<IntimacyRecord>>
    fun addIntimacyRecord(record: IntimacyRecord): AppResult<IntimacyRecord>
    fun getCheckupPreRecords(userId: String): AppResult<List<CheckupPre>>
    fun addCheckupPreRecord(record: CheckupPre): AppResult<CheckupPre>
}
