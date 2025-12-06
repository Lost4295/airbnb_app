package com.example.projetairbnb.ui.components.bars.topbars

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.projetairbnb.ui.theme.AirbnbTheme
import com.example.projetairbnb.ui.theme.AirbnbTheme.colors

@Composable
fun ApartmentTopBar(
    onBackClick: () -> Unit,
    isFavorited: Boolean,
    showFavourite: Boolean,
    onClickFavourite: () -> Unit = {},
    onShareClick: () -> Unit = {}
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Back button
        CircleIconButton(
            onClick = onBackClick,
            backgroundColor = colors.card,
            iconColor = colors.iconDefault
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Back",
                tint = colors.iconDefault,
                modifier = Modifier.size(20.dp)
            )
        }

        // Right side buttons
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // Share button
            CircleIconButton(
                onClick = onShareClick,
                backgroundColor = colors.card,
                iconColor = colors.iconDefault
            ) {
                Icon(
                    imageVector = Icons.Default.Share,
                    contentDescription = "Share",
                    tint = colors.iconDefault,
                    modifier = Modifier.size(20.dp)
                )
            }

            // Favorite button
            if (showFavourite) {
                CircleIconButton(
                    onClick = onClickFavourite,
                    backgroundColor = colors.card,
                    iconColor = if (isFavorited) colors.primary else colors.iconDefault
                ) {
                    Icon(
                        imageVector = if (isFavorited) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                        contentDescription = if (isFavorited) "Remove from favorites" else "Add to favorites",
                        tint = if (isFavorited) colors.primary else colors.iconDefault,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun CircleIconButton(
    onClick: () -> Unit,
    backgroundColor: Color,
    iconColor: Color,
    content: @Composable () -> Unit
) {
    Box(
        modifier = Modifier
            .size(36.dp)
            .shadow(2.dp, CircleShape)
            .clip(CircleShape)
            .background(backgroundColor)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        content()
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
