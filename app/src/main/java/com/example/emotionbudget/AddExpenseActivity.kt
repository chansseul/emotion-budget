package com.example.emotionbudget

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class AddExpenseActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_expense)

        val save = findViewById<Button>(R.id.btnSave)

        save.setOnClickListener {
            Toast.makeText(this, "저장되었습니다", Toast.LENGTH_SHORT).show()
        }
    }
}