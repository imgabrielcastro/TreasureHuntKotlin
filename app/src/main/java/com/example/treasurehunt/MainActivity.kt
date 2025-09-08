package com.example.treasurehunt

import HomeScreen
import Pista1Screen
import Pista2Screen
import Pista3Screen
import TesouroScreen
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CacaTesouroApp()
        }
    }
}

@Composable
fun CacaTesouroApp() {
    val navController = rememberNavController()

    Surface(color = MaterialTheme.colorScheme.background) {
        NavHost(
            navController = navController,
            startDestination = "home" // tela inicial
        ) {
            composable("home") { HomeScreen(navController) }
            composable("pista1") { Pista1Screen(navController) }
            composable("pista2") { Pista2Screen(navController) }
            composable("pista3") { Pista3Screen(navController) }
            composable("tesouro") { TesouroScreen(navController) }
        }
    }
}


