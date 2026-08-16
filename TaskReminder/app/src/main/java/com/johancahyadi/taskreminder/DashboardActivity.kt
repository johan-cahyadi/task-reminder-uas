package com.johancahyadi.taskreminder

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.johancahyadi.taskreminder.databinding.ActivityDashboardBinding
import com.johancahyadi.taskreminder.ui.aktivitas.DataAktivitasFragment
import com.johancahyadi.taskreminder.ui.pengaturan.PengaturanFragment
import com.johancahyadi.taskreminder.ui.tentang.TentangFragment

/**
 * Dashboard: berisi Bottom Navigation dengan 3 menu utama sesuai soal:
 * Data Aktivitas, Pengaturan, Tentang.
 */
class DashboardActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDashboardBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDashboardBinding.inflate(layoutInflater)
        setContentView(binding.root)

        if (savedInstanceState == null) {
            gantiFragment(DataAktivitasFragment())
        }

        binding.bottomNavigation.setOnItemSelectedListener { item ->
            val fragment: Fragment = when (item.itemId) {
                R.id.menu_aktivitas -> DataAktivitasFragment()
                R.id.menu_pengaturan -> PengaturanFragment()
                R.id.menu_tentang -> TentangFragment()
                else -> DataAktivitasFragment()
            }
            gantiFragment(fragment)
            true
        }
    }

    private fun gantiFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()
    }
}
