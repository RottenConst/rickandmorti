package org.example.rickandmorti.presentation.screens.elements

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.lerp
import org.example.rickandmorti.domain.model.Episode
import org.example.rickandmorti.util.episodeGetSeasonColor

@Composable
fun EpisodeHeroSection(
    episode: Episode,
    characters: List<String>,
    gridState: LazyStaggeredGridState,
    onClick: () -> Unit
) {

    val seasonColor = episodeGetSeasonColor(episode.episode)
    val collapseProgress = rememberCollapseProgress(gridState)
    val height = lerp(320.dp, 80.dp, collapseProgress)
    val tvWidth = lerp(280.dp, 120.dp, collapseProgress)
    val tvHeight = lerp(160.dp, 64.dp, collapseProgress)
    val titleSize = lerp(48.dp, 24.dp, collapseProgress)

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(height)
    ) {

        SpaceBackground(gridState)

        Column(
            modifier = Modifier
                .align(Alignment.Center)
                .padding(top = 64.dp),
            horizontalAlignment =
                Alignment.CenterHorizontally
        ) {

            EpisodeHeroTv(
                tvWidth = tvWidth,
                tvHeight = tvHeight,
                images = characters,
                seasonColor = seasonColor,
                onClick = onClick
            )

            Spacer(
                Modifier.height(24.dp)
            )

            Text(
                text = episode.episode,
                color = seasonColor,
                fontWeight = FontWeight.Bold
            )

            Spacer(
                Modifier.height(8.dp)
            )

            Text(
                modifier = Modifier.height(titleSize),
                text = episode.name,
                color = Color.White,
                style = MaterialTheme
                    .typography
                    .headlineMedium,
                textAlign = TextAlign.Center,
                fontWeight = FontWeight.Bold
            )
        }
    }
}


@Composable
private fun EpisodeHeroTv(
    tvWidth: Dp,
    tvHeight: Dp,
    images: List<String>,
    seasonColor: Color,
    onClick: () -> Unit
) {

    val avatarUrls = remember(images) {
        images.map { charUrl -> "https://rickandmortyapi.com/api/character/avatar/${charUrl.split("/").last()}.jpeg" }
    }

    Card(
        modifier = Modifier.size(
            width = tvWidth,
            height = tvHeight
        ),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF151C23)
        ),
        onClick = onClick
    ) {

        Box {
            EpisodeHeroCollage(
                images = avatarUrls,
            )

            Box(
                modifier = Modifier
                    .width(8.dp)
                    .fillMaxHeight()
                    .background(seasonColor)
                    .align(Alignment.CenterStart)
            )

            Surface(
                modifier = Modifier.align(
                    Alignment.Center
                ),
                color = Color.Black.copy(
                    alpha = 0.6f
                ),
                shape = RoundedCornerShape(24.dp)
            ) {

                Box(
                    modifier = Modifier.padding(
                        12.dp
                    )
                ) {
                    Icon(
                        Icons.Filled.PlayArrow,
                        null,
                        tint = seasonColor
                    )
                }
            }
        }
    }
}

@Preview(name = "Episode Hero Section")
@Composable
private fun EpisodeHeroSectionPreview() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0D0D1A))
    ) {
        EpisodeHeroSection(
            episode = Episode(
                id = 1,
                name = "The Pilot",
                air_date = "January 2023",
                episode = "S01E01",
                characters = listOf("1", "2", "3"),
                url = "https://rickandmortyapi.com/api/episode/1",
                created = "2023-01-01"
            ),
            characters = listOf("1", "2", "3", "4", "5"),
            gridState = LazyStaggeredGridState(),
            onClick = {}
        )
    }
}