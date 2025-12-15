package com.fit2081.assignment3.ui.insight

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.outlined.BarChart
import androidx.compose.material.icons.outlined.School
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.roundToInt
import android.content.Intent
import androidx.compose.ui.platform.LocalContext
import androidx.compose.material.icons.filled.Share

/**
 * Displays the detailed food score breakdown and total.
 *
 * - Shows a loading spinner while data is fetched
 * - Renders each category with a progress bar
 * - Offers share and “Improve my diet” actions
 * - Includes bottom navigation (Home, Insights, NutriCoach, Settings)
 */
@Composable
fun InsightScreen(
    state: InsightUiState,
    onImprove: ()->Unit,
    onSettings: ()->Unit,
    onHome: ()->Unit
) {
    if (state.isLoading) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
        return
    }

    Scaffold(
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    icon      = { Icon(Icons.Default.Home, contentDescription = "Home") },
                    label     = { Text("Home") },
                    selected  = false,
                    onClick   = onHome
                )
                NavigationBarItem(
                    icon      = { Icon(Icons.Outlined.BarChart, contentDescription="Insights") },
                    label     = { Text("Insights") },
                    selected  = true,
                    onClick   = {}
                )
                NavigationBarItem(
                    icon      = { Icon(Icons.Outlined.School, contentDescription = "NutriCoach") },
                    label     = { Text("NutriCoach") },
                    selected  = false,
                    onClick   = onImprove
                )
                NavigationBarItem(
                    icon      = { Icon(Icons.Filled.Settings, contentDescription = "Settings") },
                    label     = { Text("Settings") },
                    selected  = false,
                    onClick   = onSettings
                )
            }
        }
    ) { inner ->
        Column(Modifier
            .fillMaxSize()
            .padding(inner)
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Detailed Breakdown", fontSize = 20.sp)
            Spacer(Modifier.height(16.dp))

            state.breakdown.forEach { cat ->
                CategoryRow(
                    categoryName = cat.name,
                    score        = cat.score.toFloat(),
                    maxScore     = cat.max.toFloat()
                )
                Spacer(Modifier.height(12.dp))
            }

            Spacer(Modifier.height(16.dp))
            HorizontalDivider()
            Spacer(Modifier.height(16.dp))

            Text("Total Food Quality Score", fontSize = 18.sp)
            Spacer(Modifier.height(8.dp))
            LinearProgressIndicator(
                progress = {
                    state.totalScore / 100f
                },
                modifier = Modifier.fillMaxWidth(),
            )
            Spacer(Modifier.height(8.dp))
            Text("${state.totalScore}/100", fontSize = 20.sp)

            Spacer(Modifier.height(16.dp))

            val context = LocalContext.current
            val breakdownText = buildString {
                state.breakdown.forEach { cat ->
                    append("${cat.name}: ${cat.score}/${cat.max}\n")
                }
                append("Total Score: ${state.totalScore}/100")
            }
            Button(
                onClick = {
                    val shareIntent = Intent(Intent.ACTION_SEND).apply {
                        type = "text/plain"
                        putExtra(Intent.EXTRA_TEXT, breakdownText)
                    }
                    context.startActivity(
                        Intent.createChooser(shareIntent, "Share your food score breakdown via")
                    )
                          },
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(Icons.Filled.Share, contentDescription = "Share")
                Spacer(Modifier.width(4.dp))
                Text("Share My Breakdown")
            }

            Spacer(Modifier.height(16.dp))
            Button(onClick = onImprove, modifier = Modifier.fillMaxWidth()) {
                Text("Improve my diet")
            }
        }
    }
}

@Composable
fun CategoryRow(categoryName: String, score: Float, maxScore: Float) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(categoryName, fontSize = 16.sp)
        Spacer(modifier = Modifier.height(4.dp))
        val fraction = (score / maxScore).coerceIn(0f, 1f)
        LinearProgressIndicator(
            progress = { fraction },
            modifier = Modifier.fillMaxWidth(),
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text("${score.roundToInt()}/${maxScore.toInt()}", fontSize = 14.sp)
    }
}