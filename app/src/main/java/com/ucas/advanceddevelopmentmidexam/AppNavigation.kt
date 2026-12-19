package com.ucas.advanceddevelopmentmidexam

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.ucas.advanceddevelopmentmidexam.screens.LoginScreen
import com.ucas.advanceddevelopmentmidexam.screens.OrderScreen
import com.ucas.advanceddevelopmentmidexam.screens.ContactScreen

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "login"
    ) {

        composable("login") {
            LoginScreen(
                onLogin = {
                    navController.navigate("order")
                },
                onContact = {
                    navController.navigate("contact")
                }
            )
        }

        composable("order") {
            OrderScreen()
        }

        composable("contact") {
            ContactScreen(
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}