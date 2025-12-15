package com.fit2081.assignment3.ui.settings

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.core.content.edit
import com.fit2081.assignment3.ui.home.HomeActivity
import com.fit2081.assignment3.ui.insight.InsightActivity
import com.fit2081.assignment3.ui.login.LoginActivity
import com.fit2081.assignment3.ui.nutricoach.NutriCoachActivity
import com.fit2081.assignment3.ui.theme.Assignment3Theme

/**
 * Hosts the Settings UI and ties navigation callbacks to the Android activity lifecycle.
 *
 * - `onHome`: navigate back to Home.
 * - `onSeeAllScores`: show Insights screen.
 * - `onNutriCoach`: show NutriCoach screen.
 * - `onLogoutNav`: clear session and return to Login.
 */
class SettingsActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Assignment3Theme(darkTheme = false) {
                SettingsRoute(
                    onHome = {
                        startActivity(Intent(this, HomeActivity::class.java))
                    },
                    onSeeAllScores = {
                        startActivity(Intent(this, InsightActivity::class.java))
                    },
                    onNutriCoach = {
                        startActivity(Intent(this, NutriCoachActivity::class.java))
                    },
                    onLogoutNav = {
                        getSharedPreferences("UserPrefs", MODE_PRIVATE)
                            .edit { clear() }
                        startActivity(Intent(this, LoginActivity::class.java))
                        finish()
                    }
                )
            }
        }
    }
}