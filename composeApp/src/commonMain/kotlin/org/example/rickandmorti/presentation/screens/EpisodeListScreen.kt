package org.example.rickandmorti.presentation.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridItemSpan
import androidx.compose.foundation.lazy.staggeredgrid.items
import androidx.compose.foundation.lazy.staggeredgrid.rememberLazyStaggeredGridState
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.arkivanov.decompose.extensions.compose.subscribeAsState
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.launch
import org.example.rickandmorti.presentation.navigation.EpisodeListComponent
import org.example.rickandmorti.presentation.screens.elements.SearchPortalBar
import org.example.rickandmorti.presentation.screens.items.ItemEpisode
import org.example.rickandmorti.util.Logger
import kotlin.time.Duration.Companion.milliseconds

@Composable
fun EpisodeListScreen(
    component: EpisodeListComponent
) {
    var query by remember { mutableStateOf("") }
    val debouncedQuery = remember { mutableStateOf("") }

    val state by component.episodes.subscribeAsState()
    val isFavoritesOnly by component.isFavoritesOnly.subscribeAsState()
    val isLoadingFavorites by component.isLoadingFavorites.subscribeAsState()
    val favorites by component.favorites.collectAsState(initial = emptySet())

    val listState = rememberLazyStaggeredGridState()
    var loadingMore by remember { mutableStateOf(false) }

    val characterCache = remember { mutableStateMapOf<Int, List<String>>() }

    LaunchedEffect(query) {
        launch {
            delay(500.milliseconds)
            debouncedQuery.value = query
        }
    }

    LaunchedEffect(debouncedQuery.value, isFavoritesOnly) {
        component.loadSearchEpisode(debouncedQuery.value.takeIf { it.isNotBlank() })
    }
    val hasMorePages by component.hasMorePages.subscribeAsState()

    val shouldLoadMore = remember {
        derivedStateOf {
            val totalItems = listState.layoutInfo.totalItemsCount
            val lastVisibilityItemIndex =
                listState.layoutInfo.visibleItemsInfo.lastOrNull()?.index ?: 0
            !loadingMore && hasMorePages && totalItems > 0 && lastVisibilityItemIndex >= totalItems - 5
        }
    }

    LaunchedEffect(shouldLoadMore) {
        snapshotFlow { shouldLoadMore.value }
            .distinctUntilChanged()
            .collect { loadMore ->
                if (loadMore) {
                    Logger.log("Episode list: Scrolled near end, loading more...")
                    loadingMore = true
                    component.loadNextPage(debouncedQuery.value.takeIf { it.isNotBlank() })
                }
            }
    }

    LaunchedEffect(state) {
        if (state.isNotEmpty()) {
            loadingMore = false
        }
    }

    BoxWithConstraints {
        val minSize = when {
            maxWidth < 380.dp -> 150.dp
            maxWidth < 600.dp -> 170.dp
            maxWidth < 840.dp -> 220.dp
            else -> 280.dp
        }

        LazyVerticalStaggeredGrid(
            state = listState,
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
                SearchPortalBar(
                    query = query,
                    onQueryChange = { query = it }
                )
            }

            if (state.isEmpty() && !loadingMore) {
                item {
                    Text(
                        text = if (loadingMore) "Loading more..." else "No episodes loaded.",
                        modifier = Modifier
                            .fillMaxSize()
                            .wrapContentSize()
                            .padding(16.dp),
                        color = Color.Red
                    )
                }
            }

            items(state, key = { it.id }) { episode ->
                val shuffledCharacters = remember {
                    characterCache.getOrPut(episode.id) {
                        episode.characters.shuffled().take(4)
                    }
                }

                shuffledCharacters.forEach { char ->
                    Logger.log("Episode ${episode.id} Random Character $char")
                }

                ItemEpisode(
                    episode = episode,
                    isFavorite = favorites.contains(episode.id),
                    onToggleFavorite = { component.toggleFavorite(it) },
                    characters = shuffledCharacters,
                    onClick = { component.onEpisodeClicked(episode) }
                )
            }

            if (loadingMore && hasMorePages && !isFavoritesOnly) {
                item {
                    CircularProgressIndicator(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp)
                            .wrapContentSize()
                    )
                }
            }

            if (isFavoritesOnly && isLoadingFavorites && state.isEmpty()) {
                item {
                    CircularProgressIndicator(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp)
                            .wrapContentSize()
                    )
                }
            }
        }
    }
}