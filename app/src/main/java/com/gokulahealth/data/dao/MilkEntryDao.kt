package com.gokulahealth.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.gokulahealth.model.MilkEntry

@Dao
interface MilkEntryDao {
    @Insert
    suspend fun insert(entry: MilkEntry): Long

    @Query("SELECT * FROM milk_entries WHERE cowId = :cowId ORDER BY timestamp DESC LIMIT :limit")
    suspend fun getRecentForCow(cowId: Long, limit: Int): List<MilkEntry>

    @Query("SELECT AVG(morningLiters+eveningLiters) FROM milk_entries WHERE cowId = :cowId AND timestamp >= :since")
    suspend fun monthlyAverage(cowId: Long, since: Long): Float?
}
