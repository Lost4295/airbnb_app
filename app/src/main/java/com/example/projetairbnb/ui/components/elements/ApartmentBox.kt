package com.example.projetairbnb.ui.components.elements

import androidx.compose.foundation.Image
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.projetairbnb.bdd.entity.ApartmentEntity
import com.example.projetairbnb.ui.theme.AirbnbDarkGray
import com.example.projetairbnb.ui.theme.AirbnbGold
import com.example.projetairbnb.ui.theme.AirbnbLightGray
import com.example.projetairbnb.ui.theme.AirbnbMediumGray
import com.example.projetairbnb.ui.theme.AirbnbWhite

@Composable
fun ApartmentBox(
    apartment: ApartmentEntity = ApartmentEntity(
        id = 0,
        title = "Beautiful apartment in the city center",
        description = "Description",
        price = 120.00f,
        rating = 4.98f,
        city = "Paris",
        address = "Address",
        images = emptyList(),
        createdAt = 98564124654
    ),
    onClick: () -> Unit = {}
) {
    val context = LocalContext.current

    Card(
        modifier = Modifier
            .width(280.dp)
            .padding(8.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = AirbnbWhite),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        onClick = onClick
    ) {
        Column {
            // Image container
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
                    .clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp))
                    .background(AirbnbLightGray)
            ) {
                if (apartment.images.isNotEmpty()) {
                    val imageName = apartment.images.first()
                    val resId = remember(imageName) {
                        context.resources.getIdentifier(
                            imageName,
                            "drawable",
                            context.packageName
                        )
                    }

                    if (resId != 0) {
                        Image(
                            painter = painterResource(id = resId),
                            contentDescription = apartment.title,
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )
                    } else {
                        PlaceholderImage()
                    }
                } else {
                    PlaceholderImage()
                }
            }

            // Content
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp)
            ) {
                // Title and Rating row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = apartment.city,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = AirbnbDarkGray,
                        modifier = Modifier.weight(1f)
                    )
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.Star,
                            contentDescription = "Rating",
                            modifier = Modifier.size(14.dp),
                            tint = AirbnbGold
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = String.format("%.2f", apartment.rating),
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium,
                            color = AirbnbDarkGray
                        )
                    }
                }

                Spacer(modifier = Modifier.height(4.dp))

                // Apartment title
                Text(
                    text = apartment.title,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Normal,
                    color = AirbnbMediumGray,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Price
                Row(verticalAlignment = Alignment.Bottom) {
                    Text(
                        text = "${apartment.price.toInt()}€",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = AirbnbDarkGray
                    )
                    Text(
                        text = " / night",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Normal,
                        color = AirbnbMediumGray
                    )
                }
            }
        }
    }
}

@Composable
private fun PlaceholderImage() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(AirbnbLightGray),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "🏠",
            fontSize = 48.sp
        )
    }
}

@Preview
@Composable
fun ApartmentBoxPreview() {
    ApartmentBox()
}