package com.example.projetairbnb.ui.components.elements

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.carousel.HorizontalUncontainedCarousel
import androidx.compose.material3.carousel.rememberCarouselState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.projetairbnb.R
import com.example.projetairbnb.bdd.entity.ApartmentEntity


data class CarouselItem(
    val id: Int,
    val imageResId: Int,
    val contentDescription: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ApartmentCarousel(apartment: ApartmentEntity) {


    val items = remember {
        listOf(
            CarouselItem(0, R.drawable.access_hand_key_icon, "cupcake"),
            CarouselItem(1, R.drawable.profile_boy_icon, "donut"),
            CarouselItem(2, R.drawable.baseline_favorite_24, "eclair"),
            CarouselItem(3, R.drawable.baseline_favorite_border_24, "froyo"),
            CarouselItem(4, R.drawable.ic_launcher_background, "gingerbread"),
        )
    }
    Surface {

        HorizontalUncontainedCarousel(
            state = rememberCarouselState { items.count() },
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentHeight()
                .padding(top = 16.dp, bottom = 16.dp),
            itemWidth = 186.dp,
            itemSpacing = 8.dp,
            contentPadding = PaddingValues(horizontal = 16.dp)
        ) { i ->
            val item = items[i]
            Image(
                modifier = Modifier
                    .height(205.dp)
                    .maskClip(MaterialTheme.shapes.extraLarge),
                painter = painterResource(id = item.imageResId),
                contentDescription = item.contentDescription,
                contentScale = ContentScale.Crop
            )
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
        createdAt = 0,
        images = listOf()
    )
    ApartmentCarousel(apartment = apartment)
}

