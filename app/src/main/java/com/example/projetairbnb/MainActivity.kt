package com.example.projetairbnb


import AppDatabase
import RetrofitInstance
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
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
import com.example.projetairbnb.ui.viewModels.ReservationViewModel
import com.example.projetairbnb.ui.viewModels.ChatViewModel
import com.example.projetairbnb.ui.viewModels.ChatViewModelFactory
import com.example.projetairbnb.utils.NetworkUtils
import com.google.firebase.Firebase
import com.google.firebase.FirebaseApp
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.firestore.firestore
import com.google.firebase.messaging.FirebaseMessaging
import com.example.projetairbnb.repositories.FirebaseChatRepository
import com.example.projetairbnb.viewmodels.PaymentViewModel
import kotlin.getValue
import com.example.projetairbnb.viewmodels.PaymentViewModel
import com.stripe.android.paymentsheet.PaymentSheet
import com.stripe.android.paymentsheet.PaymentSheet.Builder
import com.stripe.android.paymentsheet.PaymentSheetResult



open class MainActivity : ComponentActivity(), LifecycleObserver {
    private lateinit var viewModel: ApartmentViewModel
    private lateinit var reservationViewModel: ReservationViewModel
    private lateinit var db: AppDatabase

    private lateinit var paymentSheet: PaymentSheet
    private val viewModel: ApartmentViewModel by viewModels()
    private val paymentViewModel: PaymentViewModel by viewModels()


    private lateinit var chatViewModel: ChatViewModel

    companion object {
        var isVisible = false
        var hasNetwork = true
    }

    fun hasNetwork(): Unit {
        hasNetwork = NetworkUtils.isNetworkAvailable(this)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        paymentSheet = Builder(::onPaymentResult).build(this)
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
            .fallbackToDestructiveMigration(true)
            .build()

        viewModel = ApartmentViewModel(
            dao = db.apartmentDao(),
            apiService = RetrofitInstance.apartmentApi,
            context = this
        )
        hasNetwork()
        NetworkUtils.observeNetworkChanges(
            context = this,
            onNetworkAvailable = {
                hasNetwork = true
                Log.d("Network", "Network available")
            },
            onNetworkLost = {
                hasNetwork = false
                Log.d("Network", "Network lost")
            }
        )

        reservationViewModel = ReservationViewModel(
            dao = db.locationDao(),
            apiService = RetrofitInstance.reservationApi,
            context = applicationContext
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
                            ChatViewModelFactory(
                                uid!!, name,
                                FirebaseChatRepository()
                            )
                        )[ChatViewModel::class.java]

                    chatViewModel.observeUnreadMessages()
                    val hasUnread by chatViewModel.unreadMessage.collectAsState()



                    NavGraph(
                        viewModel = viewModel,
                        db = db,
                        chatViewModel = chatViewModel,
                        uid = uid!!,
                        applicationContext = applicationContext,
                        reservationViewModel = reservationViewModel,
                        myName = name,
                        hasUnread = hasUnread,
                        paymentViewModel,
                        paymentSheet
                    )
                }
            }
        }

    }

    override fun onResume() {
        super.onResume()
        paymentViewModel.startPayment()
    }

    private fun onPaymentResult(paymentSheetResult: PaymentSheetResult) {
        when (paymentSheetResult) {
            is PaymentSheetResult.Completed -> {
                // Handle successful payment
                paymentViewModel.onPaymentSuccess()
            }

            is PaymentSheetResult.Canceled -> {
                // Handle payment cancellation
                paymentViewModel.onPaymentCancelled()
            }

            is PaymentSheetResult.Failed -> {
                // Handle payment failure
                paymentViewModel.onPaymentFailed(paymentSheetResult.error.message)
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
