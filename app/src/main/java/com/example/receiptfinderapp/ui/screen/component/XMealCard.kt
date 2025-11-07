package com.example.receiptfinderapp.ui.screen.component

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.receiptfinderapp.data.model.MealsModel
import com.example.receiptfinderapp.x_component.XIcon
import com.example.receiptfinderapp.x_component.XPadding
import com.example.receiptfinderapp.x_component.XText

@Composable
fun XMealCard(
    model: MealsModel,
    onClick: () -> Unit = {}
) {
    Box(
        modifier = Modifier
            .padding(XPadding.medium)
            .clickable {
                onClick()
            },
        contentAlignment = Alignment.BottomCenter
    ) {
        XIcon(
            model.mealThumb
                ?: "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRrgh6Xx8CBnZM8NPOmIEOwqV_KK6PnE1pluA&s",
            modifier = Modifier
                .fillMaxWidth()
                .clip(shape = RoundedCornerShape(15.dp)),
            contentScale = ContentScale.Fit
        )
        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(bottomEnd = 15.dp, bottomStart = 15.dp))
                .background(color = Color.LightGray)
                .fillMaxWidth()
                .padding(XPadding.medium)
        ) { XText("${model.meal}", color = Color.Black, fontWeight = FontWeight.W600) }
    }
}