package com.fit2081.assignment3.ui.login

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import com.fit2081.assignment3.data.AppDatabase
import com.fit2081.assignment3.data.repositories.UserRepository
import com.fit2081.assignment3.util.loadUserCsv

/**
 * Hosts the Compose-based login screen logic:
 *
 * - Loads all valid IDs from the bundled CSV (via [loadUserCsv]).
 * - Instantiates [LoginViewModel] and feeds it the ID list.
 * - Renders [LoginScreen] centered on the screen.
 *
 * @param onLoginSuccess called with the chosen userId when credentials check out.
 * @param onRegister called when user taps “Register” (passes currently selected ID).
 */
@Composable
fun LoginRoute(
    onLoginSuccess: (String) -> Unit,
    onRegister:     (String) -> Unit
) {
    val ctx     = LocalContext.current
    val csvMap  = remember { loadUserCsv(ctx) }
    val allIds  = csvMap.keys.toList()

    // set up Room-backed repo + VM
    val dao     = AppDatabase.getInstance(ctx).userDao()
    val repo    = UserRepository(dao)
    val vm: LoginViewModel = viewModel(factory = LoginViewModelFactory(repo))

    // feed initial IDs into VM once
    LaunchedEffect(allIds) {
        vm.setInitialIds(allIds)
    }

    val uiState by vm.uiState.collectAsState()

    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        LoginScreen(
            uiState            = uiState,
            onUserSelect       = vm::onUserSelected,
            onPasswordChange   = vm::onPasswordChanged,
            onLogin            = { vm.login(onLoginSuccess, vm::onError) },
            onRegister         = { onRegister(uiState.selectedUserId) }
        )
    }
}
