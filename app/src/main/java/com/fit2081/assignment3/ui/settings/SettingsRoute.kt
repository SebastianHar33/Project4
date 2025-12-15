package com.fit2081.assignment3.ui.settings

import android.annotation.SuppressLint
import android.content.Context.MODE_PRIVATE
import android.content.Intent
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.edit
import com.fit2081.assignment3.data.AppDatabase
import com.fit2081.assignment3.data.repositories.UserRepository
import com.fit2081.assignment3.ui.login.LoginActivity

/**
 * Builds up the SettingsViewModel and wires its state into SettingsScreen.
 *
 * @param onHome         callback to go to Home.
 * @param onSeeAllScores callback to go to Insights.
 * @param onNutriCoach   callback to go to NutriCoach.
 * @param onLogoutNav    callback after logout action.
 */
@SuppressLint("ViewModelConstructorInComposable")
@Composable
fun SettingsRoute(
    onHome:        () -> Unit,
    onSeeAllScores:() -> Unit,
    onNutriCoach:  () -> Unit,
    onLogoutNav:   () -> Unit,
) {
    val ctx   = LocalContext.current
    val prefs = ctx.getSharedPreferences("UserPrefs", MODE_PRIVATE)

    val dao  = AppDatabase.getInstance(ctx).userDao()
    val repo = UserRepository(dao)
    val vm   = remember { SettingsViewModel(repo, prefs) }
    val ui by vm.uiState.collectAsState()

    SettingsScreen(
        uiState             = ui,
        onHome              = onHome,
        onSeeAllScores      = onSeeAllScores,
        onNutriCoach        = onNutriCoach,

        onLogoutNav            = {
            prefs.edit { clear() }
            ctx.startActivity(Intent(ctx, LoginActivity::class.java))
            onLogoutNav()
        },

        // —— clinician / admin callbacks ——
        onClinicianLogin    = vm::onClinicianLoginClick,
        onClinicianKeyChange= vm::onClinicianKeyChange,
        onClinicianSubmit   = vm::onClinicianSubmit,
        onFindDataPatterns  = vm::onFindDataPatterns,
        onClinicianCancel    = vm::onClinicianCancel,
        onClinicianDone      = vm::onClinicianDone
    )
}