package com.gokulahealth

import android.app.Application
import com.gokulahealth.data.AppDatabase
import com.gokulahealth.model.Cow
import com.gokulahealth.model.MilkEntry
import com.gokulahealth.model.Vaccine
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class GokulaApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        seedDataIfNeeded()
    }

    private fun seedDataIfNeeded() {
        CoroutineScope(Dispatchers.IO).launch {
            val db = AppDatabase.getInstance(applicationContext)
            val cows = db.cowDao().getAll()
            if (cows.isEmpty()) {
                val c1 = Cow(earTag = "ET-1001", name = "Gokula-1", photoPath = null)
                val c2 = Cow(earTag = "ET-1002", name = "Gokula-2", photoPath = null)
                val id1 = db.cowDao().insert(c1)
                val id2 = db.cowDao().insert(c2)

                val now = System.currentTimeMillis()
                val dayMs = 24L * 60 * 60 * 1000
                for (i in 1..10) {
                    db.milkEntryDao().insert(MilkEntry(cowId = id1, timestamp = now - i * dayMs, morningLiters = 6f + i % 3, eveningLiters = 4f + i % 2))
                    db.milkEntryDao().insert(MilkEntry(cowId = id2, timestamp = now - i * dayMs, morningLiters = 5f + i % 4, eveningLiters = 3f + i % 3))
                }

                // Add a vaccine due tomorrow for demo
                val vid = db.vaccineDao().insert(Vaccine(cowId = id1, name = "FMD", dueAt = now + dayMs))
                // schedule a local alarm for demo purposes
                AlarmScheduler.scheduleVaccineReminder(applicationContext, now + dayMs, vid.toInt())
            }
        }
    }
}
