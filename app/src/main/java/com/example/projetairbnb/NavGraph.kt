package com.example.projetairbnb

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
import com.example.projetairbnb.ui.screens.PaymentScreen
import com.example.projetairbnb.ui.screens.ProfileScreen
import com.example.projetairbnb.ui.screens.PropertyScreen
import com.example.projetairbnb.ui.screens.Rent1Screen
import com.example.projetairbnb.ui.screens.Rent2Screen
import com.example.projetairbnb.ui.screens.Rent3Screen
import com.example.projetairbnb.ui.screens.SignupScreen
import com.example.projetairbnb.ui.viewModels.Destinations
import com.example.projetairbnb.ui.viewModels.ApartmentViewModel
import com.example.projetairbnb.viewmodels.PaymentViewModel
import com.stripe.android.paymentsheet.PaymentSheet


@Composable
fun NavGraph(
    viewModel: ApartmentViewModel,
    paymentViewModel: PaymentViewModel,
    paymentSheet: PaymentSheet
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Destinations.HOMEPAGE
    ) {
        composable(Destinations.LOGIN) { LoginScreen(viewModel) }
        composable(Destinations.SIGNUP) { SignupScreen(viewModel) }
        composable(Destinations.HOMEPAGE) {
            HomepageScreen(
                viewModel,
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
                onClick = {
                    // setPaymentState to ready
                    paymentViewModel.resetPayment()
                    navController.navigate("buy")}
            )
        }
        composable(
            route = "${Destinations.RENT_1}/{appartId}",
            arguments = listOf(navArgument(name = "appartId") { type = NavType.IntType })
        ) { entry ->
            val id = entry.arguments?.getInt("appartId")
            Rent1Screen(
                id = id,
                viewModel = viewModel
            )
        }
        composable(
            route = "${Destinations.RENT_2}/{appartId}",
            arguments = listOf(navArgument(name = "appartId") { type = NavType.IntType })
        ) { entry ->
            val id = entry.arguments?.getInt("appartId")
            Rent2Screen(
                id = id,
                viewModel = viewModel
            )
        }
        composable(
            route = "${Destinations.RENT_3}/{appartId}",
            arguments = listOf(navArgument(name = "appartId") { type = NavType.IntType })
        ) { entry ->
            val id = entry.arguments?.getInt("appartId")
            Rent3Screen(
                id = id,
                viewModel = viewModel
            )
        }
        composable(
            route = "buy"
        ) {
            PaymentScreen(
                viewModel = paymentViewModel,
                paymentSheet = paymentSheet,
            )
        }
        composable(Destinations.MESSAGERIE) { MessagerieScreen(viewModel) }
        composable(Destinations.CONVERSATION) { ConversationScreen(viewModel) }
        composable(Destinations.PROFILE) { ProfileScreen(viewModel) }
    }
}