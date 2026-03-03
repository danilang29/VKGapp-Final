package com.example.vkgapp.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.vkgapp.presentation.ui.screens.CreateItemScreen
import com.example.vkgapp.presentation.ui.screens.DetailsScreen
import com.example.vkgapp.presentation.ui.screens.ItemsScreen
import com.example.vkgapp.presentation.ui.screens.RegisterScreen
import com.example.vkgapp.presentation.ui.screens.LoginScreen


@Composable
fun NavGraph(startDestination: String = Screen.Login.route) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = startDestination) {
        composable(Screen.Login.route) {
            LoginScreen(navController)
        }
        composable(Screen.Register.route) {
            RegisterScreen(navController)
        }
        composable(Screen.Items.route) {
            ItemsScreen(navController)
        }
        composable(Screen.Create.route) {
            CreateItemScreen(navController)
        }
        composable(Screen.Details.route) { backStackEntry ->
            val id = backStackEntry.arguments?.getString("id")
            DetailsScreen(navController, id)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun NavGraphPreview() {
    NavGraph()
}