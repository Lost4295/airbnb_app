package com.example.projetairbnb.ui.components.bars

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.graphics.Color
import com.example.projetairbnb.bdd.entity.ApartmentEntity
import com.example.projetairbnb.ui.theme.AirbnbTheme

@Composable
fun ApartmentBottomBar(
    apartment: ApartmentEntity,
    onBookClick: () -> Unit = {}
) {
    val colors = AirbnbTheme.colors

    // Keep the bottom bar white even in dark mode for better visibility
    Surface(
        color = Color.White,
        shadowElevation = 8.dp
    ) {
        Column {
            HorizontalDivider(
                thickness = 1.dp,
                color = Color.LightGray
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Price section - always dark text on white background
                Column {
                    Row(
                        verticalAlignment = Alignment.Bottom
                    ) {
                        Text(
                            text = "${apartment.price.toInt()}€",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF484848) // Dark gray for visibility on white
                        )
                        Text(
                            text = " / night",
                            fontSize = 14.sp,
                            color = Color(0xFF767676) // Medium gray
                        )
                    }
                    Text(
                        text = "Total before taxes",
                        fontSize = 12.sp,
                        color = Color(0xFF767676), // Medium gray
                        textDecoration = TextDecoration.Underline
                    )
                }

                // Reserve button
                Button(
                    onClick = onBookClick,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = colors.primary
                    ),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.height(48.dp)
                ) {
                    Text(
                        text = "Reserve",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color.White,
                        modifier = Modifier.padding(horizontal = 16.dp)
                    )
                }
            }
        }
    }
}

@Preview
@Composable
fun ApartmentBottomBarPreview() {
    val apartment = ApartmentEntity(
        id = 1,
        title = "Cozy Apartment",
        description = "A nice and cozy apartment in the city center.",
        price = 150.0f,
        rating = 4.5f,
        city = "Paris",
        address = "123 Main St",
        images = listOf(),
        createdAt = 1625155200000L,
        host = "host123"
    )
    ApartmentBottomBar(apartment)
}