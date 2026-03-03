package com.example.vkgapp.presentation.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.vkgapp.presentation.ui.components.ActionMenu
import com.example.vkgapp.presentation.viewmodel.CreateItemViewModel
import org.koin.androidx.compose.koinViewModel
import kotlin.toString

@Composable
fun CreateItemScreen(
    navController: NavController,
    windowItemViewModel: CreateItemViewModel = koinViewModel()
) {
    val item by windowItemViewModel.item.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }


    Scaffold(
        topBar = {
            ActionMenu(navController)
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            Text("Añadir nuevo objeto")

            Spacer(modifier = Modifier.height(16.dp))


            TextField(
                modifier = Modifier.fillMaxWidth(),
                value = item.name,
                onValueChange = { windowItemViewModel.setName(it) },
                label = { Text("Nombre del objeto") }
            )

            Spacer(modifier = Modifier.height(16.dp))

            TextField(
                modifier = Modifier.fillMaxWidth(),
                value = item.description,
                onValueChange = { windowItemViewModel.setDescription(it) },
                label = { Text("Descripción") }
            )

            Spacer(modifier = Modifier.height(16.dp))

            TextField(
                modifier = Modifier.fillMaxWidth(),
                value = item.price.toString(),
                onValueChange = {
                    it.toIntOrNull()?.let { price ->
                        windowItemViewModel.setPrice(price)
                    }
                },
                label = { Text("Precio") }
            )

            Spacer(modifier = Modifier.height(16.dp))

            TextField(
                modifier = Modifier.fillMaxWidth(),
                value = item.stock.toString(),
                onValueChange = {
                    it.toIntOrNull()?.let { stock ->
                        windowItemViewModel.setStock(stock)
                    }
                },
                label = { Text("Stock") }
            )

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {

                Button(
                    onClick = { navController.popBackStack() },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.DarkGray
                    )
                ) {
                    Text("Cancelar")
                }
                Button(
                    onClick = { windowItemViewModel.save(navController, snackbarHostState) },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.DarkGray
                    )
                ) {
                    Text("Guardar")
                }
            }
        }
    }
}