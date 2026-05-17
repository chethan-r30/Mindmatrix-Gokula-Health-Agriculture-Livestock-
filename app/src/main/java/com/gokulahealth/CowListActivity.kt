package com.gokulahealth

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.gokulahealth.model.Cow
import com.gokulahealth.viewmodel.CowViewModel
import com.google.android.material.floatingactionbutton.FloatingActionButton
import kotlinx.coroutines.flow.collect

class CowListActivity : AppCompatActivity() {
    private val vm: CowViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cow_list)

        val rv = findViewById<RecyclerView>(R.id.recycler)
        rv.layoutManager = LinearLayoutManager(this)
        val adapter = CowAdapter()
        rv.adapter = adapter

        findViewById<FloatingActionButton>(R.id.addCow).setOnClickListener {
            startActivity(Intent(this, AddCowActivity::class.java))
        }

        lifecycleScope.launchWhenStarted {
            vm.cows.collect { cows ->
                adapter.submit(cows)
            }
        }

        vm.load()
    }
}
