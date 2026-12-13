package org.example.rickandmorti.presentation.screens.elements

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.example.rickandmorti.domain.model.Character

@Composable
fun CharacterInfoSection(
    state: Character
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalArrangement =
            Arrangement.spacedBy(12.dp)
    ) {
        InfoCard(
            title = "Origin",
            value = state.origin.name,
            modifier = Modifier.weight(1f)
        )
        InfoCard(
            title = "Last seen",
            value = state.location.name,
            modifier = Modifier.weight(1f)
        )
    }
}