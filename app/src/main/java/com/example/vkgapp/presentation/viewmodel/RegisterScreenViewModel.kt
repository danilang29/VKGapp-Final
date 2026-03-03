package com.example.vkgapp.presentation.viewmodel

import android.util.Patterns
import androidx.compose.material3.SnackbarHostState
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.vkgapp.domain.model.User
import com.example.vkgapp.domain.usecase.CreateUserUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.mindrot.jbcrypt.BCrypt

class RegisterScreenViewModel(val createUserUseCase: CreateUserUseCase) : ViewModel() {

    private val _confirmPasswordError = MutableStateFlow<String?>(null)
    val confirmPasswordError: StateFlow<String?> = _confirmPasswordError

    private val _confirmPassword = MutableStateFlow("")
    val confirmPassword: StateFlow<String> = _confirmPassword
    private val _user =
        MutableStateFlow(User(id = "", name = "", username = "", email = "", password = ""))
    val user: StateFlow<User> = _user

    private val _nameError = MutableStateFlow<String?>(null)
    val nameError: StateFlow<String?> = _nameError

    private val _usernameError = MutableStateFlow<String?>(null)
    val usernameError: StateFlow<String?> = _usernameError

    private val _emailError = MutableStateFlow<String?>(null)
    val emailError: StateFlow<String?> = _emailError

    private val _passwordError = MutableStateFlow<String?>(null)
    val passwordError: StateFlow<String?> = _passwordError

    private val _passwordVisible = MutableStateFlow(false)
    val passwordVisible: StateFlow<Boolean> = _passwordVisible

    fun onConfirmPasswordChange(confirmPassword: String) {
        _confirmPassword.value = confirmPassword
        validateConfirmPassword(confirmPassword)
    }
    fun onNameChange(name: String) {
        if (name.length <= 64) {
            _user.value = _user.value.copy(name = name)
            validateName(name)
        }
    }

    fun onUserNameChange(username: String) {
        if (username.length <= 64) {
            _user.value = _user.value.copy(username = username)
            validateUserName(username)
        }
    }

    fun onEmailChange(email: String) {
        _user.value = _user.value.copy(email = email)
        validateEmail(email)
    }

    fun onPasswordChange(password: String) {
        _user.value = _user.value.copy(password = password)
        validatePassword(password)
        if (_confirmPassword.value.isNotEmpty()) {
            validateConfirmPassword(_confirmPassword.value)
        }
    }

    fun togglePasswordVisibility() {
        _passwordVisible.value = !_passwordVisible.value
    }

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private fun validateConfirmPassword(confirmPassword: String) {
        _confirmPasswordError.value = when {
            confirmPassword.isBlank() -> "La confirmación no puede estar vacía"
            confirmPassword != _user.value.password -> "Las contraseñas no coinciden"
            else -> null
        }
    }

    private fun validateName(name: String) {
        _nameError.value = if (name.isBlank()) "El nombre no puede estar vacío"
        else if (name.length < 3) "Mínimo 3 caracteres"
        else null
    }

    private fun validateUserName(username: String) {
        _usernameError.value = if (username.isBlank()) "El nombre de usuario no puede estar vacío"
        else if (username.length < 3) "Mínimo 3 caracteres"
        else null
    }

    private fun validateEmail(email: String) {
        _emailError.value = when {
            email.isBlank() -> "El correo es obligatorio"
            !Patterns.EMAIL_ADDRESS.matcher(email).matches() -> "Correo no válido"
            else -> null
        }
    }

    private fun validatePassword(password: String) {
        _passwordError.value = if (password.isBlank()) "La contraseña no puede estar vacía"
        else if (password.length < 8) "Mínimo 8 caracteres"
        else null
    }


    fun save(snackbarHostState: SnackbarHostState, onSuccessNavigate: () -> Unit) {
        viewModelScope.launch {
            _isLoading.value = true

            val clearPassword = user.value.password
            val hashedPassword = withContext(Dispatchers.IO) {
                BCrypt.hashpw(clearPassword, BCrypt.gensalt())
            }

            val userToSave = user.value.copy(
                email = user.value.email.lowercase().trim(),
                password = hashedPassword
            )

            val result = createUserUseCase(userToSave)

            result.onSuccess {
                _isLoading.value = false
                onSuccessNavigate()
            }.onFailure { error ->
                _isLoading.value = false
                val mensajeError = error.message ?: "Error al guardar el usuario"
                snackbarHostState.showSnackbar(mensajeError)
            }
        }
    }
}