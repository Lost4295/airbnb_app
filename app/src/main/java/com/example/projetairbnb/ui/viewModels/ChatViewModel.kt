package com.example.projetairbnb.ui.viewModels


import RetrofitInstance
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


private val List<ChatMessage>.documents: Any
    get() = this.map { msg ->
        mapOf(
            "id" to msg.id,
            "text" to msg.text,
            "senderId" to msg.senderId,
            "timestamp" to msg.timestamp,
            "senderName" to msg.senderName,
            "recieverId" to msg.recieverId
        )
    }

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
    open val otherUserTyping = _otherUserTyping.asStateFlow()
    private val _usernames = MutableStateFlow<Map<String, String>>(emptyMap())
    val usernames = _usernames.asStateFlow()

    private val _conversationMessages = MutableStateFlow<List<ChatMessage>>(emptyList())
    val messages: StateFlow<List<ChatMessage>> = _conversationMessages

    init {
        chatRepository.registerUser(myName, myID)
        chatRepository.observeUsers(myName)
        viewModelScope.launch {
            chatRepository.initChat().collect { messages ->
                Log.d("ChatViewModel", "New messages received: ${messages.size}")
                _allMessages.value = messages
            }
        }
    }

    fun loadName(userId: String) {
        viewModelScope.launch {
            chatRepository.loadName(userId).collect { name ->
                val currentMap = _usernames.value.toMutableMap()
                currentMap[userId] = name
                _usernames.value = currentMap
            }
        }
    }

    open fun getMessages(sender: String) {
        viewModelScope.launch {
            _allMessages.collect { list ->
                _conversationMessages.value =
                    list.filter { msg ->
                        (msg.senderId == myID && msg.recieverId == sender) ||
                                (msg.senderId == sender && msg.recieverId == myID)
                    }
            }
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
    }


    fun observeOtherUserTyping(conversationId: String, otherUserId: String) {
        viewModelScope.launch {
            chatRepository.observeOtherUserTyping(
                conversationId,
                otherUserId,
            ).collect {
                _otherUserTyping.value = it
            }
        }
    }

    fun markMessagesAsRead(senderId: String) {
        chatRepository.markMessagesAsRead(senderId, myID)
    }

    fun registerUser() {
        chatRepository.registerUser(myName, myID)
    }

    private fun observeUsers() {
        viewModelScope.launch {
            chatRepository.observeUsers(myName).collect {
                _users.value = it
            }
        }
    }

    fun observeUnreadMessages() {
        viewModelScope.launch {
            chatRepository.observeUnreadMessages(myID).collect {
                val unreadCountByUser = it.filter { entry -> entry.value > 0 }
                _unreadByUser.value = unreadCountByUser
                _unreadMessage.value = it.isNotEmpty()
            }
        }
    }
}
