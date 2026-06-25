package com.example.medicapp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.viewpager2.widget.ViewPager2

class OnboardingActivity : AppCompatActivity() {

    private lateinit var viewPager: ViewPager2

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_onboarding)

        viewPager = findViewById(R.id.viewPager)

        val adapter = OnboardingAdapter(
            context = this,
            onSkipClick = {
                startActivity(Intent(this, LoginActivity::class.java))
                finish()
            },
            onFinishClick = {
                startActivity(Intent(this, LoginActivity::class.java))
                finish()
            }
        )
        viewPager.adapter = adapter
    }
}