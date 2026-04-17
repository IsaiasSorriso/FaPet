package com.example.aplicativofapet

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.aplicativofapet.ui.screens.*
import com.example.aplicativofapet.ui.theme.AplicativoFaPetTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AplicativoFaPetTheme {
                AppNavigation()
            }
        }
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "login") {
        composable("login") {
            LoginScreen(
                onLoginSuccess = { navController.navigate("home") },
                onNavigateToRegister = { navController.navigate("register") }
            )
        }
        composable("register") {
            RegisterScreen(
                onRegisterSuccess = { navController.navigate("home") },
                onBackToLogin = { navController.popBackStack() }
            )
        }
        composable("home") {
            HomeScreen(onNavigate = { route -> navController.navigate(route) })
        }
        composable("products") {
            ProductCrudScreen(onBack = { navController.popBackStack() })
        }
        composable("sales") {
            SaleCrudScreen(onBack = { navController.popBackStack() })
        }
        composable("donations") {
            DonationCrudScreen(onBack = { navController.popBackStack() })
        }
        composable("deliveries") {
            DeliveryCrudScreen(onBack = { navController.popBackStack() })
        }
        composable("partners") {
            PartnerCrudScreen(onBack = { navController.popBackStack() })
        }
        composable("services") {
            ServiceCrudScreen(onBack = { navController.popBackStack() })
        }
        composable("pets") {
            PetCrudScreen(onBack = { navController.popBackStack() })
        }
    }
}
