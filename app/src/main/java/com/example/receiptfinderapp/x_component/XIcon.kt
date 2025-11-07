package com.example.receiptfinderapp.x_component

import androidx.annotation.DrawableRes
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import com.example.receiptfinderapp.ui.theme.eventPrimary

@Composable
internal fun XIcon(
    icon: Any,
    tint: Color = eventPrimary,
    modifier: Modifier = Modifier,
    @DrawableRes error: Int? = null,
    contentScale: ContentScale = ContentScale.Fit,
) {
    when (icon) {
        is ImageVector -> {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = tint,
                modifier = modifier,

                )
        }

        is String -> XImageNetwork(
            modifier = modifier,
            url = icon,
            error = error,
            contentScale = contentScale
        )

        is Int -> {
            Icon(
                painter = painterResource(id = icon),
                contentDescription = null,
                tint = tint,
                modifier = modifier,
            )
        }

        else -> throw IllegalArgumentException("Icon not support")
    }
}