package org.example.rickandmorti.presentation.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState
import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridItemSpan
import androidx.compose.foundation.lazy.staggeredgrid.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.arkivanov.decompose.extensions.compose.subscribeAsState
import org.example.rickandmorti.presentation.navigation.DetailCharacterComponent
import org.example.rickandmorti.presentation.screens.elements.CharacterHeroCollapse
import org.example.rickandmorti.presentation.screens.elements.CharacterInfoSection
import org.example.rickandmorti.presentation.screens.elements.CharacterStatsSection
import org.example.rickandmorti.presentation.screens.items.ItemEpisode

@Composable
fun CharacterDetailScreen(
    component: DetailCharacterComponent,
    gridState: LazyStaggeredGridState
) {
    val character by component.character.subscribeAsState()
    val episodes by component.episodes.subscribeAsState()
    val favoritesEpisode by component.favoritesEpisodes.collectAsState(initial = emptySet())

    val characterCache = remember { mutableStateMapOf<Int, List<String>>() }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val minSize = when {
            maxWidth < 380.dp -> 150.dp
            maxWidth < 600.dp -> 170.dp
            maxWidth < 840.dp -> 220.dp
            else -> 280.dp
        }
        LazyVerticalStaggeredGrid(
            state = gridState,
            columns = StaggeredGridCells.Adaptive(minSize = minSize),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalItemSpacing = 16.dp,
            contentPadding = PaddingValues(
                start = 16.dp,
                end = 16.dp,
                bottom = 96.dp
            ),
        ) {
            item(span = StaggeredGridItemSpan.FullLine) {
                CharacterHeroCollapse(state = character, gridState = gridState)
            }
            item(span = StaggeredGridItemSpan.FullLine) {
                CharacterInfoSection(state = character)
            }
            item(span = StaggeredGridItemSpan.FullLine) {
                CharacterStatsSection(episodesCount = episodes.size)
            }

            items(
                episodes,
                key = { it.id }
            ) { episode ->
                val shuffledCharacters = remember {
                    characterCache.getOrPut(episode.id) {
                        episode.characters.shuffled().take(4)
                    }
                }

                ItemEpisode(
                    episode = episode,
                    isFavorite = favoritesEpisode.contains(episode.id),
                    onToggleFavorite = { component.toggleFavoriteEpisode(episode) },
                    characters = shuffledCharacters,
                    onClick = { component.onEpisodeClicked(episode) }
                )
            }
            item {
                Spacer(Modifier.height(32.dp))
            }
        }
    }
}