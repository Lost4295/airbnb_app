package com.example.projetairbnb.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.projetairbnb.ui.components.elements.ChatBubble
import com.example.projetairbnb.ui.components.footer.Footer
import com.example.projetairbnb.ui.theme.AirbnbTheme
import com.example.projetairbnb.ui.viewModels.ChatViewModel


@Composable
fun ConversationScreen(
                       onSearch: () -> Unit,
                       onRent: () ->Unit,
                       onMessagerie: () ->Unit,
                       onProfile: () ->Unit,
                       viewModel: ChatViewModel,
                       currentUserId: String
) {
    val messages by viewModel.messages.collectAsState()
    var messageText by remember { mutableStateOf("") }
    val colors = AirbnbTheme.colors

    Scaffold(
        topBar = {
            Column(
                modifier = Modifier.background(colors.surface)
            ) {

            }
        },
        bottomBar = {
            Footer(
                onSearchButton = onSearch,
                onRentButton = onRent,
                onMessagerieButton = onMessagerie,
                onProfileButton = onProfile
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
            Column(modifier = Modifier.fillMaxSize()) {
                LazyColumn(modifier = Modifier.weight(1f)) {
                    items(messages) { message ->
                        val isMine = message.senderId == currentUserId

                        ChatBubble(message, isMine)
                    }
                }

                Row(modifier = Modifier.padding(8.dp)) {
                    TextField(
                        value = messageText,
                        onValueChange = { messageText = it },
                        modifier = Modifier.weight(1f),
                        placeholder = { Text("Type a message...") }
                    )
                    Button(onClick = {
                        viewModel.sendMessage(messageText, currentUserId)
                        messageText = ""
                    }) {
                        Text("Send")
                    }
                }
            }
        }
    }
}