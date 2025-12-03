package com.example.projetairbnb.ui.components.bars

import android.util.Log
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.projetairbnb.ui.components.bars.topbars.ApartmentTopBar
import com.example.projetairbnb.ui.components.bars.topbars.BaseTopBar
import com.example.projetairbnb.ui.components.bars.topbars.HomeTopBar
import com.example.projetairbnb.ui.viewModels.Destinations
import com.example.projetairbnb.ui.viewModels.MessagesUserViewModel

@Composable
fun DynamicTopBar(navController: NavController,
                  onBackClick: () -> Unit,
                  isFavorited: Boolean,
                  showFavourite:Boolean,
                  onClickFavourite: () -> Unit,
                  onShareClick: () -> Unit,
                  onSettingClick:()->Unit,
                  searchQuery:String,
                  onQueryChange: (elem:String) ->Unit,
                  messageUserViewModel: MessagesUserViewModel,
                  ) {
    val entry by navController.currentBackStackEntryAsState()
    val curDest = entry?.destination?.route
    if (curDest?.isNotEmpty() ?: false) {
        when {
            curDest == Destinations.HOMEPAGE -> HomeTopBar(
                searchQuery = searchQuery,
                onQueryChange = onQueryChange
            )
            curDest.startsWith(Destinations.PROPERTY) -> ApartmentTopBar(
                onBackClick =onBackClick ,
                isFavorited =isFavorited ,
                showFavourite =showFavourite ,
                onClickFavourite =onClickFavourite ,
                onShareClick =onShareClick
            )
            curDest == Destinations.PROFILE -> BaseTopBar(
                title = "Profile", onBackClick = onBackClick,
                showBackButton = true,
                onSettingClick = onSettingClick,
                showSettingButton = true
            )
            curDest == Destinations.MESSAGERIE -> BaseTopBar(
                title = "Messages", onBackClick = onBackClick,
                showBackButton = true,
            )
            curDest == Destinations.RENT_1 -> BaseTopBar(
                title = "Create Listing - Step 1", onBackClick = onBackClick,
                showBackButton = true,
            )
            curDest == Destinations.RENT_2 -> BaseTopBar(
                title = "Create Listing - Step 2", onBackClick = onBackClick,
                showBackButton = true,
            )
            curDest == Destinations.RENT_3 -> BaseTopBar(
                title = "Create Listing - Step 3", onBackClick = onBackClick,
                showBackButton = true,
            )
            curDest.startsWith(Destinations.CONVERSATION) -> BaseTopBar("Conversation",true, onBackClick = {
                val otherUserId = entry?.arguments?.getString("userId") ?: return@BaseTopBar
                messageUserViewModel.markMessagesAsRead(otherUserId)
                onBackClick()
            })
            else -> {}
        }
    }
}
