package com.example.projetairbnb.ui.components.elements

import android.annotation.SuppressLint
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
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
import com.example.projetairbnb.ui.theme.AirbnbTheme

@SuppressLint("DefaultLocale")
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
        createdAt = 98564124654,
        host = "jk"
    ),
    onClick: () -> Unit = {}
) {
    val context = LocalContext.current
    val colors = AirbnbTheme.colors

    Card(
        modifier = Modifier
            .width(280.dp)
            .padding(8.dp)
            .clickable(onClick = onClick), // FIX : clickable ici
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = colors.card),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column {
            // IMAGE
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
                    .clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp))
                    .background(colors.divider)
            ) {

                val imageRes = remember(apartment.images) {
                    apartment.images.firstOrNull()?.let { imageName ->
                        context.resources.getIdentifier(
                            imageName.split(".").firstOrNull() ?: imageName,
                            "drawable",
                            context.packageName
                        )
                    }
                }

                if (imageRes != null && imageRes != 0) {
                    Image(
                        painter = painterResource(id = imageRes),
                        contentDescription = apartment.title,
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                } else {
                    PlaceholderImage(colors.divider)
                }
            }

            // CONTENT
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = apartment.city,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = colors.textPrimary,
                        modifier = Modifier.weight(1f)
                    )

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.Star,
                            contentDescription = "Rating",
                            modifier = Modifier.size(14.dp),
                            tint = colors.gold
                        )

                        Spacer(modifier = Modifier.width(4.dp))

                        Text(
                            text = "%.2f".format(apartment.rating),
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium,
                            color = colors.textPrimary
                        )
                    }
                }

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = apartment.title,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Normal,
                    color = colors.textSecondary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(8.dp))

                Row(verticalAlignment = Alignment.Bottom) {
                    Text(
                        text = "${apartment.price.toInt()}€",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = colors.textPrimary
                    )
                    Text(
                        text = " / night",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Normal,
                        color = colors.textSecondary
                    )
                }
            }
        }
    }
}

@Composable
private fun PlaceholderImage(backgroundColor: Color) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundColor),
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
