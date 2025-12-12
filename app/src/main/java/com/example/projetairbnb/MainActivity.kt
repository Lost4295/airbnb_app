package com.example.projetairbnb

import AppDatabase
import RetrofitInstance
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.room.Room
import com.example.projetairbnb.ui.theme.ProjetAirBnbTheme
import com.example.projetairbnb.ui.viewModels.ApartmentViewModel
import com.example.projetairbnb.ui.viewModels.ReservationViewModel
import com.google.firebase.FirebaseApp


class MainActivity : ComponentActivity() {
    private lateinit var viewModel: ApartmentViewModel
    private lateinit var reservationViewModel: ReservationViewModel
    private lateinit var db: AppDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        FirebaseApp.initializeApp(this)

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
            context = applicationContext
        )

        reservationViewModel = ReservationViewModel(
            dao = db.locationDao(),
            apiService = RetrofitInstance.reservationApi,
            context = applicationContext
        )

        enableEdgeToEdge()
        setContent {
            ProjetAirBnbTheme {
                NavGraph(
                    viewModel = viewModel,
                    reservationViewModel = reservationViewModel,
                )
            }
        }
    }
}
