package com.example.projetairbnb.ui.screens

import AppDatabase
import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.projetairbnb.bdd.entity.ApartmentEntity
import com.example.projetairbnb.ui.components.bars.ApartmentBottomBar
import com.example.projetairbnb.ui.components.bars.ApartmentTopBar
import com.example.projetairbnb.ui.components.elements.ApartmentCarousel
import com.example.projetairbnb.ui.theme.AirbnbDarkGray
import com.example.projetairbnb.ui.theme.AirbnbGold
import com.example.projetairbnb.ui.theme.AirbnbLightGray
import com.example.projetairbnb.ui.theme.AirbnbMediumGray
import com.example.projetairbnb.ui.theme.AirbnbWhite
import com.example.projetairbnb.ui.viewModels.ApartmentViewModel

@SuppressLint("DefaultLocale")
@Composable
fun PropertyScreen(
    id: Int = 0,
    viewModel: ApartmentViewModel,
    db: AppDatabase,
    onBackClick: () -> Unit = {}
) {
    val apartment = viewModel.apartments.find { it.id.toInt() == id }
    var isFavorited by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            Surface(color = AirbnbWhite) {
                if (apartment != null) {
                    ApartmentTopBar(
                        onBackClick = onBackClick,
                        showFavourite = true,
                        isFavorited = isFavorited,
                        onClickFavourite = { isFavorited = !isFavorited }
                    )
                }
            }
        },
        bottomBar = {
            if (apartment != null) {
                ApartmentBottomBar(
                    apartment = apartment,
                    onBookClick = { /* TODO: Navigate to booking */ }
                )
            }
        },
        containerColor = AirbnbWhite
    ) { paddingValues ->
        if (apartment != null) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .verticalScroll(rememberScrollState())
            ) {
                Box(modifier = Modifier.padding(horizontal = 16.dp)) {
                    ApartmentCarousel(apartment = apartment)
                }

                Spacer(modifier = Modifier.height(16.dp))

                Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                    Text(
                        text = apartment.title,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = AirbnbDarkGray
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.LocationOn,
                            contentDescription = "Location",
                            tint = AirbnbMediumGray,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = "${apartment.address}, ${apartment.city}",
                            fontSize = 14.sp,
                            color = AirbnbMediumGray,
                            modifier = Modifier.padding(start = 4.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Star,
                            contentDescription = "Rating",
                            tint = AirbnbGold,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = String.format("%.2f", apartment.rating),
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium,
                            color = AirbnbDarkGray,
                            modifier = Modifier.padding(start = 4.dp)
                        )
                        Text(
                            text = " · Superhost",
                            fontSize = 14.sp,
                            color = AirbnbMediumGray
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))
                HorizontalDivider(thickness = 1.dp, color = AirbnbLightGray)
                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .clip(CircleShape)
                            .background(AirbnbLightGray),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = "👤", fontSize = 24.sp)
                    }

                    Column(modifier = Modifier.padding(start = 12.dp)) {
                        Text(
                            text = "Hosted by John",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = AirbnbDarkGray
                        )
                        Text(
                            text = "Superhost · 2 years hosting",
                            fontSize = 14.sp,
                            color = AirbnbMediumGray
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))
                HorizontalDivider(thickness = 1.dp, color = AirbnbLightGray)
                Spacer(modifier = Modifier.height(16.dp))

                Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                    Text(
                        text = "About this place",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = AirbnbDarkGray
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = apartment.description,
                        fontSize = 14.sp,
                        color = AirbnbMediumGray,
                        lineHeight = 22.sp
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))
                HorizontalDivider(thickness = 1.dp, color = AirbnbLightGray)
                Spacer(modifier = Modifier.height(16.dp))

                Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                    Text(
                        text = "What this place offers",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = AirbnbDarkGray
                    )
                    Spacer(modifier = Modifier.height(12.dp))

                    AmenityItem(emoji = "📶", text = "Wifi")
                    AmenityItem(emoji = "🅿️", text = "Free parking")
                    AmenityItem(emoji = "❄️", text = "Air conditioning")
                    AmenityItem(emoji = "🍳", text = "Kitchen")
                }

                Spacer(modifier = Modifier.height(24.dp))
            }
        } else {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(text = "🏠", fontSize = 48.sp)
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = "Apartment not found",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Medium,
                        color = AirbnbDarkGray
                    )
                }
            }
        }
    }
}

@Composable
private fun AmenityItem(emoji: String, text: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = emoji, fontSize = 20.sp)
        Text(
            text = text,
            fontSize = 14.sp,
            color = AirbnbDarkGray,
            modifier = Modifier.padding(start = 12.dp)
        )
    }
}
