package com.example.projetairbnb.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.projetairbnb.models.Apartment
import com.example.projetairbnb.ui.components.bars.ApartmentTopBar
import com.example.projetairbnb.ui.components.elements.ApartmentCarousel
import com.example.projetairbnb.ui.viewModels.ApartmentViewModel

@Composable
fun PropertyScreen(id: Int = 0, viewModel: ApartmentViewModel) {
    val apartment = viewModel.apartments.find { it.id == id }
    Surface(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.padding(15.dp)) {
            if (apartment != null) {
                ApartmentTopBar(
                    onBackClick = { /* TODO */ },
                    showFavourite = true,
                    isFavorited = false
                )
                ApartmentCarousel(apartment = apartment)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center
                ) {

                    Text(
                        text = apartment.title,
                        modifier = Modifier.padding(5.dp),
                        fontWeight = FontWeight.Bold,
                        fontSize = 35.sp
                    )
                }
                Text(text = apartment.description)
            } else {
                Text(text = "Apartment not found")
            }
        }
    }

}




@Preview
@Composable
fun PropertyScreenPreview() {
    val apartment = Apartment(
        id = 1,
        title = "Beautiful Apartment",
        description = "This is a beautiful apartment located in the heart of the city.",
        price = 150.0f,
        rating = 4.5f,
        city = "Sample City",
        address = "123 Sample Street",
        images = listOf()
    )
    Surface {
        Column(modifier = Modifier.padding(15.dp)) {
            ApartmentTopBar(
                onBackClick = { /* TODO */ },
                showFavourite = true,
                isFavorited = false
            )
            ApartmentCarousel(apartment = apartment)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {

                Text(
                    text = apartment.title,
                    modifier = Modifier.padding(5.dp),
                    fontWeight = FontWeight.Bold,
                    fontSize = 35.sp
                )
            }
            Text(text = apartment.description)
        }
    }
}


@Preview
@Composable
fun PropertyNotFoundScreenPreview() {
    Surface {
        Column(modifier = Modifier.padding(15.dp)) {
            Text(text = "Apartment not found")
        }
    }
}
