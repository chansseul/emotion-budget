package com.example.emotionbudget


import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class IntroActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_intro)

        val btn = findViewById<Button>(R.id.btnStart)

        btn.setOnClickListener {
            val i = Intent(this, DashboardActivity::class.java)
            startActivity(i)
        }
    }
}