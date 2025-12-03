package com.example.projetairbnb.ui.components.bars

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.projetairbnb.ui.components.footer.Footer
import com.example.projetairbnb.ui.viewModels.Destinations

@Composable
fun DynamicFooter(
    navController: NavController,
    onSearch: () -> Unit,
    onRent: () -> Unit,
    onMessagerie: () -> Unit,
    onProfile: () -> Unit,
    hasUnread: Boolean
) {
    val entry by navController.currentBackStackEntryAsState()
    val curDest = entry?.destination?.route
    if (curDest?.isNotEmpty() ?: false) {
        when {
            curDest == Destinations.AUTH -> {}
            else ->
                Footer(
                    onSearchButton = onSearch,
                    onRentButton = onRent,
                    onMessagerieButton = onMessagerie,
                    onProfileButton = onProfile,
                    hasUnreadMessages = hasUnread
                )
        }
    }
}