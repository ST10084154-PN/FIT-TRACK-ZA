package za.co.fittrack.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.commit
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import java.util.concurrent.TimeUnit

import com.google.android.material.bottomnavigation.BottomNavigationView
import za.co.fittrack.R

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val nav = findViewById<BottomNavigationView>(R.id.bottom_nav)
        // default fragment
        if (savedInstanceState == null) {
            supportFragmentManager.commit { replace(R.id.container, DashboardFragment()) }
        }

        nav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.menu_dashboard -> supportFragmentManager.commit { replace(R.id.container, DashboardFragment()) }
                R.id.menu_activity -> supportFragmentManager.commit { replace(R.id.container, ActivityLogFragment()) }
                R.id.menu_nutrition -> supportFragmentManager.commit { replace(R.id.container, NutritionFragment()) }
                R.id.menu_progress -> supportFragmentManager.commit { replace(R.id.container, ProgressFragment()) }
                R.id.menu_settings -> supportFragmentManager.commit { replace(R.id.container, SettingsFragment()) }
            }
            true
        }
    }
}
