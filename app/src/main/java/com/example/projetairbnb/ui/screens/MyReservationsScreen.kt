package com.example.projetairbnb.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.projetairbnb.bdd.entity.ApartmentEntity
import com.example.projetairbnb.bdd.entity.LocationEntity
import com.example.projetairbnb.ui.theme.AirbnbTheme
import com.example.projetairbnb.ui.viewModels.ApartmentViewModel
import com.example.projetairbnb.ui.viewModels.ReservationViewModel
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun MyReservationsScreen(
    reservationViewModel: ReservationViewModel,
    apartmentViewModel: ApartmentViewModel,
    paddingValues: PaddingValues,
    userId: Int = 1 // TODO: Get actual user ID
) {
    val colors = AirbnbTheme.colors
    val reservations = reservationViewModel.reservations
    val isLoading by reservationViewModel.isLoading
    val apartments = apartmentViewModel.apartments

    LaunchedEffect(Unit) {
        reservationViewModel.loadUserReservations(userId)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
    ) {

        if (isLoading) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(color = colors.primary)
            }
        } else if (reservations.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "No reservations found.",
                    color = colors.textSecondary,
                    fontSize = 18.sp
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(reservations) { reservation ->
                    val apartment = apartments.find { it.id.toLong() == reservation.apartmentId }
                    ReservationItem(
                        reservation = reservation,
                        apartment = apartment,
                        colors = colors
                    )
                }
            }
        }
    }
}

@Composable
fun ReservationItem(
    reservation: LocationEntity,
    apartment: ApartmentEntity?,
    colors: com.example.projetairbnb.ui.theme.AirbnbColors
) {
    val dateFormat = SimpleDateFormat("MMM dd, yyyy", Locale.getDefault())

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = colors.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = apartment?.title ?: "Apartment #${reservation.apartmentId}",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = colors.textPrimary,
                    modifier = Modifier.weight(1f)
                )
                Text(
                    text = "${reservation.price.toInt()}€",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = colors.primary
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "${dateFormat.format(Date(reservation.startDate))} - ${dateFormat.format(Date(reservation.endDate))}",
                color = colors.textSecondary,
                fontSize = 14.sp
            )

            Spacer(modifier = Modifier.height(8.dp))
            
            Row(verticalAlignment = Alignment.CenterVertically) {
                 Text(
                    text = "Guests: ",
                    color = colors.textSecondary,
                    fontSize = 14.sp
                )
                 Text(
                    text = "${reservation.adults + reservation.kids} (+${reservation.babies} babies)",
                    color = colors.textPrimary,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}
