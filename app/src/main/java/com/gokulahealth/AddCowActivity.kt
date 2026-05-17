package com.gokulahealth

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.gokulahealth.model.Cow
import com.gokulahealth.viewmodel.CowViewModel

class AddCowActivity : AppCompatActivity() {
    private val vm: CowViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_cow)

        val ear = findViewById<EditText>(R.id.earTag)
        val name = findViewById<EditText>(R.id.name)
        findViewById<Button>(R.id.save).setOnClickListener {
            val cow = Cow(earTag = ear.text.toString(), name = name.text.toString(), photoPath = null)
            vm.addCow(cow)
            finish()
        }
    }
}
