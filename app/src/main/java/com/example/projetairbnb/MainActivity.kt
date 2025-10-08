package com.example.projetairbnb

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.projetairbnb.ui.screens.ConversationScreen
import com.example.projetairbnb.ui.screens.HomepageScreen
import com.example.projetairbnb.ui.screens.LoginScreen
import com.example.projetairbnb.ui.screens.MessagerieScreen
import com.example.projetairbnb.ui.screens.ProfileScreen
import com.example.projetairbnb.ui.screens.PropertyScreen
import com.example.projetairbnb.ui.screens.Rent1Screen
import com.example.projetairbnb.ui.screens.Rent2Screen
import com.example.projetairbnb.ui.screens.Rent3Screen
import com.example.projetairbnb.ui.screens.SignupScreen
import com.example.projetairbnb.ui.viewModels.Destinations

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ProjectAirBnbApp()
        }
    }
}

@Composable
fun ProjectAirBnbApp() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Destinations.LOGIN
    ) {
        composable(Destinations.LOGIN) { LoginScreen(navController) }
        composable(Destinations.SIGNUP) { SignupScreen(navController) }
        composable(Destinations.HOMEPAGE) { HomepageScreen(navController) }
        composable(Destinations.PROPERTY) { PropertyScreen(navController) }
        composable(Destinations.RENT_1) { Rent1Screen(navController) }
        composable(Destinations.RENT_2) { Rent2Screen(navController) }
        composable(Destinations.RENT_3) { Rent3Screen(navController) }
        composable(Destinations.MESSAGERIE) { MessagerieScreen(navController) }
        composable(Destinations.CONVERSATION) { ConversationScreen(navController) }
        composable(Destinations.PROFILE) { ProfileScreen(navController) }
    }
}