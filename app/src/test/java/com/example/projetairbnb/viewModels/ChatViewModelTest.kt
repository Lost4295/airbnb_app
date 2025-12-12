package com.example.projetairbnb.viewModels

import com.example.projetairbnb.repositories.ChatInterface
import com.example.projetairbnb.repositories.NoNetworkException
import com.example.projetairbnb.ui.components.ChatMessage
import com.example.projetairbnb.ui.components.MessageUser
import com.google.firebase.Timestamp
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import org.junit.Test
import kotlinx.coroutines.test.runTest
import kotlin.reflect.KClass
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertNotNull
import kotlin.test.assertNotSame

class FailingChatRepository : ChatInterface {
    override suspend fun sendMessage(
        text: String,
        senderName: String,
        recieverId: String?,
        conversationId: String,
        myID: String
    ) = throw NoNetworkException("No Network.")

    override fun markMessagesAsRead(senderId: String, recieverId: String) =
        throw NoNetworkException("No Network.")

    override fun registerUser(username: String, myID: String) =
        throw NoNetworkException("No Network.")

    override fun initChat(): Flow<List<ChatMessage>> = throw NoNetworkException("No Network.")

    override suspend fun observeUnreadMessages(recieverId: String): Flow<Map<String, Int>> =
        throw NoNetworkException("No Network.")

    override fun observeOtherUserTyping(
        conversationId: String,
        otherUserId: String
    ): Flow<Boolean> = throw NoNetworkException("No Network.")

    override fun observeUsers(username: String): Flow<List<MessageUser>> =
        throw NoNetworkException("No Network.")

    override fun loadName(uid: String): Flow<String> = throw NoNetworkException("No Network.")
}

class FunctionalChatRepository : ChatInterface {
    val dummyUserId = "user123"
    val dummyUserName = "TestUser"
    val dummyConversationId = "conv123"
    val dummyMessageText = "Hello, World!"
    val otherUserId = "user456"

    val messagesSent = mutableListOf<ChatMessage>()

    // Implement functional methods for testing
    override suspend fun sendMessage(
        text: String,
        senderName: String,
        recieverId: String?,
        conversationId: String,
        myID: String
    ) {
        val message = ChatMessage(
            id = "msg-${System.currentTimeMillis()}",
            senderId = myID,
            recieverId = recieverId ?: "",
            text = text,
            timestamp = Timestamp.now(),
            senderName = senderName,
        )
        messagesSent.add(message)
    }

    override fun markMessagesAsRead(senderId: String, recieverId: String) = Unit

    override fun registerUser(username: String, myID: String) = Unit

    override fun initChat(): Flow<List<ChatMessage>> = flow {
        emit(messagesSent)
    }

    override suspend fun observeUnreadMessages(recieverId: String): Flow<Map<String, Int>> = flow {
        emit(mapOf("conv123" to 2, "conv456" to 5))
    }

    override fun observeOtherUserTyping(
        conversationId: String,
        otherUserId: String
    ): Flow<Boolean> = flow {
        emit(true)
    }

    override fun observeUsers(username: String): Flow<List<MessageUser>> = flow {
        emit(
            listOf(
                MessageUser(id = "user456", username = "OtherUser"),
                MessageUser(id = "user789", username = "AnotherUser")
            )
        )
    }

    override fun loadName(uid: String): Flow<String> = flow {
        emit(dummyUserName)
    }
}

class ChatViewModelTest {
    val dummyUserId = "user123"
    val dummyUserName = "TestUser"
    val dummyConversationId = "conv123"
    val dummyMessageText = "Hello, World!"
    val otherUserId = "user456"
    fun setupRepo(isFunctionnal: Boolean): ChatInterface {

        return if (isFunctionnal) {
            FunctionalChatRepository()
        } else {
            FailingChatRepository()
        }
    }

    @Test
    fun `loadName is success`() = runTest {
        val repo = setupRepo(true)
        var username = "Unknown"
        repo.loadName(dummyUserId).collect {
            username = it
        }
        assertEquals("TestUser", username)
    }

    @Test
    fun `loadName fails without internet`() = runTest {
        val repo = setupRepo(false)
        var username = "Unknown"
        assertFailsWith(
            NoNetworkException::class,
            "Expected NoNetworkException"
        ) {
            repo.loadName(dummyUserId).collect {
                username = it
            }
        }

    }


    @Test
    fun `sendMessage is success`() = runTest {
        val repo = setupRepo(true)
        repo.sendMessage(
            dummyMessageText,
            dummyUserName,
            otherUserId,
            dummyConversationId,
            dummyUserId
        )
    }

    @Test
    fun `sendMessage fails without internet`() = runTest {
        val repo = setupRepo(false)
        assertFailsWith(
            NoNetworkException::class,
            "Expected NoNetworkException"
        ) {
            repo.sendMessage(
                dummyMessageText,
                dummyUserName,
                otherUserId,
                dummyConversationId,
                dummyUserId
            )
        }
    }

    @Test
    fun `observeOtherUserTyping is success`() = runTest {
        val repo = setupRepo(true)
        var isTyping: Boolean? = null
        repo.observeOtherUserTyping(dummyConversationId, otherUserId)
            .collect {
                isTyping = it
            }
        assertNotNull(isTyping)
    }

    @Test
    fun `observeOtherUserTyping fails without internet`() = runTest {
        val repo = setupRepo(false)
        assertFailsWith(
            NoNetworkException::class,
            "Expected NoNetworkException"
        ) {
            var isTyping: Boolean? = null
            repo.observeOtherUserTyping(dummyConversationId, otherUserId)
                .collect {
                    isTyping = it
                }
        }
    }

    @Test
    fun `markMessagesAsRead is success`() = runTest {
        val repo = setupRepo(true)
        repo.markMessagesAsRead(dummyUserId, otherUserId)
    }

    @Test
    fun `markMessagesAsRead fails without internet`() = runTest {
        val repo = setupRepo(false)
        assertFailsWith(
            NoNetworkException::class,
            "Expected NoNetworkException"
        ) {
            repo.markMessagesAsRead(dummyUserId, otherUserId)
        }
    }

    @Test
    fun `registerUser is success`() = runTest {
        val repo = setupRepo(true)
        repo.registerUser(dummyUserName, dummyUserId)
    }

    @Test
    fun `registerUser fails without internet`() = runTest {
        val repo = setupRepo(false)
        assertFailsWith(
            NoNetworkException::class,
            "Expected NoNetworkException"
        ) {
            repo.registerUser(dummyUserName, dummyUserId)
        }
    }

    @Test
    fun `observeUnreadMessages is success`() = runTest {
        val repo = setupRepo(true)
        var messages: Map<String, Int> = emptyMap()
        repo.observeUnreadMessages(otherUserId).collect {
            messages = it
        }
        assertNotSame(emptyMap(), messages)
    }

    @Test
    fun `observeUnreadMessages fails without internet`() = runTest {
        val repo = setupRepo(false)
        assertFailsWith(
            NoNetworkException::class,
            "Expected NoNetworkException"
        ) {
            var messages: Map<String, Int> = emptyMap()
            repo.observeUnreadMessages(otherUserId).collect {
                messages = it
            }
        }
    }

}