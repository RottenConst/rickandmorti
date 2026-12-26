package org.example.rickandmorti.presentation.screens.items

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun CharacterDetailsTopBar(
    title: String,
    collapsed: Boolean,
    isFavorite: Boolean,
    onBackClick: () -> Unit,
    onFavoriteClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        color = Color.Transparent
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .background(Color.Transparent)
                .padding(
                    horizontal = 16.dp,
                    vertical = 12.dp
                ),
            verticalAlignment = Alignment.CenterVertically
        ) {

            TopBarButton(
                onClick = onBackClick
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                    contentDescription = null,
                    tint = Color.White
                )
            }
            Spacer(Modifier.weight(1f))
            AnimatedVisibility(
                visible = collapsed
            ) {
                Text(
                    text = title,
                    color = Color.White,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    style = MaterialTheme
                        .typography
                        .titleLarge,
                    fontWeight = FontWeight.Bold
                )
            }
            Spacer(Modifier.weight(1f))
            TopBarButton(
                onClick = onFavoriteClick
            ) {
                Icon(
                    imageVector = if (isFavorite)
                        Icons.Filled.Favorite
                    else
                        Icons.Filled.FavoriteBorder,
                    contentDescription = null,
                    tint =
                        if (isFavorite)
                            Color(0xFF76FF03)
                        else
                            Color.White
                )
            }
        }
    }
}

@Composable
private fun TopBarButton(
    onClick: () -> Unit,
    content: @Composable BoxScope.() -> Unit
) {

    Surface(
        onClick = onClick,
        modifier = Modifier.size(44.dp),
        shape = CircleShape,
        color = Color.Black.copy(
            alpha = .35f
        ),
        border = BorderStroke(
            1.dp,
            Color.White.copy(alpha = .1f)
        )
    ) {

        Box(
            contentAlignment = Alignment.Center
        ) {
            content()
        }
    }
}

@Preview(name = "Collapsed - Not Favorite")
@Composable
private fun CharacterDetailsTopBarPreviewCollapsedNotFavorite() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF1A1A2E))
    ) {
        CharacterDetailsTopBar(
            title = "Rick Sanchez",
            collapsed = true,
            isFavorite = false,
            onBackClick = {},
            onFavoriteClick = {}
        )
    }
}

@Preview(name = "Collapsed - Favorite")
@Composable
private fun CharacterDetailsTopBarPreviewCollapsedFavorite() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF1A1A2E))
    ) {
        CharacterDetailsTopBar(
            title = "Morty Smith",
            collapsed = true,
            isFavorite = true,
            onBackClick = {},
            onFavoriteClick = {}
        )
    }
}

@Preview(name = "Expanded - Not Favorite")
@Composable
private fun CharacterDetailsTopBarPreviewExpandedNotFavorite() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF1A1A2E))
    ) {
        CharacterDetailsTopBar(
            title = "Summer Smith",
            collapsed = false,
            isFavorite = false,
            onBackClick = {},
            onFavoriteClick = {}
        )
    }
}

@Preview(name = "Expanded - Favorite")
@Composable
private fun CharacterDetailsTopBarPreviewExpandedFavorite() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF1A1A2E))
    ) {
        CharacterDetailsTopBar(
            title = "Beth Smith",
            collapsed = false,
            isFavorite = true,
            onBackClick = {},
            onFavoriteClick = {}
        )
    }
}

@Preview(name = "Long Title")
@Composable
private fun CharacterDetailsTopBarPreviewLongTitle() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF1A1A2E))
    ) {
        CharacterDetailsTopBar(
            title = "Rick Sanchez - Galactic Federation Agent",
            collapsed = true,
            isFavorite = false,
            onBackClick = {},
            onFavoriteClick = {}
        )
    }
}