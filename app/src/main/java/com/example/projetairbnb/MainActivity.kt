package com.example.projetairbnb


import AppDatabase
import RetrofitInstance
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.lifecycle.DefaultLifecycleObserver
import androidx.lifecycle.LifecycleObserver
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.ProcessLifecycleOwner
import androidx.lifecycle.ViewModelProvider
import androidx.room.Room
import com.example.projetairbnb.ui.screens.authentication.LoginSignupScreen
import com.example.projetairbnb.ui.theme.ProjetAirBnbTheme
import com.example.projetairbnb.ui.viewModels.ApartmentViewModel
import com.example.projetairbnb.ui.viewModels.ChatViewModel
import com.example.projetairbnb.ui.viewModels.ChatViewModelFactory
import com.example.projetairbnb.ui.viewModels.MessagesUserViewModel
import com.example.projetairbnb.ui.viewModels.MessagesUserViewModelFactory
import com.google.firebase.Firebase
import com.google.firebase.FirebaseApp
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.firestore.firestore
import com.google.firebase.messaging.FirebaseMessaging

class MainActivity : ComponentActivity(), LifecycleObserver {
    private lateinit var viewModel: ApartmentViewModel

    private lateinit var db: AppDatabase

    private lateinit var chatViewModel: ChatViewModel
    private lateinit var userViewModel: MessagesUserViewModel

    companion object {
        var isVisible = false
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        ProcessLifecycleOwner.get().lifecycle.addObserver(AppLifecycleObserver())

        FirebaseApp.initializeApp(this)
        val notificationChannel = NotificationChannel(
            "notification_channel_id",
            "Notification name",
            NotificationManager.IMPORTANCE_HIGH
        )
        val notificationManager = getSystemService(NOTIFICATION_SERVICE) as NotificationManager

        // Setting up the channel
        notificationManager.createNotificationChannel(notificationChannel)



        db = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "airbnb_database"
        )
            .fallbackToDestructiveMigration(true) // ← supprime et recrée la DB si version change 
            .build()

        viewModel = ApartmentViewModel(
            dao = db.apartmentDao(),
            apiService = RetrofitInstance.apartmentApi,
            context = this
        )

        enableEdgeToEdge()
        setContent {
            var uid by remember { mutableStateOf<String?>(null) }
            var connectedUser by remember { mutableStateOf<FirebaseUser?>(null) }
            ProjetAirBnbTheme {
                Log.d("theme", "Dark mode is ${isSystemInDarkTheme()}")
                if (uid == null) {
                    LoginSignupScreen({ user ->
                        uid = user.uid
                        connectedUser = user
                        FirebaseMessaging.getInstance().token.addOnCompleteListener {
                            val token = it.result
                            Firebase.firestore.collection("users")
                                .document(uid!!)
                                .update("fcmToken", token)
                            Log.d("FCM_TOKEN", "Token = ${it.result}")

                        }

                    })
                } else {
                    val name = connectedUser?.email.toString().substringBefore('@')
                    chatViewModel =
                        ViewModelProvider(
                            this,
                            ChatViewModelFactory(uid!!,name,)
                        )[ChatViewModel::class.java]

                    userViewModel = ViewModelProvider(
                        this,
                        MessagesUserViewModelFactory(
                            name, uid!!,
                            this
                        )
                    )[MessagesUserViewModel::class.java]
                    userViewModel.observeUnreadMessages()
                    val hasUnread by userViewModel.unreadMessage.collectAsState()



                    NavGraph(
                        viewModel = viewModel,
                        db = db,
                        chatViewModel = chatViewModel,
                        userViewModel = userViewModel,
                        uid = uid!!,
                        applicationContext = applicationContext,
                        myName = name,
                        hasUnread =hasUnread
                    )
                }
            }
        }
    }

    class AppLifecycleObserver : DefaultLifecycleObserver {

        override fun onStart(owner: LifecycleOwner) {
            super.onStart(owner)
            isVisible = true
        }

        override fun onStop(owner: LifecycleOwner) {
            super.onStop(owner)
            isVisible = false
        }
    }
}
