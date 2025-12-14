package com.example.projetairbnb.ui.screens

import android.app.DatePickerDialog
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.projetairbnb.bdd.entity.ApartmentEntity
import com.example.projetairbnb.ui.theme.AirbnbTheme
import com.example.projetairbnb.ui.viewModels.ReservationViewModel
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun ReservationScreen(
    apartment: ApartmentEntity,
    reservationViewModel: ReservationViewModel,
    onBackClick: () -> Unit,
    onClick: () -> Unit,
    onReservationSuccess: () -> Unit,
    paddingValues: PaddingValues
) {
    val colors = AirbnbTheme.colors
    val context = LocalContext.current
    val dateFormat = SimpleDateFormat("MMM dd, yyyy", Locale.getDefault())

    // State
    var startDate by remember { mutableLongStateOf(System.currentTimeMillis()) }
    var endDate by remember { mutableLongStateOf(System.currentTimeMillis() + 86400000L) } // +1 day
    var adults by remember { mutableIntStateOf(1) }
    var kids by remember { mutableIntStateOf(0) }
    var babies by remember { mutableIntStateOf(0) }

    val isLoading by reservationViewModel.isLoading
    val error by reservationViewModel.error
    val reservationSuccess by reservationViewModel.reservationSuccess

    // Calculate nights and total price
    val nights = ((endDate - startDate) / 86400000L).coerceAtLeast(1)
    val totalPrice = apartment.price * nights

    // Handle success
    LaunchedEffect(reservationSuccess) {
        if (reservationSuccess) {
            reservationViewModel.resetSuccess()
            onReservationSuccess()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        // Header
        Text(
            text = "Book your stay",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = colors.textPrimary
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = apartment.title,
            fontSize = 16.sp,
            color = colors.textSecondary
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Date Selection
        Text(
            text = "Select dates",
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold,
            color = colors.textPrimary
        )

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Check-in Date
            DatePickerField(
                label = "Check-in",
                date = startDate,
                dateFormat = dateFormat,
                onDateSelected = { startDate = it },
                modifier = Modifier.weight(1f),
                colors = colors
            )

            // Check-out Date
            DatePickerField(
                label = "Check-out",
                date = endDate,
                dateFormat = dateFormat,
                onDateSelected = { endDate = it },
                modifier = Modifier.weight(1f),
                colors = colors
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Travelers Section
        Text(
            text = "Travelers",
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold,
            color = colors.textPrimary
        )

        Spacer(modifier = Modifier.height(12.dp))

        TravelerCounter(
            label = "Adults",
            subtitle = "Age 13+",
            count = adults,
            onCountChange = { adults = it.coerceAtLeast(1) },
            colors = colors
        )

        HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp), color = colors.divider)

        TravelerCounter(
            label = "Children",
            subtitle = "Age 2-12",
            count = kids,
            onCountChange = { kids = it.coerceAtLeast(0) },
            colors = colors
        )

        HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp), color = colors.divider)

        TravelerCounter(
            label = "Infants",
            subtitle = "Under 2",
            count = babies,
            onCountChange = { babies = it.coerceAtLeast(0) },
            colors = colors
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Price Summary
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = colors.surface),
            shape = RoundedCornerShape(12.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Price summary",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = colors.textPrimary
                )

                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "${apartment.price.toInt()}€ x $nights night${if (nights > 1) "s" else ""}",
                        color = colors.textSecondary
                    )
                    Text(
                        text = "${totalPrice.toInt()}€",
                        color = colors.textPrimary
                    )
                }

                HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp), color = colors.divider)

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "Total",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = colors.textPrimary
                    )
                    Text(
                        text = "${totalPrice.toInt()}€",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = colors.primary
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Error message
        error?.let { errorMessage ->
            Text(
                text = errorMessage,
                color = if (reservationSuccess) colors.success else colors.error,
                modifier = Modifier.padding(bottom = 8.dp)
            )
        }

        // Reserve Button
        Button(
            onClick = {
                reservationViewModel.verifyAndSetDraft(
                    apartmentId = apartment.id,
                    startDate = startDate,
                    endDate = endDate,
                    userId = 1, // TODO: Get actual user ID
                    adults = adults,
                    kids = kids,
                    babies = babies,
                    price = totalPrice,
                    onSuccess = {
                         onClick() // Navigate to payment
                    },
                    onError = { errorMessage ->
                        reservationViewModel.setError(errorMessage)
                    }
                )
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            colors = ButtonDefaults.buttonColors(containerColor = colors.primary),
            shape = RoundedCornerShape(12.dp),
            enabled = !isLoading
        ) {
            if (isLoading) {
                CircularProgressIndicator(
                    color = Color.White,
                    modifier = Modifier.size(24.dp)
                )
            } else {
                Text(
                    text = "Confirm Reservation",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.White
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Cancel Button
        OutlinedButton(
            onClick = onBackClick,
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text(
                text = "Cancel",
                color = colors.textPrimary
            )
        }
    }
}

@Composable
private fun DatePickerField(
    label: String,
    date: Long,
    dateFormat: SimpleDateFormat,
    onDateSelected: (Long) -> Unit,
    modifier: Modifier = Modifier,
    colors: com.example.projetairbnb.ui.theme.AirbnbColors
) {
    val context = LocalContext.current
    val calendar = Calendar.getInstance().apply { timeInMillis = date }

    Column(modifier = modifier) {
        Text(
            text = label,
            fontSize = 14.sp,
            color = colors.textSecondary
        )
        Spacer(modifier = Modifier.height(4.dp))
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .clickable {
                    DatePickerDialog(
                        context,
                        { _, year, month, day ->
                            calendar.set(year, month, day)
                            onDateSelected(calendar.timeInMillis)
                        },
                        calendar.get(Calendar.YEAR),
                        calendar.get(Calendar.MONTH),
                        calendar.get(Calendar.DAY_OF_MONTH)
                    ).show()
                },
            shape = RoundedCornerShape(8.dp),
            color = colors.surface,
            border = ButtonDefaults.outlinedButtonBorder(true)
        ) {
            Row(
                modifier = Modifier.padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.DateRange,
                    contentDescription = null,
                    tint = colors.textSecondary,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = dateFormat.format(Date(date)),
                    color = colors.textPrimary
                )
            }
        }
    }
}

@Composable
private fun TravelerCounter(
    label: String,
    subtitle: String,
    count: Int,
    onCountChange: (Int) -> Unit,
    colors: com.example.projetairbnb.ui.theme.AirbnbColors
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            Text(
                text = label,
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                color = colors.textPrimary
            )
            Text(
                text = subtitle,
                fontSize = 14.sp,
                color = colors.textSecondary
            )
        }

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            IconButton(
                onClick = { onCountChange(count - 1) },
                enabled = count > 0
            ) {
                Icon(
                    imageVector = Icons.Default.Remove,
                    contentDescription = "Decrease",
                    tint = if (count > 0) colors.textPrimary else colors.textSecondary
                )
            }

            Text(
                text = count.toString(),
                fontSize = 18.sp,
                fontWeight = FontWeight.Medium,
                color = colors.textPrimary
            )

            IconButton(onClick = { onCountChange(count + 1) }) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Increase",
                    tint = colors.textPrimary
                )
            }
        }
    }
}
