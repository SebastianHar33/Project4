package com.fit2081.assignment3.ui.login

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle

/**
 * The login form UI.
 *
 * Presents a dropdown of user IDs, a password field, and buttons to proceed or register.
 *
 * @param uiState        current state containing IDs, selectedUserId, password, error message
 * @param onUserSelect   invoked when the user picks a different ID
 * @param onPasswordChange invoked when the password text changes
 * @param onLogin        called when the “Continue” button is tapped
 * @param onRegister     called when the “Register” button is tapped
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginScreen(
    uiState:         LoginUiState,
    onUserSelect:    (String) -> Unit,
    onPasswordChange:(String) -> Unit,
    onLogin:         () -> Unit,
    onRegister:      () -> Unit
) {
    var dropdownExpanded by remember { mutableStateOf(false) }

    Column(
        modifier            = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Log in", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(16.dp))

        ExposedDropdownMenuBox(
            expanded        = dropdownExpanded,
            onExpandedChange= { dropdownExpanded = !dropdownExpanded }
        ) {
            OutlinedTextField(
                value        = uiState.selectedUserId,
                onValueChange= { /* readOnly */ },
                label        = { Text("My ID") },
                readOnly     = true,
                modifier     = Modifier
                    .fillMaxWidth()
                    .menuAnchor(),
                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(expanded = dropdownExpanded)
                },
                textStyle = TextStyle(color = Color.Black),
            )
            ExposedDropdownMenu(
                expanded         = dropdownExpanded,
                onDismissRequest = { dropdownExpanded = false }
            ) {
                uiState.ids.forEach { id ->
                    DropdownMenuItem(
                        text    = { Text(id) },
                        onClick = {
                            onUserSelect(id)
                            dropdownExpanded = false
                        }
                    )
                }
            }
        }

        Spacer(Modifier.height(8.dp))

        OutlinedTextField(
            value               = uiState.password,
            onValueChange       = onPasswordChange,
            label               = { Text("Password") },
            visualTransformation= PasswordVisualTransformation(),
            modifier            = Modifier.fillMaxWidth(),
            textStyle = TextStyle(color = Color.Black),
        )

        uiState.errorMessage?.let {
            Spacer(Modifier.height(8.dp))
            Text(it, color = MaterialTheme.colorScheme.error)
        }

        Spacer(Modifier.height(16.dp))

        Button(onClick = onLogin, modifier = Modifier.fillMaxWidth(0.8f)) {
            Text("Continue")
        }

        Spacer(Modifier.height(8.dp))

        OutlinedButton(onClick = onRegister, modifier = Modifier.fillMaxWidth(0.8f)) {
            Text("Register")
        }
    }
}