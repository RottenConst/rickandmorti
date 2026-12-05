package org.example.rickandmorti.presentation.screens.items

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import coil3.compose.LocalPlatformContext
import coil3.request.ImageRequest
import coil3.request.crossfade
import compose.icons.TablerIcons
import compose.icons.tablericons.Heart
import org.example.rickandmorti.domain.model.Episode

@Composable
fun ItemEpisode(
    episode: Episode,
    isFavorite: Boolean,
    onToggleFavorite: (Episode) -> Unit,
    onClick: () -> Unit,
    characters: List<String>,
    modifier: Modifier = Modifier
) {

    val seasonColor = remember(episode.episode) {
        seasonColor(episode.episode)
    }

    Card(
        modifier = modifier,
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF151C23)
        ),
        border = BorderStroke(
            1.dp,
            Color(0xFF2A333D)
        ),
        onClick = onClick
    ) {
        Column {

            TvScreen(characters, seasonColor)

            Column(
                modifier = Modifier.padding(12.dp)
            ) {

                Text(
                    text = episode.episode,
                    color = seasonColor,
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold
                )

                Spacer(Modifier.height(4.dp))

                Text(
                    text = episode.name,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    color = Color.White,
                    style = MaterialTheme.typography.titleMedium
                )

                Spacer(Modifier.height(4.dp))

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Text(
                        text = episode.air_date,
                        color = Color(0xFFB0BEC5),
                        style = MaterialTheme.typography.bodySmall
                    )

                    Spacer(Modifier.weight(1f))

                    IconButton(
                        onClick = { onToggleFavorite(episode) }
                    ) {

                        Icon(
                            imageVector = TablerIcons.Heart,
                            contentDescription = null,
                            tint = if (isFavorite)
                                seasonColor
                            else
                                Color(0xFF90A4AE)
                        )
                    }
                }
            }
        }
    }

    }

@Composable
private fun PreviewImage(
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
        contentScale = ContentScale.Crop,
    )
}

@Composable
fun EpisodeCollage(
    images: List<String>,
    modifier: Modifier = Modifier
) {

    Box(
        modifier = modifier
    ) {

        Column(
            modifier = Modifier.fillMaxSize()
        ) {

            Row(
                modifier = Modifier.weight(1f)
            ) {

                PreviewImage(
                    imageUrl = images.getOrNull(0),
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                )

                Spacer(
                    Modifier.width(1.dp)
                )

                PreviewImage(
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

                PreviewImage(
                    imageUrl = images.getOrNull(2),
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                )

                Spacer(
                    Modifier.width(1.dp)
                )

                PreviewImage(
                    imageUrl = images.getOrNull(3),
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                )
            }
        }
    }
}

@Composable
private fun TvScreen(
    characters: List<String>,
    seasonColor: Color
) {

    val avatarUrls = remember(characters) {
        characters.map { charUrl -> "https://rickandmortyapi.com/api/character/avatar/${charUrl.split("/").last()}.jpeg" }.take(4)
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(1.35f)
            .padding(12.dp)
            .clip(RoundedCornerShape(18.dp))
            .background(
                Color(0xFF0D1117)
            )
    ) {

        EpisodeCollage(avatarUrls)

        Box(
            modifier = Modifier
                .matchParentSize()
                .background(
                    Brush.verticalGradient(
                        listOf(
                            Color.Transparent,
                            Color.Black.copy(alpha = .45f)
                        )
                    )
                )
        )

        Box(
            modifier = Modifier
                .width(4.dp)
                .fillMaxHeight()
                .background(seasonColor)
                .align(Alignment.CenterStart)
        )

        Box(
            modifier = Modifier
                .size(10.dp)
                .background(
                    seasonColor,
                    CircleShape
                )
                .align(
                    Alignment.TopStart
                )
                .padding(8.dp)
        )

        CrtOverlay()
    }
}

@Composable
private fun CrtOverlay() {
    Canvas(
        modifier = Modifier.fillMaxSize()
    ) {
        val lineHeight = 4f
        var y = 0f
        while (y < size.height) {
            drawLine(
                color = Color.Black.copy(
                    alpha = 0.10f
                ),
                start = Offset(0f, y),
                end = Offset(size.width, y),
                strokeWidth = 1f
            )
            y += lineHeight
        }
    }
}

private fun seasonColor(
    episodeCode: String
): Color {
    val season =
        episodeCode
            .substringAfter("S")
            .substringBefore("E")
            .toIntOrNull() ?: 1
    return when (season) {
            1 -> Color(0xFF76FF03)
            2 -> Color(0xFF00E5FF)
            3 -> Color(0xFF7C4DFF)
            4 -> Color(0xFFFF9100)
            5 -> Color(0xFF2979FF)
            6 -> Color(0xFFFF4081)
            7 -> Color(0xFFFFEA00)
        else -> Color(0xFF76FF03)
    }
}


@Preview
@Composable
private fun ItemEpisodePreview() {
    val sampleEpisode = Episode(
        id = 1,
        name = "The Planet",
        air_date = "January 31, 2027",
        episode = "S01E01",
        characters = emptyList(),
        url = "https://rickandmortiassets.example/thumb.jpg",
        created = "2017"
    )

    ItemEpisode(
        episode = sampleEpisode,
        isFavorite = false,
        onToggleFavorite = {},
        onClick = {},
        characters = listOf("https://rickandmortyapi.com/api/character/1",  "https://rickandmortyapi.com/api/character/2",  "https://rickandmortyapi.com/api/character/1", "https://rickandmortyapi.com/api/character/2"),
        modifier = Modifier.width(300.dp)
    )
}


