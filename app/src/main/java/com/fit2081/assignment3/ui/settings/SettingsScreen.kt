package com.fit2081.assignment3.ui.settings

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.Badge
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.outlined.BarChart
import androidx.compose.material.icons.outlined.School
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text

/**
 * Renders the Settings screen, switching between:
 *  - normal account info + logout
 *  - clinician login dialog
 *  - clinician dashboard with statistics & AI-powered insights
 *
 * @param uiState             current screen state
 * @param onHome              navigate back to Home
 * @param onSeeAllScores      navigate to Insights
 * @param onNutriCoach        navigate to NutriCoach
 * @param onLogoutNav         perform logout
 * @param onClinicianLogin    open clinician-key dialog
 * @param onClinicianKeyChange track clinician-key input
 * @param onClinicianSubmit   verify key & show dashboard
 * @param onFindDataPatterns  generate AI-driven patterns
 * @param onClinicianCancel   close clinician login dialog
 * @param onClinicianDone     exit clinician dashboard
 */
@Composable
fun SettingsScreen(
    uiState: SettingsUiState,
    onHome:           ()->Unit,
    onSeeAllScores:   ()->Unit,
    onNutriCoach:     ()->Unit,
    onLogoutNav:      ()->Unit,
    onClinicianLogin: ()->Unit,
    onClinicianKeyChange:(String)->Unit,
    onClinicianSubmit:()->Unit,
    onFindDataPatterns:()->Unit,
    onClinicianCancel: () -> Unit,
    onClinicianDone: () -> Unit
) {
    val scroll = rememberScrollState()

    Scaffold(
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    icon      = { Icon(Icons.Filled.Home, contentDescription="Home") },
                    label     = { Text("Home") },
                    selected  = false,
                    onClick   = onHome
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
                    selected  = true,
                    onClick   = { }
                )
            }
        }
    ) { padding ->
        Column(Modifier.verticalScroll(scroll).padding(padding).padding(16.dp)) {
            if (uiState.isAdmin) {
                // — Clinician Dashboard —
                Text("Clinician Dashboard", style = MaterialTheme.typography.headlineMedium)
                Spacer(Modifier.height(16.dp))
                Text("Average HEIFA (Male): ${"%.1f".format(uiState.avgHeifaMale)}")
                Spacer(Modifier.height(8.dp))
                Text("Average HEIFA (Female): ${"%.1f".format(uiState.avgHeifaFemale)}")
                Spacer(Modifier.height(24.dp))

                Button(
                    onClick = onFindDataPatterns,
                    enabled = !uiState.isFindingPatterns,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    if (uiState.isFindingPatterns) CircularProgressIndicator(Modifier.size(24.dp))
                    else Text("Find Data Patterns")
                }

                uiState.patternError?.let { Text("Error: $it", color = MaterialTheme.colorScheme.error) }
                uiState.patterns.forEach { insight ->
                    Card(Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                        Text(insight, Modifier.padding(16.dp))
                    }
                }

                Spacer(Modifier.height(24.dp))

                Button(
                    onClick = onClinicianDone,
                    modifier = Modifier.fillMaxWidth(),
                    shape    = RoundedCornerShape(50),
                    colors   = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
                ) {
                    Text("Done", color = MaterialTheme.colorScheme.onPrimary)
                }

            } else {
                // — Normal Settings —
                Text("Settings", style=MaterialTheme.typography.headlineLarge)
                Spacer(Modifier.height(24.dp))

                Text("ACCOUNT", style = MaterialTheme.typography.labelMedium)
                Spacer(Modifier.height(8.dp))

                if (uiState.isLoading) {
                    CircularProgressIndicator()
                } else {
                    uiState.user?.let { u ->
                        ListItem(
                            leadingContent  = { Icon(Icons.Filled.Person, contentDescription = null) },
                            headlineContent = { Text(u.name) }
                        )
                        HorizontalDivider()
                        ListItem(
                            leadingContent  = { Icon(Icons.Filled.Call, contentDescription = null) },
                            headlineContent = { Text(u.phoneNumber) }
                        )
                        HorizontalDivider()
                        ListItem(
                            leadingContent  = { Icon(Icons.Filled.Badge, contentDescription = null) },
                            headlineContent = { Text(u.userId) }
                        )
                    }
                }

                Spacer(Modifier.height(32.dp))
                Text("OTHER SETTINGS", style = MaterialTheme.typography.labelMedium)
                Spacer(Modifier.height(8.dp))

                // Logout
                ListItem(
                    modifier         = Modifier.clickable(onClick = onLogoutNav),
                    leadingContent   = { Icon(Icons.AutoMirrored.Filled.ExitToApp, contentDescription = null) },
                    headlineContent  = { Text("Logout") },
                    trailingContent  = { Icon(Icons.Filled.ChevronRight, contentDescription = null) }
                )
                HorizontalDivider()

                ListItem(
                    modifier = Modifier.clickable(onClick=onClinicianLogin),
                    leadingContent  = { Icon(Icons.Filled.Person, null) },
                    headlineContent = { Text("Clinician Login") },
                    trailingContent = { Icon(Icons.Filled.ChevronRight, null) }
                )
            }
        }
    }

    // — Clinician login dialog —
    if (uiState.showClinicianLogin) {
        AlertDialog(
            onDismissRequest={},
            title={ Text("Clinician Key") },
            text={
                Column {
                    OutlinedTextField(
                        value=uiState.clinicianKey,
                        onValueChange=onClinicianKeyChange,
                        label={ Text("Enter your clinician key") },
                        singleLine=true,
                        modifier=Modifier.fillMaxWidth()
                    )
                    uiState.clinicianError?.let {
                        Text(it, color=MaterialTheme.colorScheme.error)
                    }
                }
            },
            confirmButton={
                TextButton(onClick=onClinicianSubmit) { Text("Login") }
            },
            dismissButton = {
                TextButton(onClick = onClinicianCancel) { Text("Back") }
            }
        )
    }
}