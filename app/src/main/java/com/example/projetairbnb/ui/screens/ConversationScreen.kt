package com.example.projetairbnb.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.projetairbnb.notifications.NotificationHandler
import com.example.projetairbnb.ui.components.ChatMessage
import com.example.projetairbnb.ui.components.bars.TopBar
import com.example.projetairbnb.ui.components.elements.ChatBubble
import com.example.projetairbnb.ui.components.elements.TypingIndicator
import com.example.projetairbnb.ui.components.footer.Footer
import com.example.projetairbnb.ui.theme.AirbnbTheme
import com.example.projetairbnb.ui.viewModels.ChatViewModel
import com.example.projetairbnb.ui.viewModels.MessagesUserViewModel
import com.google.firebase.Firebase
import com.google.firebase.Timestamp
import com.google.firebase.firestore.SetOptions
import com.google.firebase.firestore.firestore
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun ConversationScreen(
    conversationId: String,
    otherUserId: String,
    viewModel: ChatViewModel,
    senderName: String,
    onBack: () -> Unit,
    uid: String,
    messageUserViewModel: MessagesUserViewModel
) {

    var typingJob by remember { mutableStateOf<Job?>(null) }


    var messageText by remember { mutableStateOf("") }
    val colors = AirbnbTheme.colors
    val listState = rememberLazyListState()
    val otherTyping by viewModel.otherUserTyping.collectAsState()
    val usernames = viewModel.usernames.collectAsState().value
    val title = usernames[otherUserId] ?: "Loading..."

    LaunchedEffect(messageText) {
        typingJob?.cancel()
        val isTyping = messageText.isNotEmpty()
        val data = mapOf<String, Any>(
            "isTyping" to isTyping
        )
        Firebase.firestore
            .collection("conversations")
            .document(conversationId)
            .collection("typing")
            .document(uid)
            .set(data, SetOptions.merge())
        typingJob = launch {
            delay(1000)
            Firebase.firestore
                .collection("conversations")
                .document(conversationId)
                .collection("typing")
                .document(uid)
                .set(mapOf("isTyping" to false), SetOptions.merge())
        }
    }
    LaunchedEffect(otherUserId) {
        viewModel.getMessages(otherUserId)
        viewModel.observeOtherUserTyping(conversationId, otherUserId)
        viewModel.loadName(otherUserId)
    }
    val messages = viewModel.messages.collectAsState().value
    LaunchedEffect(messages.size) {
        if (messages.isNotEmpty()) {
            listState.animateScrollToItem(messages.size - 1)
        }
    }
    val context = LocalContext.current

    val handler = NotificationHandler(context)

    Scaffold(
        topBar = {
            Column(
                modifier = Modifier
                    .background(colors.surface)
                    .systemBarsPadding()
            ) {
                TopBar(
                    title = title,
                    onBackClick = {
                        messageUserViewModel.markMessagesAsRead(otherUserId)
                        onBack()
                    },
                    showBackButton = true
                ) {}
            }
        },
        bottomBar = {
            Footer(
                onSearchButton = { },
                onRentButton = { },
                onMessagerieButton = { },
                onProfileButton = { }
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
                LazyColumn(modifier = Modifier.weight(1f), state = listState) {
                    items(messages) { message ->
                        val isMine = message.senderId == uid

                        ChatBubble(message, isMine)
                    }
                }
                Column(
                    modifier = Modifier
                        .padding(8.dp)
                        .navigationBarsPadding()
                        .imePadding()
                ) {
                    TypingIndicator(title, otherTyping)
                    Row(modifier = Modifier.padding(3.dp)) {
                        TextField(
                            value = messageText,
                            onValueChange = { messageText = it },
                            modifier = Modifier.weight(1f),
                            placeholder = { Text("Type a message...") }
                        )
                        Button(onClick = {
                            viewModel.sendMessage(
                                messageText, senderName, otherUserId,conversationId
                            )
                            messageText = ""
                        }) {
                            Text("Send")
                        }
                    }
                }
            }
        }
    }
}

@Preview
@Composable
fun ConversationScreenPreview() {
    val colors = AirbnbTheme.colors
    Scaffold(
        topBar = {
            Column(
                modifier = Modifier
                    .background(colors.surface)
                    .systemBarsPadding()
            ) {
                TopBar(
                    title = "Disccussion avec User",
                    onBackClick = { },
                    showBackButton = true
                ) {}
            }
        },
        bottomBar = {
            Footer(
                onSearchButton = { },
                onRentButton = { },
                onMessagerieButton = { },
                onProfileButton = { }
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
                    items(1) {
                        val isMine = true

                        ChatBubble(
                            message = ChatMessage(
                                id = "1",
                                senderId = "user1",
                                senderName = "User 1",
                                text = "Hello!",
                                timestamp = Timestamp.now(),
                                recieverId = "ijn"
                            ),
                            isMine = isMine
                        )
                    }
                }
                Column(
                    modifier = Modifier
                        .padding(8.dp)
                        .navigationBarsPadding()
                        .imePadding()
                ) {
                    TypingIndicator(
                        user = "User",
                        show = true
                    )
                    Row(modifier = Modifier.padding(3.dp)) {
                        TextField(
                            value = "",
                            onValueChange = { },
                            modifier = Modifier.weight(1f),
                            placeholder = { Text("Type a message...") }
                        )
                        Button(onClick = {
                        }) {
                            Text("Send")
                        }
                    }
                }
            }
        }
    }
}




