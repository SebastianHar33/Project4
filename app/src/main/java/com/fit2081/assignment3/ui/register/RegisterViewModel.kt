package com.fit2081.assignment3.ui.register

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.fit2081.assignment3.data.repositories.UserRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * ViewModel for the registration screen.
 *
 * - Loads all user IDs on init.
 * - Exposes [uiState] to drive the form.
 * - Handles field updates and front‐end validation.
 * - Calls [UserRepository.updateNameAndPassword] on successful register.
 */
class RegisterViewModel(
    private val repo: UserRepository,
    initialUserId: String
) : ViewModel() {

    private val _uiState = MutableStateFlow(
        RegisterUiState(
            allIds          = emptyList(),
            selectedUserId = initialUserId
        )
    )
    val uiState: StateFlow<RegisterUiState> = _uiState

    init {
        viewModelScope.launch {
            val ids = repo.getAllUserIds()
            _uiState.update { it.copy(allIds = ids) }
        }
    }

    fun onUserSelected(id: String) {
        _uiState.update { it.copy(selectedUserId = id, error = null) }
    }
    fun onNameChanged(n: String) {
        _uiState.update { it.copy(name = n, error = null) }
    }
    fun onPhoneChanged(p: String) {
        _uiState.update { it.copy(phone = p, error = null) }
    }
    fun onPasswordChanged(p: String) {
        _uiState.update { it.copy(password = p, error = null) }
    }
    fun onConfirmChanged(c: String) {
        _uiState.update { it.copy(confirm = c, error = null) }
    }

    /**
     * Attempts to register:
     * 1. Validates inputs locally.
     * 2. If valid, updates name & password in the DB.
     * 3. Calls [onDone] to signal completion.
     */
    fun register(onDone: () -> Unit) {
        viewModelScope.launch {
            val s = _uiState.value
            val err = when {
                s.selectedUserId.isBlank()            -> "Please select your ID"
                s.name.isBlank()                      -> "Please enter your name"
                s.phone.isBlank()                     -> "Please enter your phone"
                s.password.length < 4                 -> "Password must be at least 4 characters"
                s.password != s.confirm               -> "Passwords do not match"
                repo.getPhoneById(s.selectedUserId) != s.phone -> "Phone does not match"
                else                                  -> null
            }
            if (err != null) {
                _uiState.update { it.copy(error = err) }
                return@launch
            }
            repo.updateNameAndPassword(
                s.selectedUserId,
                name = s.name,
                s.password
            )
            onDone()
        }
    }

    /** Factory for creating this ViewModel with constructor parameters. */
    class Factory(
        private val repo: UserRepository,
        private val initialId: String
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return RegisterViewModel(repo, initialId) as T
        }
    }
}