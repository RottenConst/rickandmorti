package org.example.rickandmorti.presentation.screens.elements

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.lerp
import org.example.rickandmorti.domain.model.Character
import org.example.rickandmorti.domain.model.LocationInfo
import org.example.rickandmorti.domain.model.Origin

@Composable
fun CharacterHeroCollapse(
    state: Character,
    gridState: LazyStaggeredGridState,
) {
    val collapseProgress = rememberCollapseProgress(gridState)
    val height = lerp(280.dp, 80.dp, collapseProgress)
    val portalSize = lerp(160.dp, 52.dp, collapseProgress)
    val titleSize = lerp(48.dp, 24.dp, collapseProgress)

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(height)
    ) {
        SpaceBackground(gridState = gridState)
        Column(
            modifier = Modifier
                .align(Alignment.Center),
            horizontalAlignment =
                Alignment.CenterHorizontally
        ) {
            PortalAvatar(
                imageUrl = state.image,
                size = portalSize
            )
            Spacer(
                Modifier.height(24.dp)
            )
            Box(modifier = Modifier.graphicsLayer{
                alpha = 1f - collapseProgress
                translationY = collapseProgress * -30f
            }) {
                Text(
                    modifier = Modifier.height(titleSize),
                    text = state.name,
                    color = Color.White,
                    style = MaterialTheme
                        .typography
                        .headlineMedium,
                    fontWeight = FontWeight.Bold
                )
            }
            Row(
                horizontalArrangement =
                    Arrangement.spacedBy(8.dp)
            ) {
                InfoChip(state.species)
                InfoChip(state.gender)
            }
        }
    }
}


@Preview(name = "Character Hero - Rick")
@Composable
private fun CharacterHeroCollapsePreviewRick() {
    Box(
        modifier = Modifier.wrapContentSize()
    ) {
        CharacterHeroCollapse(
            state = Character(
                id = 1,
                name = "Rick Sanchez",
                status = "Alive",
                species = "Human",
                type = "",
                gender = "Male",
                origin = Origin(name = "Earth (C-137)", url = ""),
                location = LocationInfo(name = "Earth (C-137)", url = ""),
                image = "https://rickandmortyapi.com/api/character/avatar/1.jpeg",
                episode = listOf(),
                url = "https://rickandmortyapi.com/api/character/1",
                created = ""
            ),
            gridState = LazyStaggeredGridState()
        )
    }
}