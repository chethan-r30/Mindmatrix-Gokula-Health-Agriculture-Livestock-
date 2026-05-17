package com.gokulahealth.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "milk_entries")
data class MilkEntry(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val cowId: Long,
    val timestamp: Long,
    val morningLiters: Float,
    val eveningLiters: Float
)
