package com.fit2081.assignment3.ui.settings

import com.fit2081.assignment3.data.entities.User

/**
 * Holds all UI state for the Settings screen, including:
 *  - loading flag and current User
 *  - clinician-login/dialog flags and errors
 *  - computed averages and AI-generated patterns
 */
data class SettingsUiState(
    val isLoading: Boolean = true,
    val user:       User?  = null,

    val showClinicianLogin: Boolean = false,
    val showClinicianDashboard: Boolean = false,
    val clinicianKey: String = "",
    val clinicianError: String? = null,
    val isAdmin: Boolean = false,

    val avgHeifaMale: Float? = null,
    val avgHeifaFemale: Float? = null,

    val patterns: List<String> = emptyList(),
    val isFindingPatterns: Boolean = false,
    val patternError: String? = null
    )