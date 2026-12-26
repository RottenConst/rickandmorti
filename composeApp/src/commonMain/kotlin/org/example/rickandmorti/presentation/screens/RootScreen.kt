package org.example.rickandmorti.presentation.screens

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.staggeredgrid.rememberLazyStaggeredGridState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.VideoLibrary
import androidx.compose.material.icons.twotone.Home
import androidx.compose.material.icons.twotone.Map
import androidx.compose.material.icons.twotone.VideoLibrary
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.PointerEventType
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.arkivanov.decompose.extensions.compose.stack.Children
import com.arkivanov.decompose.extensions.compose.stack.animation.slide
import com.arkivanov.decompose.extensions.compose.stack.animation.stackAnimation
import com.arkivanov.decompose.extensions.compose.subscribeAsState
import org.example.rickandmorti.presentation.navigation.RootComponent
import org.example.rickandmorti.presentation.screens.items.CharacterDetailsTopBar

@Composable
fun RootScreen(
    component: RootComponent,
) {
    val activeTab by component.activeTab.subscribeAsState()
    val child by component.stack.subscribeAsState()
    val activeChild = child.active.instance

    val isDetailScreen = activeChild is RootComponent.Child.DetailCharacter ||
            activeChild is RootComponent.Child.DetailEpisode ||
            activeChild is RootComponent.Child.DetailLocation

    val titleText: String by remember(activeChild, activeTab) {
        derivedStateOf {
            when (activeChild) {
                is RootComponent.Child.DetailCharacter -> activeChild.component.character.value.name
                is RootComponent.Child.DetailEpisode -> activeChild.component.episode.value.name
                is RootComponent.Child.DetailLocation -> activeChild.component.location.value.name
                else -> when (activeTab) {
                    RootComponent.Tab.CHARACTERS -> "Characters"
                    RootComponent.Tab.EPISODES -> "Episodes"
                    RootComponent.Tab.LOCATIONS -> "Locations"
                }
            }
        }
    }

    val listState = rememberLazyStaggeredGridState()
    val collapseThresholdPx = remember { 180f }

    val collapsed by remember {
        derivedStateOf {
            listState.firstVisibleItemIndex != 0 || listState.firstVisibleItemScrollOffset.toFloat() > collapseThresholdPx
        }
    }

    val characterFavorites = (activeChild as? RootComponent.Child.DetailCharacter)
        ?.component?.favorites
        ?.subscribeAsState()
    val episodeFavorites = (activeChild as? RootComponent.Child.DetailEpisode)
        ?.component?.favorites
        ?.subscribeAsState()
    val locationFavorites = (activeChild as? RootComponent.Child.DetailLocation)
        ?.component?.favorites
        ?.subscribeAsState()

    val isFavorite by remember(activeChild) {
        derivedStateOf {
            when (activeChild) {
                is RootComponent.Child.DetailCharacter ->
                    characterFavorites?.value?.contains(activeChild.component.character.value.id) == true

                is RootComponent.Child.DetailEpisode ->
                    episodeFavorites?.value?.contains(activeChild.component.episode.value.id) == true

                is RootComponent.Child.DetailLocation ->
                    locationFavorites?.value?.contains(activeChild.component.location.value.id) == true

                else -> false
            }
        }
    }

    Scaffold(
        containerColor = Color(0xFF020808),
        topBar = {
            if (isDetailScreen) {
                CharacterDetailsTopBar(
                    title = titleText,
                    collapsed = collapsed,
                    isFavorite = isFavorite,
                    onBackClick = { component.goBack() },
                    onFavoriteClick = {
                        when (activeChild) {
                            is RootComponent.Child.DetailCharacter -> {
                                val character = activeChild.component.character.value
                                activeChild.component.toggleFavorite(character)
                            }

                            is RootComponent.Child.DetailEpisode -> {
                                val episode = activeChild.component.episode.value
                                activeChild.component.toggleFavorite(episode)
                            }

                            is RootComponent.Child.DetailLocation -> {
                                val location = activeChild.component.location.value
                                activeChild.component.toggleFavorite(location)
                            }
                        }
                    },
                )
            }
        },
        bottomBar = {
            if (!isDetailScreen) {
                CustomBottomBar(
                    tabs = RootComponent.Tab.entries.toTypedArray(),
                    selectedTab = activeTab,
                    onTabSelected = component::onTabSelected,
                )
            }
        }
    ) { paddingValues ->
        Children(
            stack = component.stack,
            modifier = Modifier.padding(paddingValues),
            animation = stackAnimation(slide())
        ) { child ->
            when (val instance = child.instance) {
                is RootComponent.Child.DetailCharacter -> CharacterDetailScreen(component = instance.component, gridState = listState)
                is RootComponent.Child.DetailEpisode -> EpisodeDetailScreen(component = instance.component, gridState = listState)
                is RootComponent.Child.Characters -> CharacterListScreen(component = instance.component)
                is RootComponent.Child.Favorites -> CharacterListScreen(component = instance.component)
                is RootComponent.Child.Episodes -> EpisodeListScreen(component = instance.component)
                is RootComponent.Child.Locations -> LocationListScreen(component = instance.component)
                is RootComponent.Child.DetailLocation -> LocationDetailScreen(component = instance.component)
            }
        }
    }
}

