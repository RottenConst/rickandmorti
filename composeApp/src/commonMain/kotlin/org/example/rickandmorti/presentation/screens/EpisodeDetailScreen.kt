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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.arkivanov.decompose.extensions.compose.subscribeAsState
import org.example.rickandmorti.presentation.navigation.DetailEpisodeComponent
import org.example.rickandmorti.presentation.screens.elements.EpisodeHeroSection
import org.example.rickandmorti.presentation.screens.elements.EpisodeInfoSection
import org.example.rickandmorti.presentation.screens.items.ItemCharacter
import org.example.rickandmorti.util.Logger

@Composable
fun EpisodeDetailScreen(
    component: DetailEpisodeComponent,
    gridState: LazyStaggeredGridState,
) {
    val episode by component.episode.subscribeAsState()
    val characters by component.characters.subscribeAsState()
    val favoriteCharacters by component.favoritesCharacters.collectAsState(initial = emptySet())
    val characterCache = remember { mutableStateMapOf<Int, List<String>>() }
    val isCharactersLoading by component.isCharactersLoading.subscribeAsState()

    LaunchedEffect(characters, isCharactersLoading) {
        if (isCharactersLoading) {
            Logger.log("DetailEpisode screen: Loading character for ${episode.name}")
        } else {
            if (characters.isEmpty()) {
                Logger.log("EpisodeDetail: No characters found for ${episode.name}")
            } else {
                Logger.log("EpisodeDetail: Loaded ${characters.size} characters for ${episode.name}:")
                characters.forEach { character ->
                    Logger.log(" - ${character.name}")
                }
            }
        }
    }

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
                val shuffledCharacters = remember {
                    characterCache.getOrPut(episode.id) {
                        episode.characters.shuffled().take(4)
                    }
                }
                EpisodeHeroSection(
                    episode = episode,
                    characters = shuffledCharacters,
                    gridState = gridState,
                    onClick = { component.openEpisodeWatchPage() }
                )
            }
            item(span = StaggeredGridItemSpan.FullLine) {
                EpisodeInfoSection(episode = episode)
            }
            items(
                characters,
                key = {it.id}
            ) { character ->
                ItemCharacter(
                    character = character,
                    isFavorite = favoriteCharacters.contains(character.id),
                    onToggleFavorite = { component.toggleFavoriteCharacter(character) },
                    onClick = { component.onCharacterClicked(character) }
                )
            }
            item {
                Spacer(Modifier.height(32.dp))
            }
        }
    }
}