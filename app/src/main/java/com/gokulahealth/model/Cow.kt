package com.gokulahealth.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cows")
data class Cow(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val earTag: String,
    val name: String?,
    val photoPath: String?
)
