package com.fit2081.assignment3.ui.insight

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import com.fit2081.assignment3.data.AppDatabase
import com.fit2081.assignment3.data.repositories.UserRepository

/**
 * Composable “route” that wires up data and VM for InsightScreen.
 *
 * - Grabs a UserRepository and ViewModel
 * - Collects UI state as a State<T>
 * - Passes event lambdas and state down to InsightScreen
 */
@Composable
fun InsightRoute(
    onImproveDiet: ()->Unit,
    onSettings:    ()->Unit,
    onHome:        ()->Unit
) {
    val ctx = LocalContext.current
    val dao  = AppDatabase.getInstance(ctx).userDao()
    val repo = UserRepository(dao)
    val vm: InsightViewModel = viewModel(
        factory = InsightViewModel.Factory(repo, ctx)
    )
    val state = vm.uiState.collectAsState().value

    InsightScreen(
        state      = state,
        onImprove  = onImproveDiet,
        onSettings = onSettings,
        onHome     = onHome
    )
}