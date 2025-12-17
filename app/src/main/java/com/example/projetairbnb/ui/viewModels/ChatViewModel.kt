package com.example.projetairbnb.ui.viewModels


import com.example.projetairbnb.service.RetrofitInstance
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.projetairbnb.repositories.ChatInterface
import com.example.projetairbnb.service.NotificationData
import com.example.projetairbnb.ui.components.ChatMessage
import com.example.projetairbnb.ui.components.MessageUser
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch


open class ChatViewModel(
    private val myID: String, private val myName: String,
    private val chatRepository: ChatInterface
) : ViewModel() {
    private val _users = MutableStateFlow<List<MessageUser>>(emptyList())
    val users = _users.asStateFlow()

    private val _unreadByUser = MutableStateFlow<Map<String, Int>>(emptyMap())
    val unreadByUser: StateFlow<Map<String, Int>> = _unreadByUser.asStateFlow()
    private val _unreadMessage = MutableStateFlow(false)
    val unreadMessage: StateFlow<Boolean> = _unreadMessage.asStateFlow()

    private val _allMessages = MutableStateFlow<List<ChatMessage>>(emptyList())

    private val _otherUserTyping = MutableStateFlow(false)
    val otherUserTyping = _otherUserTyping.asStateFlow()
    private val _usernames = MutableStateFlow<Map<String, String>>(emptyMap())
    val usernames = _usernames.asStateFlow()

    private val _conversationMessages = MutableStateFlow<List<ChatMessage>>(emptyList())
    val messages: StateFlow<List<ChatMessage>> = _conversationMessages

    init {
        try {
            registerUser()
            viewModelScope.launch {
                try {

                    observeUsers()
                    chatRepository.initChat().collect { messages ->
                        Log.d("ChatViewModel", "New messages received: ${messages.size}")
                        _allMessages.value = messages
                    }
                } catch (exc: Exception) {
                    Log.e("ChatViewModel", "Error in init block: ${exc.message}")
                }
            }
        } catch (exception: Exception) {
            Log.e("ChatViewModel", "Error initializing ChatViewModel: ${exception.message}")
        }
    }

    fun loadName(userId: String) {
        try {
            viewModelScope.launch {
                chatRepository.loadName(userId).collect { name ->
                    val currentMap = _usernames.value.toMutableMap()
                    currentMap[userId] = name
                    _usernames.value = currentMap
                }
            }
        } catch (exception: Exception) {
            Log.e("ChatViewModel", "Error loading name for user $userId: ${exception.message}")
        }
    }

    fun getMessages(sender: String) {
        try {
            viewModelScope.launch {
                _allMessages.collect { list ->
                    _conversationMessages.value =
                        list.filter { msg ->
                            (msg.senderId == myID && msg.recieverId == sender) ||
                                    (msg.senderId == sender && msg.recieverId == myID)
                        }
                }
            }
        } catch (exception: Exception) {
            Log.e(
                "ChatViewModel",
                "Error getting messages for sender $sender: ${exception.message}"
            )
        }
    }

    fun sendMessage(
        text: String,
        senderName: String = "",
        recieverId: String? = null,
        conversationId: String,
    ) {
        val sentText = text.trim()
        if (sentText.isEmpty()) return
        val id = recieverId ?: "all"
        try {

            viewModelScope.launch {
                chatRepository.sendMessage(text, senderName, id, conversationId, myID)
                RetrofitInstance.notificationApi.sendNotification(
                    NotificationData(
                        sender = myName,
                        receiver = id,
                        text = sentText,
                        senderId = myID
                    )
                )
            }
        } catch (exception: Exception) {
            Log.e("ChatViewModel", "Error sending message: ${exception.message}")
        }
    }


    fun observeOtherUserTyping(conversationId: String, otherUserId: String) {
        try {

            viewModelScope.launch {
                chatRepository.observeOtherUserTyping(
                    conversationId,
                    otherUserId,
                ).collect {
                    _otherUserTyping.value = it
                }
            }
        } catch (exception: Exception) {
            Log.e(
                "ChatViewModel",
                "Error observing typing status for user $otherUserId: ${exception.message}"
            )
        }
    }

    fun markMessagesAsRead(senderId: String) {
        try {
            chatRepository.markMessagesAsRead(senderId, myID)
        } catch (exception: Exception) {
            Log.e(
                "ChatViewModel",
                "Error marking messages as read for sender $senderId: ${exception.message}"
            )
        }
    }

    fun registerUser() {
        try {

            chatRepository.registerUser(myName, myID)
        } catch (exception: Exception) {
            Log.e("ChatViewModel", "Error registering user: ${exception.message}")
        }
    }

    fun observeUsers() {
        viewModelScope.launch {
            try {
                Log.d("ChatViewModel", "Starting to observe users for ID: $myID")
                chatRepository.observeUsers(myID).collect {
                    _users.value = it
                }
            } catch (exception: Exception) {
                Log.e("ChatViewModel", "Error starting to observe users: ${exception.message}")
            }
        }
    }

    fun observeUnreadMessages() {

        viewModelScope.launch {
            try {
                chatRepository.observeUnreadMessages(myID).collect {
                    val unreadCountByUser = it.filter { entry -> entry.value > 0 }
                    _unreadByUser.value = unreadCountByUser
                    _unreadMessage.value = it.isNotEmpty()
                }
            } catch (exception: Exception) {
                Log.e("ChatViewModel", "Error observing unread messages: ${exception.message}")
            }
        }
    }
}
