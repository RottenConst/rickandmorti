package org.example.rickandmorti.presentation.screens.elements

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage

@Composable
fun PortalAvatar(
    imageUrl: String,
    modifier: Modifier = Modifier,
    size: Dp
) {
    Box(
        modifier = modifier.size(size).padding(top = 16.dp),
        contentAlignment = Alignment.Center
    ) {

        PortalIndicator(
            modifier = Modifier.fillMaxSize(),
            isAnimated = false
        )

        AsyncImage(
            model = imageUrl,
            contentDescription = null,
            modifier = Modifier
                .size(size * 0.78f)
                .clip(CircleShape),
            contentScale = ContentScale.Crop
        )
    }
}