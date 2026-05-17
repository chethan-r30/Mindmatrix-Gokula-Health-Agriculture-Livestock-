package com.gokulahealth

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.github.mikephil.charting.charts.LineChart
import com.github.mikephil.charting.data.Entry
import com.github.mikephil.charting.data.LineData
import com.github.mikephil.charting.data.LineDataSet
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import com.gokulahealth.data.AppDatabase

class MilkChartActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_milk_chart)

        val cowId = intent.getLongExtra("cowId", 0)
        val chart = findViewById<LineChart>(R.id.chart)

        CoroutineScope(Dispatchers.IO).launch {
            val entries = AppDatabase.getInstance(applicationContext).milkEntryDao().getRecentForCow(cowId, 30)
            val data = entries.reversed().mapIndexed { idx, it -> Entry(idx.toFloat(), it.morningLiters + it.eveningLiters) }
            val ds = LineDataSet(data, "Last 30 days")
            val ld = LineData(ds)
            launch(Dispatchers.Main) { chart.data = ld; chart.invalidate() }
        }
    }
}
