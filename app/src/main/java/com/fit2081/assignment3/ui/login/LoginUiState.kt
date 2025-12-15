package com.fit2081.assignment3.ui.login

/**
 * State holder for the login screen.
 *
 * @property ids            list of available User IDs to choose from
 * @property selectedUserId currently selected ID
 * @property password      current password entry
 * @property errorMessage  optional error text to display
 * @property isLoading     true if a login request is in progress
 */
data class LoginUiState(
    val ids: List<String>            = emptyList(),
    val selectedUserId: String       = "",
    val password: String             = "",
    val errorMessage: String?        = null,
    val isLoading: Boolean           = false
)