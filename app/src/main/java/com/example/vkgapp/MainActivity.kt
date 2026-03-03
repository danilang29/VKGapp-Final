package com.example.vkgapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.vkgapp.presentation.navigation.NavGraph
import com.example.vkgapp.ui.theme.VKGappTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            VKGappTheme {
                NavGraph()
            }
        }
    }
}