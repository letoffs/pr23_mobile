package com.example.medicapp

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        findViewById<android.widget.Button>(R.id.btnLogin).setOnClickListener {
            Toast.makeText(this, "Вход выполнен", Toast.LENGTH_SHORT).show()
        }
    }
}