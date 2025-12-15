package com.fit2081.assignment3.ui.nutricoach

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Scaffold
import androidx.compose.ui.platform.LocalContext
import com.fit2081.assignment3.ui.theme.Assignment3Theme
import android.content.Intent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.outlined.BarChart
import androidx.compose.material.icons.outlined.School
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.fit2081.assignment3.ui.home.HomeActivity
import com.fit2081.assignment3.ui.insight.InsightActivity
import com.fit2081.assignment3.ui.settings.SettingsActivity

/**
 * Entry point for the NutriCoach feature.
 *
 * Hosts the Composable UI inside a MaterialTheme scaffold and
 * provides bottom-nav for switching between Home, Insights, NutriCoach and Settings.
 */
class NutriCoachActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Assignment3Theme(darkTheme = false) {
                Scaffold(bottomBar = { BottomNavigationBarNutriCoach() }) { padding ->
                    Box(Modifier.padding(padding)) {
                        NutriCoachRoute()
                    }
                }
            }
        }
    }
}


@Composable
fun BottomNavigationBarNutriCoach() {
    val ctx = LocalContext.current
    NavigationBar {
        NavigationBarItem(
            icon = { Icon(Icons.Filled.Home, contentDescription = "Home") },
            label = { Text("Home") },
            selected = false,
            onClick = {
                ctx.startActivity(Intent(ctx, HomeActivity::class.java))
            }
        )
        NavigationBarItem(
            icon = { Icon(Icons.Outlined.BarChart, contentDescription = "Insights") },
            label = { Text("Insights") },
            selected = false,
            onClick = {
                ctx.startActivity(Intent(ctx, InsightActivity::class.java))
            }
        )
        NavigationBarItem(
            icon = { Icon(Icons.Outlined.School, contentDescription = "NutriCoach") },
            label = { Text("NutriCoach") },
            selected = true,
            onClick = {}
        )
        NavigationBarItem(
            icon = { Icon(Icons.Filled.Settings, contentDescription = "Settings") },
            label = { Text("Settings") },
            selected = false,
            onClick = {
                ctx.startActivity(Intent(ctx, SettingsActivity::class.java))
            }
        )
    }
}