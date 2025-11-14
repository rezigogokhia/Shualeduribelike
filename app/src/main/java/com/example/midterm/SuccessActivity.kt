package com.example.midterm


import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SuccessActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_success)

        val total = intent.getIntExtra("total", 0)
        val tvSuccessMessage = findViewById<TextView>(R.id.tvSuccessMessage)
        val btnBackToStart = findViewById<Button>(R.id.btnBackToStart)

        tvSuccessMessage.text = "Order placed successfully!\nTotal: $${total}"

        btnBackToStart.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
            startActivity(intent)
            finish()
        }
    }
}