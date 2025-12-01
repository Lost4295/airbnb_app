package com.example.projetairbnb

import android.app.NotificationChannel
import android.app.NotificationManager
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import com.google.firebase.auth.ktx.auth
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage
import kotlin.random.Random

class MessagingService : FirebaseMessagingService() {

    private lateinit var contentTitle: String

    override fun onMessageReceived(remoteMessage: RemoteMessage) {
        // Quand ton app reçoit une notif → construire une notification
        remoteMessage.notification?.let {
            showNotification(it.title ?: "New message", it.body ?: "")
        }
    }
    override fun onNewToken(token: String) {
        // Ici tu enregistres le token dans Firestore
        Firebase.firestore.collection("users")
            .document(Firebase.auth.uid!!)
            .update("fcmToken", token)
    }

    private fun showNotification(title: String, message: String) {
        val channelId = "chat_messages_channel"

        val notificationBuilder = NotificationCompat.Builder(this, channelId)
            .setSmallIcon(R.drawable.logo)
            .setContentTitle(title)
            .setContentText(message)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)
        val manager = NotificationManagerCompat.from(this)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                channelId,
                "Messages",
                NotificationManager.IMPORTANCE_HIGH
            )
            manager.createNotificationChannel(channel)
        }
        manager.notify(System.currentTimeMillis().toInt(), notificationBuilder.build())
    }
}
