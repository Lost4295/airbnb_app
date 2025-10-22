package com.example.projetairbnb.ui.components.bars

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.projetairbnb.R

@Composable
fun ApartmentTopBar(
    onBackClick: () -> Unit,
    isFavorited: Boolean,
    showFavourite: Boolean,
    onClickFavourite: () -> Unit = {}
) {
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
                    Surface (modifier = Modifier.clickable(
                        onClick = onClickFavourite
                    )) {
                        FavouriteButton(isFavorited = isFavorited)
                    }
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
        modifier = Modifier
            .size(50.dp)
            .clickable { onBackClick() }
    )
}

@Composable
fun FavouriteButton(isFavorited: Boolean) {

    if (isFavorited) {
        Image(
            painterResource(R.drawable.baseline_favorite_24),
            contentDescription = null,
            modifier = Modifier.size(50.dp)
        )
    } else {
        Image(
            painterResource(R.drawable.baseline_favorite_border_24),
            contentDescription = null,
            modifier = Modifier.size(50.dp)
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
