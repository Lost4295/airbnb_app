package com.example.projetairbnb.ui.components.bars

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.projetairbnb.R

@Composable
fun ApartmentTopBar(onBackClick: () -> Unit, isFavorited: Boolean, showFavourite: Boolean) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Surface(
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                BackButton(onBackClick = onBackClick)
                if (showFavourite) {
                    FavouriteButton(isFavorited = isFavorited)
                }

            }
        }
    }
}

@Composable
fun BackButton(onBackClick: () -> Unit) {
    Image(
        painterResource(R.drawable.baseline_arrow_back_24),
        contentDescription = null,
        modifier = Modifier.clickable { onBackClick() }
    )
}

@Composable
fun FavouriteButton(isFavorited: Boolean) {
    if (isFavorited) {
        Image(
            painterResource(R.drawable.baseline_favorite_24),
            contentDescription = null
        )
    } else {
        Image(
            painterResource(R.drawable.baseline_favorite_border_24),
            contentDescription = null,
        )
    }
}

@Preview
@Composable
fun ApartmentTopBarPreview() {
    ApartmentTopBar(onBackClick = {}, isFavorited = false, showFavourite = true)
}

@Preview
@Composable
fun ApartmentTopBarPreviewAsFavourite() {
    ApartmentTopBar(onBackClick = {}, isFavorited = true, showFavourite = true)
}
