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
import com.example.vkgapp.presentation.viewmodel.LoginScreenViewModel
import org.koin.compose.viewmodel.koinViewModel


@Composable
fun LoginScreen(
    navController: NavController,
    loginScreenViewModel: LoginScreenViewModel = koinViewModel()
) {
    val passwordError by loginScreenViewModel.passwordError.collectAsState()
    val emailError by loginScreenViewModel.emailError.collectAsState()
    val email by loginScreenViewModel.email.collectAsState()
    val password by loginScreenViewModel.password.collectAsState()
    val buttonEnabled by remember {
        derivedStateOf {
            emailError == null && passwordError == null &&
                    email.isNotBlank() && password.isNotBlank()
        }
    }
    var passwordVisible by remember { mutableStateOf(false) }
    val isLoading by loginScreenViewModel.isLoading.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }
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

            Spacer(modifier = Modifier.height(16.dp))

            Text(text = "Iniciar Sesión", style = MaterialTheme.typography.headlineMedium)

            Spacer(modifier = Modifier.height(16.dp))
            Column {
                TextField(
                    value = email,
                    onValueChange = { loginScreenViewModel.setEmail(it) },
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

            Spacer(modifier = Modifier.height(16.dp))
            Column {
                TextField(
                    value = password,
                    onValueChange = { loginScreenViewModel.setPassword(it) },
                    label = { Text("Contraseña") },
                    modifier = Modifier.fillMaxWidth(),
                    visualTransformation = if (passwordVisible) VisualTransformation.None
                    else PasswordVisualTransformation(),
                    trailingIcon = {
                        val image = if (passwordVisible)
                            Icons.Filled.Visibility
                        else
                            Icons.Filled.VisibilityOff
                        val description = if (passwordVisible) "Ocultar contraseña"
                        else "Mostrar contraseña"
                        IconButton(onClick = { passwordVisible = !passwordVisible }) {
                            Icon(imageVector = image, contentDescription = description)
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

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                enabled = buttonEnabled && !isLoading,
                onClick = {
                    loginScreenViewModel.login(snackbarHostState) {
                        navController.navigate(Screen.Items.route)
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.DarkGray
                )

            ) {
                if (isLoading) CircularProgressIndicator(color = Color.White)
                else Text("Iniciar sesión")
            }

            TextButton(
                onClick = { navController.navigate(Screen.Register.route) },
                colors = ButtonDefaults.buttonColors(containerColor = Color.Black)
            ) {
                Text("¿No tienes cuenta? Regístrate")
            }
        }
    }
}