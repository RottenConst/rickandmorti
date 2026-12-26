package org.example.rickandmorti.presentation.screens.items

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import org.example.rickandmorti.domain.model.Character
import org.example.rickandmorti.domain.model.LocationInfo
import org.example.rickandmorti.domain.model.Origin
import org.example.rickandmorti.presentation.screens.elements.InfoChip
import org.example.rickandmorti.presentation.screens.elements.PortalAvatar
import org.example.rickandmorti.presentation.screens.elements.StatusChip

@Composable
fun ItemCharacter(
    modifier: Modifier = Modifier,
    character: Character,
    isFavorite: Boolean,
    onToggleFavorite: (Character) -> Unit,
    onClick: () -> Unit
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF1D2228)
        ),
        border = BorderStroke(
            2.dp,
            Color(0xFF2B3138)
        ),
        onClick = onClick,
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Column (
            modifier = Modifier.padding(12.dp)
        ) {
            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.TopEnd
            ) {
                IconButton(
                    onClick = { onToggleFavorite(character) },
                    modifier = Modifier.align(Alignment.TopEnd)
                ) {
                    Icon(
                        imageVector = if (isFavorite)
                            Icons.Filled.Favorite
                        else
                            Icons.Filled.FavoriteBorder,
                        contentDescription = "favorite icon",
                        tint = if (isFavorite) Color(0xFF76FF03) else Color(0xFFB0BEC5)
                    )
                }
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    PortalAvatar(
                        imageUrl = character.image,
                        size = 96.dp
                    )
                    Spacer(Modifier.height(12.dp))
                    Text(
                        text = character.name,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = Color.White
                    )
                    Spacer(Modifier.height(8.dp))
                    if (character.status.length <= 6 && character.species.length <= 6) {
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            StatusChip(
                                status = character.status,
                                textStyle = MaterialTheme.typography.labelSmall
                            )
                            InfoChip(character.species)
                        }
                    } else {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            StatusChip(
                                status = character.status,
                                textStyle = MaterialTheme.typography.labelSmall
                            )
                            InfoChip(character.species)
                        }
                    }
                }

            }
        }
    }
}

private val sampleCharacterAlive = Character(
    id = 1,
    name = "Rick Sanchez",
    status = "Alive",
    species = "Human",
    type = "",
    gender = "Male",
    origin = Origin("Earth (C-137)", ""),
    location = LocationInfo("Citadel of Ricks", ""),
    image = "https://rickandmortyapi.com/api/character/avatar/1.jpeg",
    episode = emptyList(),
    url = "",
    created = ""
)

private val sampleCharacterDead = Character(
    id = 2,
    name = "Morty Smith",
    status = "Dead",
    species = "Humanoidical CREATEsdasdasd",
    type = "",
    gender = "Male",
    origin = Origin("Earth (C-137)", ""),
    location = LocationInfo("Earth (Replacement Dimension)", ""),
    image = "https://rickandmortyapi.com/api/character/avatar/2.jpeg",
    episode = emptyList(),
    url = "",
    created = ""
)

@Preview
@Composable
fun ItemCharacterStatesPreview() {
    MaterialTheme {
        Surface {
            Row(
                modifier = Modifier.padding(8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Box(modifier = Modifier.width(180.dp)) {
                    ItemCharacter(
                        character = sampleCharacterAlive,
                        isFavorite = true,
                        onToggleFavorite = {},
                        onClick = {}
                    )
                }
                Box(modifier = Modifier.width(180.dp)) {
                    ItemCharacter(
                        character = sampleCharacterDead,
                        isFavorite = false,
                        onToggleFavorite = {},
                        onClick = {}
                    )
                }
            }
        }
    }
}
