package com.example.projetairbnb.ui.components.elements

import com.example.projetairbnb.service.RetrofitInstance
import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.example.projetairbnb.bdd.entity.ApartmentEntity
import com.example.projetairbnb.ui.theme.AirbnbTheme
import com.example.projetairbnb.ui.viewModels.ImageViewModel

@Composable
fun ApartmentCarousel(apartment: ApartmentEntity, imageService: ImageViewModel) {
    val colors = AirbnbTheme.colors
    // Get image resource IDs from apartment images list
    val imageResIds = remember(apartment.images) {
        apartment.images.mapNotNull { imageName ->
            val resId = imageService.ifImageExists(imageName)
            Log.d("ApartmentCarousel", "Image name: $imageName, Res ID: $resId")
            if (resId) true else null
        }
    }

    // If no valid images, show placeholder
    val hasImages = imageResIds.isNotEmpty()
    Log.d("ApartmentCarousel", "Apartment has images : ${hasImages}, Image Res IDs: $imageResIds")
    val pageCount = if (hasImages) imageResIds.size else 1

    val pagerState = rememberPagerState(pageCount = { pageCount })

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(280.dp)
            .clip(RoundedCornerShape(16.dp))
    ) {
        HorizontalPager(
            state = pagerState,
            modifier = Modifier.fillMaxSize()
        ) { page ->
            if (hasImages) {
                AsyncImage(
                    model = "${RetrofitInstance.BASE_URL}images/${apartment.images[page]}",
                    contentDescription = "${apartment.title} - Image ${page + 1}",
                    modifier = Modifier.fillMaxSize()
                )
            } else {
                // Placeholder when no images
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(colors.divider),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "🏠",
                        fontSize = 64.sp
                    )
                }
            }
        }

        // Page indicator dots
        if (pageCount > 1) {
            Row(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                repeat(pageCount) { index ->
                    Box(
                        modifier = Modifier
                            .size(if (pagerState.currentPage == index) 8.dp else 6.dp)
                            .clip(CircleShape)
                            .background(
                                if (pagerState.currentPage == index) Color.White
                                else Color.White.copy(alpha = 0.5f)
                            )
                    )
                }
            }
        }

        // Image counter badge
        if (pageCount > 1) {
            Box(
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(16.dp)
                    .background(
                        color = Color.Black.copy(alpha = 0.7f),
                        shape = RoundedCornerShape(4.dp)
                    )
                    .padding(horizontal = 8.dp, vertical = 4.dp)
            ) {
                Text(
                    text = "${pagerState.currentPage + 1} / $pageCount",
                    color = Color.White,
                    fontSize = 12.sp
                )
            }
        }
    }
}

@Preview
@Composable
fun ApartmentCarouselPreview() {
    val apartment = ApartmentEntity(
        id = 1,
        title = "Sample Apartment",
        description = "This is a sample description for the apartment.",
        price = 150.0f,
        rating = 4.5f,
        city = "Sample City",
        address = "123 Sample Street",
        images = listOf("terasseappartparis"),
        createdAt = 0,
        host = "host123"
    )
    val colors = AirbnbTheme.colors
    // Get image resource IDs from apartment images list
    val imageResIds = remember(apartment.images) {
        apartment.images.mapNotNull {
            val resId = false // no image service in preview
            if (resId) true else null
        }
    }

    // If no valid images, show placeholder
    val hasImages = imageResIds.isNotEmpty()
    val pageCount = if (hasImages) imageResIds.size else 1

    val pagerState = rememberPagerState(pageCount = { pageCount })

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(280.dp)
            .clip(RoundedCornerShape(16.dp))
    ) {
        HorizontalPager(
            state = pagerState,
            modifier = Modifier.fillMaxSize()
        ) { page ->
            if (hasImages) {
                AsyncImage(
                    model = "${RetrofitInstance.BASE_URL}/images/${imageResIds[page]}",
                    contentDescription = "${apartment.title} - Image ${page + 1}",
                )
            } else {
                // Placeholder when no images
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(colors.divider),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "🏠",
                        fontSize = 64.sp
                    )
                }
            }
        }

        // Page indicator dots
        if (pageCount > 1) {
            Row(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                repeat(pageCount) { index ->
                    Box(
                        modifier = Modifier
                            .size(if (pagerState.currentPage == index) 8.dp else 6.dp)
                            .clip(CircleShape)
                            .background(
                                if (pagerState.currentPage == index) Color.White
                                else Color.White.copy(alpha = 0.5f)
                            )
                    )
                }
            }
        }

        // Image counter badge
        if (pageCount > 1) {
            Box(
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(16.dp)
                    .background(
                        color = Color.Black.copy(alpha = 0.7f),
                        shape = RoundedCornerShape(4.dp)
                    )
                    .padding(horizontal = 8.dp, vertical = 4.dp)
            ) {
                Text(
                    text = "${pagerState.currentPage + 1} / $pageCount",
                    color = Color.White,
                    fontSize = 12.sp
                )
            }
        }
    }
}
