package com.example.projetairbnb

import AppDatabase
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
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
        startDestination = Destinations.HOMEPAGE
    ) {
        composable(Destinations.LOGIN) { LoginScreen(viewModel,db) }
        composable(Destinations.SIGNUP) { SignupScreen(viewModel,db) }
        composable(Destinations.HOMEPAGE) {
            HomepageScreen(
                viewModel,
                db,
                onClick = { id -> navController.navigate("${Destinations.PROPERTY}/$id") })
        }
        composable(
            route = "${Destinations.PROPERTY}/{appartId}",
            arguments = listOf(navArgument(name = "appartId") { type = NavType.IntType })
        ) { entry ->
            val id = entry.arguments?.getInt("appartId") ?: -1
            PropertyScreen(
                id = id,
                viewModel = viewModel,
                onBackClick = { navController.popBackStack() },
                db = db,
            )
        }
        composable(Destinations.RENT_1) { Rent1Screen(viewModel,db) }
        composable(Destinations.RENT_2) { Rent2Screen(viewModel,db) }
        composable(Destinations.RENT_3) { Rent3Screen(viewModel,db) }
        composable(Destinations.MESSAGERIE) { MessagerieScreen(viewModel,db) }
        composable(Destinations.CONVERSATION) { ConversationScreen(viewModel,db) }
        composable(Destinations.PROFILE) { ProfileScreen(viewModel,db) }
    }
}