package com.example.projetairbnb

import android.Manifest
import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.unit.dp
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.projetairbnb.ui.components.bars.DynamicFooter
import com.example.projetairbnb.ui.components.bars.DynamicTopBar
import com.example.projetairbnb.ui.screens.ConversationScreen
import com.example.projetairbnb.ui.screens.CreateAnnouncement
import com.example.projetairbnb.ui.screens.HomepageScreen
import com.example.projetairbnb.ui.screens.MessagerieScreen
import com.example.projetairbnb.ui.screens.MyReservationsScreen
import com.example.projetairbnb.ui.screens.PaymentScreen
import com.example.projetairbnb.ui.screens.ProfileScreen
import com.example.projetairbnb.ui.screens.ReservationScreen
import com.example.projetairbnb.ui.screens.apartment.PropertyScreen
import com.example.projetairbnb.ui.theme.AirbnbTheme
import com.example.projetairbnb.ui.viewModels.ApartmentViewModel
import com.example.projetairbnb.ui.viewModels.ChatViewModel
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.isGranted
import com.google.accompanist.permissions.rememberPermissionState
import com.example.projetairbnb.ui.viewModels.ReservationViewModel
import com.example.projetairbnb.ui.viewModels.Destinations
import com.example.projetairbnb.ui.viewModels.ImageViewModel
import com.example.projetairbnb.ui.viewModels.PaymentViewModel
import com.example.projetairbnb.ui.viewModels.UidViewModel
import com.stripe.android.paymentsheet.PaymentSheet

@RequiresApi(Build.VERSION_CODES.TIRAMISU)
@OptIn(ExperimentalPermissionsApi::class)
@Composable
fun NavGraph(
    viewModel: ApartmentViewModel,
    chatViewModel: ChatViewModel,
    uid: String,
    myName: String,
    hasUnread: Boolean,
    reservationViewModel: ReservationViewModel,
    paymentViewModel: PaymentViewModel,
    paymentSheet: PaymentSheet,
    uidViewModel: UidViewModel,
    imageViewModel: ImageViewModel
) {
    val navController = rememberNavController()
    val onSearch: () -> Unit = { navController.navigate(Destinations.HOMEPAGE) }
    val onRent: () -> Unit = { navController.navigate(Destinations.CREATE_ANNOUNCEMENT) }
    val onMessagerie: () -> Unit = { navController.navigate(Destinations.MESSAGERIE) }
    val onProfile: () -> Unit = { navController.navigate(Destinations.PROFILE) }
    val onBack: () -> Unit = { navController.popBackStack() }
    val colors = AirbnbTheme.colors
    var searchQuery by remember { mutableStateOf("") }
    val postNotificationPermission =
        rememberPermissionState(permission = Manifest.permission.POST_NOTIFICATIONS)

    LaunchedEffect(key1 = true) {
        if (!postNotificationPermission.status.isGranted) {
            postNotificationPermission.launchPermissionRequest()
        }
    }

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
                onQueryChange = { newQuery -> searchQuery = newQuery },
                viewModel = chatViewModel
            )
        },
        bottomBar = {
            DynamicFooter(
                navController,
                onSearch = onSearch,
                onRent = onRent,
                onMessagerie = onMessagerie,
                onProfile = onProfile,
                hasUnread = hasUnread
            )
        },
        containerColor = colors.background,
        modifier = Modifier.padding(top = 20.dp)
    ) { paddingValues ->
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            color = colors.surface
        ) {
            NavHost(
                navController = navController,
                startDestination = Destinations.LOADING
            ) {
                composable(Destinations.HOMEPAGE) {
                    HomepageScreen(
                        viewModel,
                        onClick = { id -> navController.navigate("${Destinations.PROPERTY}/$id") },
                        searchQuery = searchQuery,
                        imageViewModel = imageViewModel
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
                        onBookClick = { navController.navigate("${Destinations.RESERVATION}/$id") },
                        paddingValues = paddingValues,
                        imageViewModel = imageViewModel
                    )
                }

                composable(
                    route = "buy/{amount}",
                    arguments = listOf(navArgument(name = "amount") {
                        type = NavType.IntType
                    })
                ) { entry ->
                    val amount = entry.arguments?.getInt("amount") ?: -1
                    val reservationSuccess by reservationViewModel.reservationSuccess

                    LaunchedEffect(reservationSuccess) {
                        if (reservationSuccess) {
                            reservationViewModel.resetSuccess()
                            navController.navigate(Destinations.HOMEPAGE) {
                                popUpTo(Destinations.HOMEPAGE) { inclusive = true }
                            }
                        }
                    }

                    PaymentScreen(
                        viewModel = paymentViewModel,
                        paymentSheet = paymentSheet,
                        onPaymentSuccess = {
                            paymentViewModel.resetPayment()
                            reservationViewModel.confirmDraftReservation(uid)
                        },
                        onPaymentFailure = { _ ->
                            reservationViewModel.setError("Payment failed. Please try again.")
                            navController.popBackStack()
                        }, amount = amount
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
                            onClick = {
                                total ->
                                // Navigate to payment immediately
                                paymentViewModel.resetPayment()
                                navController.navigate("buy/${total}" )
                            },
                            onReservationSuccess = {
                                // Handled in PaymentScreen
                            },
                            paddingValues = paddingValues,
                            uid = uid,
                        )
                    }
                }
                composable(Destinations.CREATE_ANNOUNCEMENT) {

                    CreateAnnouncement(
                        viewModel,
                        navController = navController,
                        uid = uid,
                        imageViewModel = imageViewModel
                    )

                }
                composable(Destinations.MESSAGERIE) {
                    MessagerieScreen(
                        viewModel = chatViewModel,
                        id = uid,
                        onClick = { cid: String, id: String -> navController.navigate("${Destinations.CONVERSATION}/$cid/$id") },
                    )
                }
                composable(
                    route = "${Destinations.CONVERSATION}/{conversationId}/{userId}",
                    arguments = listOf(
                        navArgument(name = "userId") { type = NavType.StringType },
                        navArgument("conversationId") { type = NavType.StringType })
                ) { entry ->
                    val id = entry.arguments?.getString("userId") ?: ""
                    val cid = entry.arguments?.getString("conversationId") ?: ""
                    ConversationScreen(
                        otherUserId = id,
                        conversationId = cid,
                        viewModel = chatViewModel,
                        senderName = myName,
                        uid = uid,
                    )
                }
                composable(Destinations.PROFILE) {
                    ProfileScreen(
                        paddingValues = paddingValues,
                        navController = navController,
                        uidViewModel = uidViewModel
                        )
                }
                composable(Destinations.LOADING) {
                    navController.navigate(Destinations.HOMEPAGE)
                }
                composable(Destinations.MY_RESERVATIONS) {
                    MyReservationsScreen(
                        reservationViewModel = reservationViewModel,
                        apartmentViewModel = viewModel,
                        paddingValues = paddingValues,
                        userId = uid
                    )
                }
            }
        }
    }
}