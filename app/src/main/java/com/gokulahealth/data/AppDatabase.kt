package com.gokulahealth.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.gokulahealth.data.dao.CowDao
import com.gokulahealth.data.dao.MilkEntryDao
import com.gokulahealth.data.dao.VaccineDao
import com.gokulahealth.model.Cow
import com.gokulahealth.model.MilkEntry
import com.gokulahealth.model.Vaccine

@Database(entities = [Cow::class, MilkEntry::class, Vaccine::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun cowDao(): CowDao
    abstract fun milkEntryDao(): MilkEntryDao
    abstract fun vaccineDao(): VaccineDao

    companion object {
        @Volatile private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "gokula-db"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
