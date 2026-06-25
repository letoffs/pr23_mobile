package com.example.medicapp

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity

class SplashActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Сразу переходим к Onboarding
        startActivity(Intent(this, OnboardingActivity::class.java))
        finish()
    }
}