@Composable
private fun CustomBottomBar(
    tabs: Array<RootComponent.Tab>,
    selectedTab: RootComponent.Tab,
    onTabSelected: (RootComponent.Tab) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        tabs.forEach { tab ->
            val icon = when (tab) {
                RootComponent.Tab.CHARACTERS -> if (tab == selectedTab) Icons.Filled.Home else Icons.TwoTone.Home
                RootComponent.Tab.EPISODES -> if (tab == selectedTab) Icons.Filled.VideoLibrary else Icons.TwoTone.VideoLibrary
                RootComponent.Tab.LOCATIONS -> if (tab == selectedTab) Icons.Filled.Map else Icons.TwoTone.Map
            }

            var isHovered by remember { mutableStateOf(false) }
            val interactionSource = remember { MutableInteractionSource() }

            // Цвет иконки и текста
            val targetColor = if (tab == selectedTab) {
                Color(0xFF76FF03).copy(alpha = 0.8f)
            } else if (isHovered) {
                Color(0xFFB0BEC5).copy(alpha = 0.8f)
            } else {
                Color(0xFFB0BEC5)
            }
            val animatedColor by animateColorAsState(targetValue = targetColor, label = "bottom_bar_icon_color")

            // Фон при активной вкладке или наведении
            val backgroundColor by animateColorAsState(
                targetValue = when {
                    tab == selectedTab -> Color(0xFF2B3138)
                    isHovered -> Color(0xFF020808).copy(alpha = 0.6f)
                    else -> Color.Transparent
                },
                label = "bottom_bar_bg"
            )

            val cornerRadius = if (tab == selectedTab) {
                RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp, bottomStart = 24.dp, bottomEnd = 24.dp)
            } else {
                RoundedCornerShape(12.dp)
            }

            Box(
                modifier = Modifier
                    .width(96.dp)
                    .clip(cornerRadius)
                    .then(
                        if (tab == selectedTab || isHovered) {
                            Modifier
                                .padding(4.dp)
                                .background(backgroundColor)
                                .padding(8.dp)
                        } else {
                            Modifier.padding(8.dp)
                        }
                    )
                    .pointerInput(tab) {
                        awaitPointerEventScope {
                            while (true) {
                                val event = awaitPointerEvent()
                                if (event.type == PointerEventType.Enter) {
                                    isHovered = true
                                } else if (event.type == PointerEventType.Exit) {
                                    isHovered = false
                                }
                            }
                        }
                    }
                    .clickable(
                        interactionSource = interactionSource,
                        indication = null // Убираем стандартное ripple, если хотите кастомное поведение
                    ) {
                        onTabSelected(tab)
                    },
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = tab.title,
                        tint = animatedColor
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = tab.title,
                        color = animatedColor,
                        fontSize = if (tab == selectedTab) 12.sp else 11.sp,
                        fontWeight = if (tab == selectedTab) FontWeight.Bold else FontWeight.Normal
                    )
                }
            }
        }
    }
}