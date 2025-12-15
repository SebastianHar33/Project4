package com.fit2081.assignment3.ui.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fit2081.assignment3.data.repositories.UserRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * Handles login logic and exposes UI state.
 *
 * @param repo UserRepository for fetching stored credentials.
 */
class LoginViewModel(
    private val repo: UserRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState: StateFlow<LoginUiState> = _uiState

    /**
     * Initialize the dropdown with available IDs.
     */
    fun setInitialIds(ids: List<String>) {
        _uiState.update {
            it.copy(
                ids = ids,
                selectedUserId = ids.firstOrNull().orEmpty()
            )
        }
    }

    /**
     * User picked a new ID.
     */
    fun onUserSelected(id: String) {
        _uiState.update { it.copy(selectedUserId = id, errorMessage = null) }
    }

    /**
     * Password text changed.
     */
    fun onPasswordChanged(pw: String) {
        _uiState.update { it.copy(password = pw, errorMessage = null) }
    }

    /**
     * Attempt login: calls onSuccess if credentials match, otherwise onError.
     */
    fun login(
        onSuccess: (String) -> Unit,
        onError:   (String) -> Unit
    ) {
        viewModelScope.launch {
            try {
                val stored = repo.getPasswordById(_uiState.value.selectedUserId)
                if (stored == _uiState.value.password && stored.isNotEmpty()) {
                    onSuccess(_uiState.value.selectedUserId)
                } else {
                    onError("Invalid ID or password")
                }
            } catch (e: Exception) {
                onError(e.message ?: "Login failed")
            }
        }
    }

    /**
     * Display an error message in the UI.
     */
    fun onError(message: String) {
        _uiState.update { it.copy(errorMessage = message) }
    }
}