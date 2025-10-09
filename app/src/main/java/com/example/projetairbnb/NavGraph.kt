package com.example.projetairbnb

import AppDatabase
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
import com.example.projetairbnb.ui.viewModels.ApartmentViewModel


@Composable
fun NavGraph(
    viewModel: ApartmentViewModel,
    db: AppDatabase,
){
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Destinations.LOGIN
    ) {
        composable(Destinations.LOGIN) { LoginScreen(viewModel,db) }
        composable(Destinations.SIGNUP) { SignupScreen(viewModel,db) }
        composable(Destinations.HOMEPAGE) { HomepageScreen(viewModel,db) }
        composable(Destinations.PROPERTY) { PropertyScreen(viewModel,db) }
        composable(Destinations.RENT_1) { Rent1Screen(viewModel,db) }
        composable(Destinations.RENT_2) { Rent2Screen(viewModel,db) }
        composable(Destinations.RENT_3) { Rent3Screen(viewModel,db) }
        composable(Destinations.MESSAGERIE) { MessagerieScreen(viewModel,db) }
        composable(Destinations.CONVERSATION) { ConversationScreen(viewModel,db) }
        composable(Destinations.PROFILE) { ProfileScreen(viewModel,db) }
    }
}