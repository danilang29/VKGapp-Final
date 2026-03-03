package com.example.vkgapp.presentation.viewmodel

import android.util.Patterns
import androidx.compose.material3.SnackbarHostState
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.vkgapp.domain.usecase.LoginUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class LoginScreenViewModel(private val loginUseCase: LoginUseCase) : ViewModel() {
    private val _passwordError = MutableStateFlow<String?>(null)
    val passwordError: StateFlow<String?> = _passwordError
    private val _emailError = MutableStateFlow<String?>(null)
    val emailError: StateFlow<String?> = _emailError
    private val _email = MutableStateFlow("")
    val email: StateFlow<String> = _email

    private val _password = MutableStateFlow("")
    val password: StateFlow<String> = _password

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading


    fun setEmail(email: String) {
        _email.value = email
        validateEmail(email)
    }
    private fun validateEmail(email: String) {
        _emailError.value = when {
            email.isBlank() -> "El correo es obligatorio"
            !Patterns.EMAIL_ADDRESS.matcher(email).matches() -> "Correo no válido"
            else -> null
        }
    }
    private fun validatePassword(password: String) {
        _passwordError.value = when {
            password.isBlank() -> "La contraseña no puede estar vacía"
            password.length < 8 -> "Mínimo 8 caracteres"
            else -> null
        }
    }

    fun setPassword(password: String) {
        _password.value = password
        validatePassword(password)
    }

    fun login(snackbarHostState: SnackbarHostState, onSuccessNavigate: () -> Unit) {
        viewModelScope.launch {
            _isLoading.value = true

            val cleanEmail = email.value.lowercase().trim()
            val cleanPassword = password.value

            val success = loginUseCase(cleanEmail, cleanPassword)

            _isLoading.value = false

            if (success) {
                onSuccessNavigate()
            } else {
                snackbarHostState.showSnackbar("Correo o contraseña incorrectos")
            }
        }
    }
}