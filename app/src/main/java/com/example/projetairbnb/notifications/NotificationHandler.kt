package com.example.projetairbnb.notifications

import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import androidx.core.app.NotificationCompat
import androidx.core.app.RemoteInput
import com.example.projetairbnb.R
import kotlin.random.Random

class NotificationHandler(private val context: Context) {
    private val notificationManager = context.getSystemService(NotificationManager::class.java)
    private val notificationChannelID = "notification_channel_id"

    private val KEY_TEXT_REPLY = "key_text_reply"
    fun showSimpleNotification(title: String, message: String, recieverId: String, myId:String,
                               conversationId: String,
                               senderName: String) {
        val replyLabel = "Enter your reply here"
        val remoteInput: RemoteInput = RemoteInput.Builder(KEY_TEXT_REPLY)
            .setLabel(replyLabel)
            .build()
        val intent = Intent(context, NotificationReceiver::class.java).apply {
            putExtra("recieverId", recieverId)
            putExtra("myID", myId)
            putExtra("conversationId", conversationId)
            putExtra("senderName", senderName)
        }
        val pendingIntent = PendingIntent.getBroadcast(
            context,
            0,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_MUTABLE
        )
        val action = NotificationCompat.Action.Builder(
            R.drawable.ic_reply, // icône de l'action
            "Répondre",
            pendingIntent
        ).addRemoteInput(remoteInput)
            .build()

        val notification = NotificationCompat.Builder(context, notificationChannelID)
            .setContentTitle(title)
            .setContentText(message)
            .setSmallIcon(R.drawable.logo)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)
            .addAction(action)
            .build()  // finalizes the creation

        notificationManager.notify(Random.nextInt(), notification)
    }
}