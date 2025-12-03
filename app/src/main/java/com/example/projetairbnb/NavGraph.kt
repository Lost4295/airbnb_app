package com.example.projetairbnb

import AppDatabase
import android.Manifest
import android.content.Context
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
import androidx.compose.runtime.LaunchedEffect
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.projetairbnb.notifications.NotificationHandler
import com.example.projetairbnb.ui.components.bars.DynamicFooter
import com.example.projetairbnb.ui.components.bars.DynamicTopBar
import com.example.projetairbnb.ui.components.footer.Footer
import com.example.projetairbnb.ui.screens.ConversationScreen
import com.example.projetairbnb.ui.screens.HomepageScreen
import com.example.projetairbnb.ui.screens.MessagerieScreen
import com.example.projetairbnb.ui.screens.ProfileScreen
import com.example.projetairbnb.ui.screens.PropertyScreen
import com.example.projetairbnb.ui.screens.Rent1Screen
import com.example.projetairbnb.ui.screens.Rent2Screen
import com.example.projetairbnb.ui.screens.Rent3Screen
import com.example.projetairbnb.ui.screens.authentication.LoginSignupScreen
import com.example.projetairbnb.ui.theme.AirbnbTheme
import com.example.projetairbnb.ui.viewModels.ApartmentViewModel
import com.example.projetairbnb.ui.viewModels.ChatViewModel
import com.example.projetairbnb.ui.viewModels.MessagesUserViewModel
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.isGranted
import com.google.accompanist.permissions.rememberPermissionState
import com.example.projetairbnb.ui.viewModels.Destinations


@OptIn(ExperimentalPermissionsApi::class)
@Composable
fun NavGraph(
    viewModel: ApartmentViewModel,
    chatViewModel: ChatViewModel,
    db: AppDatabase,
    userViewModel: MessagesUserViewModel,
    uid :String,
    myName: String,
    applicationContext: Context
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
                startDestination = Destinations.AUTH
            ) {
                composable(Destinations.AUTH) { LoginSignupScreen(navController) }
                composable(Destinations.HOMEPAGE) {
                    HomepageScreen(
                        viewModel,
                        db,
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
                        db = db,
                        paddingValues = paddingValues
                    )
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
    val onSearch: () -> Unit = {navController.navigate(Destinations.HOMEPAGE)}
    val onRent: () -> Unit = {navController.navigate(Destinations.RENT_1)}
    val onMessagerie: () -> Unit = {navController.navigate(Destinations.MESSAGERIE)}
    val onProfile: () -> Unit = {navController.navigate(Destinations.PROFILE)}
    val postNotificationPermission = rememberPermissionState(permission = Manifest.permission.POST_NOTIFICATIONS)
    val notificationHandler = NotificationHandler(applicationContext)

    LaunchedEffect(key1 = true) {
        if (!postNotificationPermission.status.isGranted) {
            postNotificationPermission.launchPermissionRequest()
        }
    }
    NavHost(
        navController = navController,
        startDestination = Destinations.HOMEPAGE
    ) {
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
                id = uid,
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
                        senderName = myName,
                        uid = uid,
                        messageUserViewModel = userViewModel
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