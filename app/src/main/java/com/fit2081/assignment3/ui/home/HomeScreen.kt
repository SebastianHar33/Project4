package com.fit2081.assignment3.ui.home

import androidx.compose.foundation.Image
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fit2081.assignment3.R

/**
 * The Home screen UI.
 *
 * Shows a greeting, user's total food quality score, and bottom navigation
 * for Insights, NutriCoach, and Settings.
 *
 * @param uiState current state from [HomeViewModel]
 * @param onEdit callback to re-open the questionnaire in edit mode
 * @param onSeeAllScores callback to view the full breakdown
 * @param onNutriCoach callback to launch NutriCoach
 * @param onSettings callback to open Settings
 */
@Composable
fun HomeScreen(
    uiState:        HomeUiState,
    onEdit:         () -> Unit,
    onSeeAllScores: () -> Unit,
    onNutriCoach:   () -> Unit,
    onSettings:     () -> Unit
) {
    Scaffold(
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    icon      = { Icon(Icons.Filled.Home, contentDescription="Home") },
                    label     = { Text("Home") },
                    selected  = true,
                    onClick   = {}
                )
                NavigationBarItem(
                    icon      = { Icon(Icons.Outlined.BarChart, contentDescription="Insights") },
                    label     = { Text("Insights") },
                    selected  = false,
                    onClick   = onSeeAllScores
                )
                NavigationBarItem(
                    icon      = { Icon(Icons.Outlined.School, contentDescription="NutriCoach") },
                    label     = { Text("NutriCoach") },
                    selected  = false,
                    onClick   = onNutriCoach
                )
                NavigationBarItem(
                    icon      = { Icon(Icons.Filled.Settings, contentDescription="Settings") },
                    label     = { Text("Settings") },
                    selected  = false,
                    onClick   = onSettings
                )
            }
        }
    ) { inner ->
        Column(
            modifier            = Modifier
                .fillMaxSize()
                .padding(inner)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = "Hello, ${uiState.name}", fontSize = 24.sp)
            Spacer(Modifier.height(8.dp))

            Text(
                text     = "You’ve filled in your Food Intake Questionnaire. Here’s your Food Quality Score.",
                fontSize = 14.sp
            )
            Spacer(Modifier.height(8.dp))

            Button(onClick = onEdit) {
                Text("Edit")
            }
            Spacer(Modifier.height(16.dp))

            Image(
                painter           = painterResource(id = R.drawable.food_plate_example),
                contentDescription= null,
                modifier          = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
            )
            Spacer(Modifier.height(16.dp))

            Row(
                modifier            = Modifier.fillMaxWidth(),
                horizontalArrangement= Arrangement.SpaceBetween
            ) {
                Text("My Score", fontSize = 16.sp)
                TextButton(onClick = onSeeAllScores) {
                    Text("See all scores")
                }
            }
            Text(
                "Your Food Quality Score\n${uiState.totalScore}/${uiState.maxScore}",
                fontSize = 24.sp
            )
            Spacer(Modifier.height(16.dp))

            Text("What is the Food Quality Score?", fontSize = 16.sp)
            Spacer(Modifier.height(8.dp))
            Text(
                text     = """
          Your Food Quality Score provides a snapshot of how well your eating patterns align 
          with established food guidelines, helping you identify both strengths and opportunities 
          for improvement in your diet.

          This personalised measurement considers various food groups including vegetables, fruits, 
          whole grains, and proteins to give you practical insights for making healthier food choices.
        """.trimIndent(),
                fontSize = 14.sp
            )
        }
    }
}