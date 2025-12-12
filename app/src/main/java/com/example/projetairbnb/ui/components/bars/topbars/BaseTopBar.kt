package com.example.projetairbnb.ui.components.bars.topbars

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun BaseTopBar(
    title: String = "",
    showBackButton: Boolean = false,
    onBackClick: () -> Unit,
    onSettingClick: () -> Unit = {},
    showSettingButton: Boolean = false,
) {
    Surface {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(64.dp)
                .statusBarsPadding(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Le back button
            Row(verticalAlignment = Alignment.CenterVertically) {
                if (showBackButton) {
                    IconButton(onBackClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Retour"
                        )
                    }
                } else {
                    Spacer(modifier = Modifier.width(20.dp))
                }


                Text(title, fontSize = 28.sp, fontWeight = FontWeight.Bold)
            }
            if (showSettingButton) {

                IconButton(onSettingClick) {
                    Icon(imageVector = Icons.Default.MoreVert, contentDescription = "Settings")

                }
            } else {
                Spacer(modifier = Modifier.width(48.dp))
            }

        }
    }
}


@Preview
@Composable
fun TopBarPreview() {
    BaseTopBar(
        "Just Do It !",
        showBackButton = true,
        onBackClick = {},
        onSettingClick = {}
    )
}