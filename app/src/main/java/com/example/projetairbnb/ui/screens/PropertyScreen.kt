package com.example.projetairbnb.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.projetairbnb.models.Apartment
import com.example.projetairbnb.ui.components.bars.ApartmentTopBar
import com.example.projetairbnb.ui.components.elements.ApartmentCarousel
import com.example.projetairbnb.ui.viewModels.ApartmentViewModel
import com.example.projetairbnb.R
import com.example.projetairbnb.ui.components.bars.ApartmentBottomBar

@Composable
fun PropertyScreen(id: Int = 0, viewModel: ApartmentViewModel, onBackClick:()->Unit={}, onClick: ()->Unit={}) {
    val apartment = viewModel.apartments.find { it.id == id }
    Surface(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.padding(15.dp)) {
            if (apartment != null) {
                ApartmentTopBar(
                    onBackClick = onBackClick,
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
                HorizontalDivider(thickness = 2.dp)


                Text(text = apartment.description)
                HorizontalDivider(thickness = 2.dp)

                Button(onClick = onClick) {
                    Text(text = "Acheter")
                }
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
        Scaffold(
            topBar = {
                ApartmentTopBar(
                    onBackClick = { /* TODO */ },
                    showFavourite = true,
                    isFavorited = false
                )
            },
            bottomBar = { ApartmentBottomBar(apartment) },
            modifier = Modifier.fillMaxSize()
        ) { paddingValues ->
            Column(
                modifier = Modifier
                    .padding(paddingValues)
            ) {
                // ... Rest of the content
                // Benefits: If you make the content scrollable and
                // the `bottomBar` composable remain on top of the content
                Spacer(modifier = Modifier.height(15.dp))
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
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Text(
                        text = "Apartment Description",
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp
                    )
                }
                HorizontalDivider(thickness = 2.dp)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(shape = RoundedCornerShape(25.dp), modifier = Modifier.padding(20.dp)) {
                        Image(
                            modifier = Modifier
                                .width(50.dp)
                                .height(50.dp),
                            painter = painterResource(id = R.drawable.ic_launcher_background),
                            contentDescription = "person Image"
                        )
                    }
                    Text(
                        text = "Firstname lastname:",
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp
                    )

                }
                HorizontalDivider(thickness = 2.dp)
                Text(text = apartment.description)

            }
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
