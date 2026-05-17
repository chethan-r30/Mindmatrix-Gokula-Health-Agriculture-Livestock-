package com.gokulahealth

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import com.gokulahealth.data.AppDatabase
import com.gokulahealth.model.MilkEntry

class MilkDiaryActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_milk_diary)

        val cowId = intent.getLongExtra("cowId", 0)
        val morning = findViewById<EditText>(R.id.morning)
        val evening = findViewById<EditText>(R.id.evening)
        findViewById<Button>(R.id.saveMilk).setOnClickListener {
            val m = morning.text.toString().toFloatOrNull() ?: 0f
            val e = evening.text.toString().toFloatOrNull() ?: 0f
            CoroutineScope(Dispatchers.IO).launch {
                AppDatabase.getInstance(applicationContext).milkEntryDao().insert(
                    MilkEntry(cowId = cowId, timestamp = System.currentTimeMillis(), morningLiters = m, eveningLiters = e)
                )
                finish()
            }
        }
    }
}
