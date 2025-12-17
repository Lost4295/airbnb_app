package com.example.projetairbnb


import com.example.projetairbnb.bdd.AppDatabase
import com.example.projetairbnb.service.RetrofitInstance
import android.app.NotificationChannel
import android.app.NotificationManager
import android.os.Build
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresApi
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
import com.example.projetairbnb.data.datastore.DataStoreManager
import com.example.projetairbnb.repositories.FirebaseChatRepository
import com.example.projetairbnb.ui.screens.authentication.LoginSignupScreen
import com.example.projetairbnb.ui.theme.ProjetAirBnbTheme
import com.example.projetairbnb.ui.viewModels.ApartmentViewModel
import com.example.projetairbnb.ui.viewModels.ChatViewModel
import com.example.projetairbnb.ui.viewModels.ChatViewModelFactory
import com.example.projetairbnb.ui.viewModels.ImageViewModel
import com.example.projetairbnb.ui.viewModels.ReservationViewModel
import com.example.projetairbnb.ui.viewModels.UidViewModel
import com.example.projetairbnb.bdd.NetworkUtils
import com.example.projetairbnb.ui.viewModels.PaymentViewModel
import com.google.firebase.Firebase
import com.google.firebase.FirebaseApp
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.auth
import com.google.firebase.firestore.firestore
import com.google.firebase.messaging.FirebaseMessaging
import com.stripe.android.paymentsheet.PaymentSheet
import com.stripe.android.paymentsheet.PaymentSheet.Builder
import com.stripe.android.paymentsheet.PaymentSheetResult
import kotlinx.coroutines.runBlocking


open class MainActivity : ComponentActivity(), LifecycleObserver {
    private lateinit var viewModel: ApartmentViewModel
    private lateinit var reservationViewModel: ReservationViewModel
    private lateinit var imageViewModel: ImageViewModel
    private lateinit var db: AppDatabase

    private lateinit var paymentSheet: PaymentSheet
    private lateinit var paymentViewModel: PaymentViewModel


    private lateinit var chatViewModel: ChatViewModel

    private lateinit var uidViewModel: UidViewModel

    companion object {
        var isVisible = false
        var hasNetwork = true
    }

    fun hasNetwork() {
        hasNetwork = NetworkUtils.isNetworkAvailable(this)
    }

    @RequiresApi(Build.VERSION_CODES.TIRAMISU)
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

        paymentViewModel = PaymentViewModel(
            paymentService = RetrofitInstance.paymentApi
        )


        viewModel = ApartmentViewModel(
            dao = db.apartmentDao(),
            apiService = RetrofitInstance.apartmentApi,
            context = this
        )
        imageViewModel = ImageViewModel(
            imageApi = RetrofitInstance.imageApi,
        )
        uidViewModel = UidViewModel(DataStoreManager(this))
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
            var connectedUser by remember { mutableStateOf<FirebaseUser?>(null) }
            ProjetAirBnbTheme {
                Log.d("theme", "Dark mode is ${isSystemInDarkTheme()}")
                val uid = uidViewModel.uid.collectAsState().value

                if (uid == "") {
                    LoginSignupScreen({ user ->
                        if (hasNetwork) {
                            uidViewModel.modifyUid(user.uid)
                            uidViewModel.modifyName(
                                Firebase.auth.currentUser?.displayName
                                    ?: connectedUser?.email.toString().substringBefore('@')
                            )
                            connectedUser = user
                            FirebaseMessaging.getInstance().token.addOnCompleteListener {
                                val token = it.result
                                Firebase.firestore.collection("users")
                                    .document(user.uid)
                                    .update("fcmToken", token)
                                Log.d("FCM_TOKEN", "Token = ${it.result}")

                            }
                        }

                    })
                } else {

                    val name = uidViewModel.name.collectAsState().value

                    chatViewModel =
                        ViewModelProvider(
                            this,
                            ChatViewModelFactory(
                                uid, name,
                                FirebaseChatRepository()
                            )
                        )[ChatViewModel::class.java]
                    if (hasNetwork) {

                        runBlocking {
                            uidViewModel.modifyName(
                                Firebase.auth.currentUser?.displayName
                                    ?: connectedUser?.email.toString()
                                        .substringBefore('@')
                            )
                        }
                        FirebaseMessaging.getInstance().token.addOnCompleteListener {
                            val token = it.result
                            Firebase.firestore.collection("users")
                                .document(Firebase.auth.currentUser?.uid ?: connectedUser!!.uid)
                                .update("fcmToken", token)
                            Log.d("FCM_TOKEN", "Token = ${it.result}")

                        }
                    chatViewModel.observeUnreadMessages()
                    }
                    val hasUnread by chatViewModel.unreadMessage.collectAsState()


                    NavGraph(
                        viewModel = viewModel,
                        chatViewModel = chatViewModel,
                        uid = uid,
                        reservationViewModel = reservationViewModel,
                        myName = name,
                        hasUnread = hasUnread,
                        paymentViewModel = paymentViewModel,
                        paymentSheet = paymentSheet,
                        uidViewModel = uidViewModel,
                        imageViewModel = imageViewModel
                    )
                }
            }
        }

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
                Log.d("Payment", "Payment failed: ${paymentSheetResult.error.message}")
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
