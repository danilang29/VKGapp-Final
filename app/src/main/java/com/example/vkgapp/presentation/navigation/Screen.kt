package com.example.vkgapp.presentation.navigation

sealed class Screen(val route: String) {
    data object Login : Screen("login")
    data object Register : Screen("register")
    data object Items : Screen("items")

    data object Create : Screen("create")

    data object Details : Screen("details/{id}") {
        fun createRoute(id: String) = "details/$id"
    }
}