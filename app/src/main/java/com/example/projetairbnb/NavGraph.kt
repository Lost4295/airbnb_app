package com.example.projetairbnb

import AppDatabase
import android.util.Log
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.projetairbnb.ui.components.bars.DynamicFooter
import com.example.projetairbnb.ui.components.bars.DynamicTopBar
import com.example.projetairbnb.ui.screens.ConversationScreen
import com.example.projetairbnb.ui.screens.HomepageScreen
import com.example.projetairbnb.ui.screens.MessagerieScreen
import com.example.projetairbnb.ui.screens.ProfileScreen
import com.example.projetairbnb.ui.screens.ReservationScreen
import com.example.projetairbnb.ui.screens.apartment.PropertyScreen
import com.example.projetairbnb.ui.screens.Rent1Screen
import com.example.projetairbnb.ui.screens.Rent2Screen
import com.example.projetairbnb.ui.screens.Rent3Screen
import com.example.projetairbnb.ui.screens.authentication.LoginSignupScreen
import com.example.projetairbnb.ui.theme.AirbnbTheme
import com.example.projetairbnb.ui.viewModels.ApartmentViewModel
import com.example.projetairbnb.ui.viewModels.ReservationViewModel
import com.example.projetairbnb.ui.viewModels.Destinations


@Composable
fun NavGraph(
    viewModel: ApartmentViewModel,
    reservationViewModel: ReservationViewModel,
) {
    val navController = rememberNavController()
    val onSearch: () -> Unit = { navController.navigate(Destinations.HOMEPAGE) }
    val onRent: () -> Unit = { navController.navigate(Destinations.RENT_1) }
    val onMessagerie: () -> Unit = { navController.navigate(Destinations.MESSAGERIE) }
    val onProfile: () -> Unit = { navController.navigate(Destinations.PROFILE) }
    val onBack: () -> Unit = { navController.popBackStack() }
    val colors = AirbnbTheme.colors
    var searchQuery by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            DynamicTopBar(
                navController,
                onBackClick = onBack,
                isFavorited = false,
                showFavourite = true,
                onClickFavourite = { Log.d("NavGraph", "Favourite clicked") },
                onShareClick = { Log.d("NavGraph", "Share clicked") },
                onSettingClick = { Log.d("NavGraph", "Settings clicked") },
                searchQuery = searchQuery,
                onQueryChange = { newQuery -> searchQuery = newQuery }
            )
        },
        bottomBar = {
            DynamicFooter(
                navController,
                onSearch = onSearch,
                onRent = onRent,
                onMessagerie = onMessagerie,
                onProfile = onProfile
            )
        },
        containerColor = colors.background
    ) { paddingValues ->
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            color = colors.surface
        ) {
            NavHost(
                navController = navController,
//                startDestination = Destinations.AUTH
                startDestination = Destinations.HOMEPAGE

            ) {
                composable(Destinations.AUTH) { LoginSignupScreen(navController) }
                composable(Destinations.HOMEPAGE) {
                    HomepageScreen(
                        viewModel,
                        onClick = { id -> navController.navigate("${Destinations.PROPERTY}/$id") },
                        searchQuery = searchQuery
                    )
                }

                composable(
                    route = "${Destinations.PROPERTY}/{appartId}",
                    arguments = listOf(navArgument(name = "appartId") {
                        type = NavType.IntType
                    })
                ) { entry ->
                    val id = entry.arguments?.getInt("appartId") ?: -1
                    PropertyScreen(
                        id = id,
                        viewModel = viewModel,
                        onBackClick = onBack,
                        onBookClick = { navController.navigate("${Destinations.RESERVATION}/$id") },
                        paddingValues = paddingValues
                    )
                }

                composable(
                    route = "${Destinations.RESERVATION}/{appartId}",
                    arguments = listOf(navArgument(name = "appartId") {
                        type = NavType.IntType
                    })
                ) { entry ->
                    val id = entry.arguments?.getInt("appartId") ?: -1
                    val apartment = viewModel.apartments.find { it.id.toInt() == id }
                    if (apartment != null) {
                        ReservationScreen(
                            apartment = apartment,
                            reservationViewModel = reservationViewModel,
                            onBackClick = onBack,
                            onReservationSuccess = {
                                navController.navigate(Destinations.HOMEPAGE) {
                                    popUpTo(Destinations.HOMEPAGE) { inclusive = true }
                                }
                            },
                            paddingValues = paddingValues
                        )
                    }
                }
                composable(Destinations.RENT_1) {

                    Rent1Screen(
                        viewModel,
                        paddingValues = paddingValues
                    )

                }
                composable(Destinations.RENT_2) {
                    Rent2Screen(
                        viewModel,
                        paddingValues = paddingValues

                    )

                }
                composable(Destinations.RENT_3) {
                    Rent3Screen(
                        viewModel,
                        paddingValues = paddingValues

                    )
                }
                composable(Destinations.MESSAGERIE) {
                    MessagerieScreen(
                        viewModel,
                        paddingValues = paddingValues

                    )
                }
                composable(Destinations.CONVERSATION) {
                    ConversationScreen(
                        viewModel,
                        paddingValues = paddingValues

                    )
                }
                composable(Destinations.PROFILE) {
                    ProfileScreen(
                        paddingValues = paddingValues,
                        navController = navController,

                        )


                }
            }
        }
    }
}
