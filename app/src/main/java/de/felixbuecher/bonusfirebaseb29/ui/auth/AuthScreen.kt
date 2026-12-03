package de.felixbuecher.bonusfirebaseb29.ui.auth

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Password
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import org.koin.androidx.compose.koinViewModel

@Composable
fun AuthScreen(
    authViewModel: AuthViewModel = koinViewModel()
) {
    val uiState by authViewModel.uiState.collectAsState()
    val isAuthButtonEnabled = uiState.email.trim().isNotEmpty()
            && uiState.password.trim().length >= 6
            && (uiState.username.length >= 3 || !uiState.showRegister)

    Column(
        Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedTextField(
                value = uiState.email,
                onValueChange = authViewModel::onEmailChange,
                label = {
                    Text("Email")
                },
                leadingIcon = {
                    Icon(
                        Icons.Default.Email,
                        "Email"
                    )
                }
            )
            OutlinedTextField(
                value = uiState.password,
                onValueChange = authViewModel::onPasswordChange,
                visualTransformation = PasswordVisualTransformation(),
                label = {
                    Text("Passsword")
                },
                leadingIcon = {
                    Icon(
                        Icons.Default.Password,
                        "Password"
                    )
                }
            )

            if (uiState.showRegister) {
                OutlinedTextField(
                    value = uiState.username,
                    onValueChange = authViewModel::onUsernameChange,
                    label = {
                        Text("Username")
                    },
                    leadingIcon = {
                        Icon(
                            Icons.Default.Person,
                            "Username"
                        )
                    }
                )
            }

            Button(
                onClick = authViewModel::authFunction,
                enabled = isAuthButtonEnabled
            ) { Text(uiState.buttonText) }

            TextButton(authViewModel::toggleRegister) { Text(uiState.switchButtonText) }
        }
    }
}

@Preview(showSystemUi = true)
@Composable
fun AuthScreenPreview() {
    AuthScreen()
}