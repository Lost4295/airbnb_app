package com.example.projetairbnb.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.projetairbnb.ui.components.MessageUser
import com.example.projetairbnb.ui.components.bars.TopBar
import com.example.projetairbnb.ui.components.elements.UserRow
import com.example.projetairbnb.ui.components.footer.Footer
import com.example.projetairbnb.ui.theme.AirbnbTheme
import com.example.projetairbnb.ui.viewModels.MessagesUserViewModel

@Composable
fun MessagerieScreen(
    viewModel: MessagesUserViewModel,
    id: String,
    onClick: (String, String) -> Unit,
) {
    val colors = AirbnbTheme.colors
    val hasUnreadMessages by viewModel.unreadMessage.collectAsState()
    Scaffold(
        topBar = {
            Column(
                modifier = Modifier.background(colors.surface)
            ) {
                TopBar("Messagerie", false, {}) {}
            }
        },
        bottomBar = {
            Footer(
                onSearchButton = {},
                onRentButton = {},
                onMessagerieButton = {},
                onProfileButton = {},
                hasUnreadMessages = hasUnreadMessages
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
            val users by viewModel.users.collectAsState()
            val unreadByUser by viewModel.unreadByUser.collectAsState()

            LazyColumn {
                items(users) { user ->
                    val cid = listOf(id, user.id).sorted().joinToString("_")
                    val unreadCount = unreadByUser[user.id] ?: 0
                    UserRow(user, onClick = { viewModel.markMessagesAsRead(user.id)
                        onClick(cid, user.id) }, unreadCount)
                }
            }
        }
    }
}

@Preview
@Composable
fun MessagerieScreenPreview() {
    val colors = AirbnbTheme.colors

    Scaffold(
        topBar = {
            Column(
                modifier = Modifier.background(colors.surface)
            ) {
                TopBar("Messagerie", false, {}) {}
            }
        },
        bottomBar = {
            Footer(
                onSearchButton = {},
                onRentButton = {},
                onMessagerieButton = {},
                onProfileButton = {}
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
            val users = listOf<MessageUser>(
                MessageUser("1", "Utilisateur 1"),
                MessageUser("2", "Utilisateur 2"),
                MessageUser("3", "Utilisateur 3"),
                MessageUser("4", "Utilisateur 4"),
                MessageUser("5", "Utilisateur 5"),
                MessageUser("6", "Utilisateur 6")
            )
            LazyColumn {
                items(users) { user ->
                    UserRow(
                        user, unreadCount = 0,
                        onClick = { }
                    )
                }
            }
        }
    }
}

