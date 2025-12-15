package com.fit2081.assignment3.ui.register

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import com.fit2081.assignment3.data.AppDatabase
import com.fit2081.assignment3.data.repositories.UserRepository

/**
 * Composable "route" that wires up the registration ViewModel and
 * passes its UI‐state and event handlers down to [RegisterScreen].
 *
 * @param initialUserId If provided, pre‐selects this ID in the dropdown.
 * @param onFinished    Callback invoked when the registration sequence completes.
 */
@Composable
fun RegisterRoute(initialUserId: String, onFinished: () -> Unit) {
    val ctx = LocalContext.current
    val dao = AppDatabase.getInstance(ctx).userDao()
    val repo = UserRepository(dao)

    val vm: RegisterViewModel = viewModel(
        factory = RegisterViewModel.Factory(repo, initialUserId)
    )

    val uiState = vm.uiState.collectAsState().value

    RegisterScreen(
        uiState           = uiState,
        onUserSelect      = vm::onUserSelected,
        onNameChange      = vm::onNameChanged,
        onPhoneChange     = vm::onPhoneChanged,
        onPasswordChange  = vm::onPasswordChanged,
        onConfirmChange   = vm::onConfirmChanged,
        onRegister        = { vm.register(onDone = onFinished) },
        onBack            = { onFinished() }
    )
}