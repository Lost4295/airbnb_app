package com.example.projetairbnb.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.projetairbnb.bdd.entity.ApartmentEntity
import com.example.projetairbnb.bdd.entity.LocationEntity
import com.example.projetairbnb.ui.theme.AirbnbColors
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
    onBackClick: () -> Unit
    userId: String
) {
    val colors = AirbnbTheme.colors
    val reservations = reservationViewModel.reservations
    val isLoading by reservationViewModel.isLoading
    val apartments = apartmentViewModel.apartments
    val isLoading by reservationViewModel.isLoading
    val error by reservationViewModel.error
    val isOffline by reservationViewModel.isOffline

    var showCancelDialog by remember { mutableStateOf(false) }
    var reservationToCancel by remember { mutableStateOf<LocationEntity?>(null) }

    LaunchedEffect(Unit) {
        reservationViewModel.loadUserReservations(userId)
    }

    Surface(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues),
        color = colors.surface
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            Text(
                text = "My Reservations",
                fontWeight = FontWeight.Bold,
                textDecoration = TextDecoration.Underline,
                fontSize = 26.sp,
                color = colors.textPrimary
            )

            Spacer(modifier = Modifier.height(8.dp))

            if (isOffline) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF3E0)),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        text = "📴 Offline mode - Showing local data",
                        modifier = Modifier.padding(12.dp),
                        color = Color(0xFFE65100),
                        fontSize = 14.sp
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
            }

            error?.let { errorMessage ->
                if (!errorMessage.contains("success", ignoreCase = true)) {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFFFEBEE)),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(
                            text = errorMessage,
                            modifier = Modifier.padding(12.dp),
                            color = Color(0xFFC62828),
                            fontSize = 14.sp
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            when {
                isLoading -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator(color = colors.primary)
                    }
                }
                reservations.isEmpty() -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "🏠",
                                fontSize = 64.sp
                            )
                            Spacer(modifier = Modifier.height(16.dp))
                            Text(
                                text = "No reservations yet",
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Medium,
                                color = colors.textPrimary
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "Start exploring and book your first stay!",
                                fontSize = 14.sp,
                                color = colors.textSecondary
                            )
                        }
                    }
                }
                else -> {
                    LazyColumn(
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        items(reservations) { reservation ->
                            val apartment = apartments.find { it.id == reservation.apartmentId }
                            ReservationCard(
                                reservation = reservation,
                                apartment = apartment,
                                colors = colors,
                                onCancelClick = {
                                    reservationToCancel = reservation
                                    showCancelDialog = true
                                }
                            )
                        }
                    }
                }
            }
        }
    }

    if (showCancelDialog && reservationToCancel != null) {
        AlertDialog(
            onDismissRequest = {
                showCancelDialog = false
                reservationToCancel = null
            },
            title = {
                Text(
                    text = "Cancel Reservation",
                    fontWeight = FontWeight.Bold
                )
            },
            text = {
                Text("Are you sure you want to cancel this reservation? This action cannot be undone.")
            },
            confirmButton = {
                Button(
                    onClick = {
                        reservationToCancel?.let { reservation ->
                            reservationViewModel.deleteReservation(reservation)
                        }
                        showCancelDialog = false
                        reservationToCancel = null
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE53935))
                ) {
                    Text("Yes, Cancel", color = Color.White)
                }
            },
            dismissButton = {
                OutlinedButton(
                    onClick = {
                        showCancelDialog = false
                        reservationToCancel = null
                    }
                ) {
                    Text("No, Keep it")
                }
            }
        )
    }
}

@Composable
private fun ReservationCard(
    reservation: LocationEntity,
    apartment: ApartmentEntity?,
    colors: AirbnbColors,
    onCancelClick: () -> Unit
) {
    val dateFormat = SimpleDateFormat("MMM dd, yyyy", Locale.getDefault())
    val startDateStr = dateFormat.format(Date(reservation.startDate))
    val endDateStr = dateFormat.format(Date(reservation.endDate))
    val nights = ((reservation.endDate - reservation.startDate) / 86400000L).coerceAtLeast(1)
    val totalTravelers = reservation.adults + reservation.kids + reservation.babies

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = colors.surface),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.Home,
                    contentDescription = null,
                    tint = colors.primary,
                    modifier = Modifier.size(24.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = apartment?.title ?: "Apartment #${reservation.apartmentId}",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = colors.textPrimary
                )
            }

            if (apartment != null) {
                Text(
                    text = "${apartment.city} • ${apartment.address}",
                    fontSize = 14.sp,
                    color = colors.textSecondary,
                    modifier = Modifier.padding(start = 32.dp)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            HorizontalDivider(color = colors.divider)

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.CalendarMonth,
                    contentDescription = null,
                    tint = colors.textSecondary,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Column {
                    Text(
                        text = "$startDateStr → $endDateStr",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium,
                        color = colors.textPrimary
                    )
                    Text(
                        text = "$nights night${if (nights > 1) "s" else ""}",
                        fontSize = 12.sp,
                        color = colors.textSecondary
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.Group,
                    contentDescription = null,
                    tint = colors.textSecondary,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = buildString {
                        append("${reservation.adults} adult${if (reservation.adults > 1) "s" else ""}")
                        if (reservation.kids > 0) append(", ${reservation.kids} child${if (reservation.kids > 1) "ren" else ""}")
                        if (reservation.babies > 0) append(", ${reservation.babies} infant${if (reservation.babies > 1) "s" else ""}")
                    },
                    fontSize = 14.sp,
                    color = colors.textPrimary,
                    fontWeight = FontWeight.Medium
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            HorizontalDivider(color = colors.divider)

            Spacer(modifier = Modifier.height(12.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF8E1)),
                shape = RoundedCornerShape(8.dp)
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.CreditCard,
                        contentDescription = null,
                        tint = Color(0xFFFF9800),
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Column {
                        Text(
                            text = "Payment pending",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium,
                            color = Color(0xFFE65100)
                        )
                        Text(
                            text = "TODO: Integrate payment gateway here",
                            fontSize = 11.sp,
                            color = Color(0xFFFF9800)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            HorizontalDivider(color = colors.divider)

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "Total",
                        fontSize = 12.sp,
                        color = colors.textSecondary
                    )
                    Text(
                        text = "${reservation.price.toInt()}€",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = colors.primary
                    )
                }

                Button(
                    onClick = onCancelClick,
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE53935)),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        text = "Cancel",
                        color = Color.White
                    )
                }
            }
        }
    }
}

