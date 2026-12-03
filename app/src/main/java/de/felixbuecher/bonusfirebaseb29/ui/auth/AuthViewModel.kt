package de.felixbuecher.bonusfirebaseb29.ui.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import de.felixbuecher.bonusfirebaseb29.domain.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class AuthUIState(
    val email: String = "",
    val password: String = "",
    val username: String = "",
    val errorMessage: String = "",
    val showRegister: Boolean = true,
    val isLoading: Boolean = true
) {
    val buttonText = if (showRegister) "Registrieren" else "Login"
    val switchButtonText = if (showRegister) "Hier gehts zum Login" else "Hier registrieren!"
}

class AuthViewModel(
    private val authRepo: AuthRepository
): ViewModel() {
    private val _uiState = MutableStateFlow(AuthUIState())
    val uiState = _uiState.asStateFlow()

    val isLoggedIn = authRepo.authState
            .onEach {
                if(_uiState.value.isLoading) {
                    _uiState.update { it.copy(isLoading = false) }
                }
            }
            .stateIn(
                viewModelScope,
                SharingStarted.WhileSubscribed(),
                false
            )


    fun loginWithEmailPassword() {
        viewModelScope.launch {
            val email = _uiState.value.email
            val password = _uiState.value.password

            authRepo.loginWithEmailPassword(email, password)
                    .onFailure { _uiState.update { state -> state.copy(errorMessage = "Login fehlgeschlagen") }  }
        }
    }


    fun registerWithEmailPassword() {
        viewModelScope.launch {
            val email = _uiState.value.email
            val password = _uiState.value.password
            val username = _uiState.value.username

            authRepo.registerWithEmailPassword(email, password, username)
                    .onFailure { _uiState.update { state -> state.copy(errorMessage = "Registrieren fehlgeschlagen") }  }
        }
    }

    fun authFunction() {
        if(_uiState.value.showRegister) registerWithEmailPassword() else loginWithEmailPassword()
    }

    fun onEmailChange(newEmail: String) {
        _uiState.update { it.copy(email = newEmail) }
    }

    fun onPasswordChange(newPassword: String) {
        _uiState.update { it.copy(password = newPassword) }
    }

    fun onUsernameChange(newUsername: String) {
        _uiState.update { it.copy(username = newUsername) }
    }

    fun toggleRegister() {
        _uiState.update { it.copy(showRegister = !it.showRegister) }
    }
}