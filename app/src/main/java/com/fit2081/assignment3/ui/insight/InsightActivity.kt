package com.fit2081.assignment3.ui.insight

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.fit2081.assignment3.ui.nutricoach.NutriCoachActivity
import com.fit2081.assignment3.ui.home.HomeActivity
import com.fit2081.assignment3.ui.settings.SettingsActivity
import com.fit2081.assignment3.ui.theme.Assignment3Theme

/**
 * Entry point for the Insights screen.
 *
 * Sets up edge-to-edge rendering and hosts the Compose InsightRoute.
 * Handles navigation from the insights view to NutriCoach, Settings, or Home.
 */
class InsightActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Assignment3Theme(darkTheme = false) {
                InsightRoute(
                    onImproveDiet = {
                        startActivity(Intent(this, NutriCoachActivity::class.java))
                    },
                    onSettings = {
                        startActivity(Intent(this, SettingsActivity::class.java))
                    },
                    onHome = {
                        startActivity(Intent(this, HomeActivity::class.java))
                    }
                )
            }
        }
    }
}