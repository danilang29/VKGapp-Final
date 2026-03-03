package com.example.vkgapp.presentation.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.navigation.NavController
import com.example.vkgapp.R
import com.example.vkgapp.presentation.navigation.Screen
import com.example.vkgapp.presentation.viewmodel.RegisterScreenViewModel
import org.koin.androidx.compose.koinViewModel


@Composable
fun RegisterScreen(
    navController: NavController,
    registerScreenViewModel: RegisterScreenViewModel = koinViewModel()
) {
    val confirmPassword by registerScreenViewModel.confirmPassword.collectAsState()
    val confirmPasswordError by registerScreenViewModel.confirmPasswordError.collectAsState()
    val passwordError by registerScreenViewModel.passwordError.collectAsState()
    val emailError by registerScreenViewModel.emailError.collectAsState()
    val nameError by registerScreenViewModel.nameError.collectAsState()
    val usernameError by registerScreenViewModel.usernameError.collectAsState()
    val passwordVisible by registerScreenViewModel.passwordVisible.collectAsState()
    var confirmPasswordVisible by remember { mutableStateOf(false) }
    val snackbarHostState = remember { SnackbarHostState() }
    val user by registerScreenViewModel.user.collectAsState()
    val isLoading by registerScreenViewModel.isLoading.collectAsState()
    val isFormValid by remember {
        derivedStateOf {
            user.email.isNotBlank() && emailError == null &&
                    user.name.isNotBlank() && usernameError == null &&
                    user.password.isNotBlank() && passwordError == null &&
                    confirmPassword.isNotBlank() && confirmPasswordError == null
        }
    }
    Scaffold(snackbarHost = { SnackbarHost(hostState = snackbarHostState) }) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(id = R.drawable.logovkg),
                contentDescription = "Logo de VKG",
                modifier = Modifier.size(180.dp)
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text(text = "Crear Cuenta", style = MaterialTheme.typography.headlineMedium)

            Spacer(modifier = Modifier.height(20.dp))
            Column {
                TextField(
                    value = user.name,
                    onValueChange = { registerScreenViewModel.onNameChange(it) },
                    label = { Text("Nombre y apellidos") },
                    modifier = Modifier.fillMaxWidth()
                )
                nameError?.let { error ->
                    Text(
                        text = error,
                        color = Color.Red,
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(start = 16.dp, top = 4.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))
            Column {
                TextField(
                    value = user.username,
                    onValueChange = { registerScreenViewModel.onUserNameChange(it) },
                    label = { Text("Nombre Usuario") },
                    modifier = Modifier.fillMaxWidth()
                )
                usernameError?.let { error ->
                    Text(
                        text = error,
                        color = Color.Red,
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(start = 16.dp, top = 4.dp)
                    )
                }
            }


            Spacer(modifier = Modifier.height(10.dp))
            Column {
                TextField(
                    value = user.email,
                    onValueChange = { registerScreenViewModel.onEmailChange(it) },
                    label = { Text("Email") },
                    modifier = Modifier.fillMaxWidth()
                )
                emailError?.let { error ->
                    Text(
                        text = error,
                        color = Color.Red,
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(start = 16.dp, top = 4.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))
            Column {
                TextField(
                    value = user.password,
                    onValueChange = { registerScreenViewModel.onPasswordChange(it) },
                    label = { Text("Contraseña") },
                    modifier = Modifier.fillMaxWidth(),
                    visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                    trailingIcon = {
                        val image =
                            if (passwordVisible) Icons.Filled.Visibility else Icons.Filled.VisibilityOff
                        IconButton(onClick = { registerScreenViewModel.togglePasswordVisibility() }) {
                            Icon(imageVector = image, contentDescription = "Toggle Password")
                        }
                    }
                )
                passwordError?.let { error ->
                    Text(
                        text = error,
                        color = Color.Red,
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(start = 16.dp, top = 4.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Column {
                TextField(
                    value = confirmPassword,
                    onValueChange = { registerScreenViewModel.onConfirmPasswordChange(it) },
                    label = { Text("Confirmar Contraseña") },
                    modifier = Modifier.fillMaxWidth(),
                    visualTransformation = if (confirmPasswordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                    trailingIcon = {
                        val image =
                            if (confirmPasswordVisible) Icons.Filled.Visibility else Icons.Filled.VisibilityOff
                        IconButton(onClick = { confirmPasswordVisible = !confirmPasswordVisible }) {
                            Icon(imageVector = image, contentDescription = "Observar contraseña")
                        }
                    }
                )
                confirmPasswordError?.let { error ->
                    Text(
                        text = error,
                        color = Color.Red,
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(start = 16.dp, top = 4.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                enabled = !isLoading && isFormValid,
                onClick = {
                    registerScreenViewModel.save(snackbarHostState) {
                        navController.navigate(Screen.Items.route)
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.DarkGray
                )
            ) {
                if (isLoading) CircularProgressIndicator(color = Color.White)
                else Text("Registrarse")
            }

            TextButton(
                onClick = { navController.navigate(Screen.Login.route) },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Black
                )
            ) {
                Text("¿Ya tienes cuenta? Inicia sesión")
            }
        }
    }
}