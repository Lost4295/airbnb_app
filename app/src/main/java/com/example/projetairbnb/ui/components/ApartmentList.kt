package com.example.projetairbnb.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.projetairbnb.bdd.entity.ApartmentEntity
import com.example.projetairbnb.ui.components.elements.ApartmentBox
import com.example.projetairbnb.ui.theme.AirbnbTheme
import com.example.projetairbnb.ui.viewModels.ImageViewModel

@Composable
fun ApartmentList(
    title: String = "Explore",
    apartments: List<ApartmentEntity> = listOf(),
    onCLick: (Int) -> Unit,
    imageViewModel: ImageViewModel
) {
    val colors = AirbnbTheme.colors

    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        // Header
        Text(
            text = title,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = colors.textPrimary,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)
        )

        if (apartments.isNotEmpty()) {
            LazyColumn(
                contentPadding = PaddingValues(horizontal = 8.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(apartments) { apartment ->
                    Box(
                        modifier = Modifier.fillMaxWidth(),
                        contentAlignment = Alignment.Center
                    ) {
                        ApartmentBox(
                            apartment = apartment,
                            onClick = { onCLick(apartment.id.toInt()) },
                            imageService = imageViewModel
                        )
                    }
                }
            }
        } else {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(32.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "🔍",
                        fontSize = 48.sp
                    )
                    Text(
                        text = "No apartments found",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Medium,
                        color = colors.textPrimary,
                        modifier = Modifier.padding(top = 16.dp)
                    )
                    Text(
                        text = "Try adjusting your search",
                        fontSize = 14.sp,
                        color = colors.textSecondary,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }
            }
        }
    }
}

@Preview
@Composable
fun ApartmentListEmptyPreview() {
    ApartmentList(title = "No results", onCLick = { },imageViewModel = viewModel())
}

@Preview
@Composable
fun ApartmentListPreview() {
    ApartmentList(
        title = "Explore Paris",
        onCLick = { },
        apartments = listOf(
            ApartmentEntity(
                id = 1,
                title = "Beautiful apartment in the city center",
                description = "A lovely apartment located in the heart of the city.",
                price = 150.00f,
                rating = 4.85f,
                city = "Paris",
                address = "123 Main St, Paris",
                images = listOf(),
                createdAt = 456236,
                host = "ijuhyg"
            ),
            ApartmentEntity(
                id = 2,
                title = "Cozy studio near the beach",
                description = "A small but comfortable studio.",
                price = 90.00f,
                rating = 4.50f,
                city = "Nice",
                address = "456 Beach Rd, Nice",
                images = listOf(),
                createdAt = 456236,
                host = "qwerty"
            )
        ),
        imageViewModel = viewModel()
    )
}
