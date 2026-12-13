package org.example.rickandmorti.presentation.screens.elements

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.example.rickandmorti.domain.model.Episode
import org.example.rickandmorti.util.getEpisodeNumber
import org.example.rickandmorti.util.getSeasonNumber

@Composable
fun EpisodeInfoSection(
    episode: Episode
) {

    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement =
            Arrangement.spacedBy(12.dp)
    ) {
        Row(
            horizontalArrangement =
                Arrangement.spacedBy(12.dp)
        ) {

            InfoCard(
                title = "Season",
                value = getSeasonNumber(episode.episode),
                modifier = Modifier.weight(1f)
            )

            InfoCard(
                title = "Episode",
                value = getEpisodeNumber(
                    episode.episode
                ),
                modifier = Modifier.weight(1f)
            )
        }

        Row(
            horizontalArrangement =
                Arrangement.spacedBy(12.dp)
        ) {

            InfoCard(
                title = "Air Date",
                value = episode.air_date,
                modifier = Modifier.weight(1f)
            )

            InfoCard(
                title = "Characters",
                value =
                    episode.characters
                        .size
                        .toString(),
                modifier = Modifier.weight(1f)
            )
        }
    }
}