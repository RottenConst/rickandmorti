package org.example.rickandmorti.presentation.screens.elements

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun EpisodeHeroCollage(
    images: List<String>,
) {
    Column(
        modifier = Modifier.fillMaxSize()
    ) {

        Row(
            modifier = Modifier.weight(1f)
        ) {

            EpisodePreviewImage(
                imageUrl = images.getOrNull(0),
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
            )

            Spacer(
                Modifier.width(1.dp)
            )

            EpisodePreviewImage(
                imageUrl = images.getOrNull(1),
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
            )
        }

        Spacer(
            Modifier.height(1.dp)
        )

        Row(
            modifier = Modifier.weight(1f)
        ) {

            EpisodePreviewImage(
                imageUrl = images.getOrNull(2),
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
            )

            Spacer(
                Modifier.width(1.dp)
            )

            EpisodePreviewImage(
                imageUrl = images.getOrNull(3),
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
            )
        }
    }
}