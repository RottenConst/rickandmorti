package org.example.rickandmorti.presentation.screens.elements

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun InfoChip(
    text: String
) {
    Surface(
        color = Color(0xFF2B3138),
        shape = RoundedCornerShape(50)
    ) {
        Text(
            text = text,
            modifier = Modifier.padding(
                horizontal = 8.dp,
                vertical = 4.dp
            ),
            textAlign = TextAlign.Center,
            color = Color(0xFFCFD8DC),
            style = MaterialTheme.typography.labelSmall
        )
    }
}

@Preview(name = "Info Chip - Air Date")
@Composable
private fun InfoChipPreviewAirDate() {
    Box(
        modifier = Modifier
            .wrapContentSize()
            .background(Color(0xFF0D0D1A))
    ) {
        InfoChip(text = "January 2023")
    }
}