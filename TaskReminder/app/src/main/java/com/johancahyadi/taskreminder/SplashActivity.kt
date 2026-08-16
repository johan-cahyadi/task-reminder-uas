package com.johancahyadi.taskreminder

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity
import com.johancahyadi.taskreminder.databinding.ActivitySplashBinding
import com.johancahyadi.taskreminder.util.NotificationHelper

class SplashActivity : AppCompatActivity() {

    private val DURASI_SPLASH: Long = 3000 // ±3 detik sesuai ketentuan soal

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding = ActivitySplashBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Siapkan notification channel sejak awal aplikasi dibuka
        NotificationHelper.createNotificationChannel(this)

        Handler(Looper.getMainLooper()).postDelayed({
            startActivity(Intent(this, DashboardActivity::class.java))
            finish()
        }, DURASI_SPLASH)
    }
}
