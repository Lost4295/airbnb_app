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
import com.example.projetairbnb.ui.screens.authentication.LoginSignupScreen
import com.example.projetairbnb.ui.viewModels.Destinations
import com.example.projetairbnb.ui.viewModels.ApartmentViewModel
import com.example.projetairbnb.ui.viewModels.ChatViewModel
import com.example.projetairbnb.ui.viewModels.MessagesUserViewModel


@Composable
fun NavGraph(
    viewModel: ApartmentViewModel,
    chatViewModel: ChatViewModel,
    db: AppDatabase,
    userViewModel: MessagesUserViewModel,
) {
    val navController = rememberNavController()
    val onSearch: () -> Unit = {navController.navigate(Destinations.HOMEPAGE)}
    val onRent: () -> Unit = {navController.navigate(Destinations.RENT_1)}
    val onMessagerie: () -> Unit = {navController.navigate(Destinations.MESSAGERIE)}
    val onProfile: () -> Unit = {navController.navigate(Destinations.PROFILE)}

    NavHost(
        navController = navController,
        startDestination = Destinations.AUTH
    ) {
        composable(Destinations.AUTH) { LoginSignupScreen(navController) }
        composable(Destinations.HOMEPAGE) {
            HomepageScreen(
                viewModel,
                db,
                onClick = { id -> navController.navigate("${Destinations.PROPERTY}/$id") },
                onSearch = onSearch,
                onRent = onRent,
                onMessagerie = onMessagerie,
                onProfile = onProfile,
            )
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
                onSearch = onSearch,
                onRent = onRent,
                onMessagerie = onMessagerie,
                onProfile = onProfile,
            )
        }
        composable(Destinations.RENT_1) {
            Rent1Screen(
                viewModel,
                onSearch = onSearch,
                onRent = onRent,
                onMessagerie = onMessagerie,
                onProfile = onProfile,
            )
        }
        composable(Destinations.RENT_2) {
            Rent2Screen(
                viewModel,
                onSearch = onSearch,
                onRent = onRent,
                onMessagerie = onMessagerie,
                onProfile = onProfile,
            )
        }
        composable(Destinations.RENT_3) {
            Rent3Screen(
                viewModel,
                onSearch = onSearch,
                onRent = onRent,
                onMessagerie = onMessagerie,
                onProfile = onProfile,
            )
        }
        composable(Destinations.MESSAGERIE) {
            MessagerieScreen(
                viewModel= userViewModel,
                id = chatViewModel.myID,
                onClick = { cid:String,id:String -> navController.navigate("${Destinations.CONVERSATION}/$cid/$id") },
            )
        }
        composable(route= "${Destinations.CONVERSATION}/{conversationId}/{userId}",
            arguments = listOf(navArgument(name = "userId") { type = NavType.StringType },
                navArgument("conversationId") { type = NavType.StringType })
        ) { entry ->
            val id = entry.arguments?.getString("userId") ?: ""
            val cid = entry.arguments?.getString("conversationId") ?: ""
            ConversationScreen(
                        otherUserId =id,
                        conversationId = cid,
                        viewModel = chatViewModel,
                        onBack = { navController.popBackStack() },
                        senderName = chatViewModel.myName
            )
        }
        composable(Destinations.PROFILE) {
            ProfileScreen(
                viewModel,
                onSearch = onSearch,
                onRent = onRent,
                onMessagerie = onMessagerie,
                onProfile = onProfile,
            )
        }
    }
}