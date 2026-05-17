package com.gokulahealth.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "vaccines")
data class Vaccine(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val cowId: Long,
    val name: String,
    val dueAt: Long,
    val notified: Boolean = false
)
