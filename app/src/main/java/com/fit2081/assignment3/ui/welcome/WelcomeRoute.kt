package com.fit2081.assignment3.ui.welcome

import androidx.compose.runtime.Composable

/**
 * Entry point for the welcome feature.
 *
 * Simply forwards to [WelcomeScreen], wiring up the
 * `onContinue` callback that triggers navigation when
 * the user is ready to move on.
 *
 * @param onContinue Called when the user taps the
 *        “Get Started” button.
 */
@Composable
fun WelcomeRoute(
    onContinue: () -> Unit
) {
    WelcomeScreen(onContinue)
}