package org.example.rickandmorti.presentation.screens.elements

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import coil3.compose.AsyncImage
import coil3.compose.LocalPlatformContext
import coil3.request.ImageRequest
import coil3.request.crossfade

@Composable
fun EpisodePreviewImage(
    imageUrl: String?,
    modifier: Modifier = Modifier
) {

    AsyncImage(
        model = ImageRequest.Builder(
            LocalPlatformContext.current
        )
            .data(imageUrl)
            .crossfade(true)
            .build(),
        contentDescription = null,
        modifier = modifier,
        contentScale = ContentScale.Crop
    )
}