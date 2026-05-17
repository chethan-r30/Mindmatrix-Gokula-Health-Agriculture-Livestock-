package com.gokulahealth.repo

import android.content.Context
import com.gokulahealth.data.AppDatabase
import com.gokulahealth.model.Cow
import com.gokulahealth.model.MilkEntry
import com.gokulahealth.model.Vaccine

class CowRepository(context: Context) {
    private val db = AppDatabase.getInstance(context)

    suspend fun addCow(cow: Cow) = db.cowDao().insert(cow)
    suspend fun getCows() = db.cowDao().getAll()
    suspend fun addMilk(entry: MilkEntry) = db.milkEntryDao().insert(entry)
    suspend fun monthlyAverage(cowId: Long, since: Long) = db.milkEntryDao().monthlyAverage(cowId, since)
    suspend fun addVaccine(v: Vaccine) = db.vaccineDao().insert(v)
}
