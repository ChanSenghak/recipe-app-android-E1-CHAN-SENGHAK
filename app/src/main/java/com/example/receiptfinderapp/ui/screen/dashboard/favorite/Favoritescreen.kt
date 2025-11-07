package com.example.receiptfinderapp.ui.screen.dashboard.favorite

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.receiptfinderapp.ui.screen.component.XMealCard
import com.example.receiptfinderapp.ui.theme.eventPrimary
import com.example.receiptfinderapp.x_component.XIcon
import com.example.receiptfinderapp.x_component.XPadding
import com.example.receiptfinderapp.x_component.XText

@Composable
fun FavoriteScreen() {
    Scaffold(
        topBar = {
            Column(
                modifier = Modifier
                    .statusBarsPadding()
                    .padding(
                        horizontal = XPadding.extraLarge,
                        vertical = XPadding.extraLarge,
                    )
            ) {
                XText(
                    "Favourite",
                    color = Color.Black,
                    fontWeight = FontWeight.SemiBold
                )


            }
        }
    ) {
        LazyVerticalGrid(
            modifier = Modifier
                .padding(it),
            columns = GridCells.Fixed(2),

            ) {
            item(span = { GridItemSpan(2) }) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    XIcon(Icons.Default.Favorite)
                    XText("No favorite meal yet", fontWeight = FontWeight.SemiBold)
                    XText(
                        "Start explore and save your favourite meals here",
                        fontWeight = FontWeight.W400,
                        color = Color.DarkGray
                    )
                }
            }
            items(10) {
//                XMealCard()
            }
        }
    }
}