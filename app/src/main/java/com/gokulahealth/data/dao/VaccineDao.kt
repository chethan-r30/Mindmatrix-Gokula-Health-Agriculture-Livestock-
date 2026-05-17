package com.gokulahealth.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.gokulahealth.model.Vaccine

@Dao
interface VaccineDao {
    @Insert
    suspend fun insert(vaccine: Vaccine): Long

    @Query("SELECT * FROM vaccines WHERE dueAt <= :until")
    suspend fun dueBefore(until: Long): List<Vaccine>
}
