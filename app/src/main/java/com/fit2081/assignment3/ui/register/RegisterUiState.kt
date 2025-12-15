package com.fit2081.assignment3.ui.register

/**
 * Holds the state for the registration form, including:
 * - Available user IDs to pick
 * - Currently selected values for each field
 * - Any validation error message
 * - Submission in‐progress flag
 */
data class RegisterUiState(
    val allIds: List<String>         = emptyList(),
    val selectedUserId: String       = "",
    val name: String                 = "",
    val phone: String                = "",
    val password: String             = "",
    val confirm: String              = "",
    val error: String?               = null,
    val isSubmitting: Boolean        = false
)