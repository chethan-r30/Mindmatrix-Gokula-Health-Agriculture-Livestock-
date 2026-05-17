package com.gokulahealth.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.gokulahealth.model.Cow

@Dao
interface CowDao {
    @Insert
    suspend fun insert(cow: Cow): Long

    @Query("SELECT * FROM cows ORDER BY id DESC")
    suspend fun getAll(): List<Cow>
}
