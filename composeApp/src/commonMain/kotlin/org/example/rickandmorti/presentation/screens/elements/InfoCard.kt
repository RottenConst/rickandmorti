package org.example.rickandmorti.presentation.screens.elements

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun InfoCard(
    title: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(
            containerColor =
                Color(0xFF182028)
        ),
        shape = RoundedCornerShape(20.dp)
    ) {
        Column(
            modifier = Modifier.padding(
                16.dp
            )
        ) {
            Text(text = title, color = Color.Gray)
            Spacer(Modifier.height(4.dp))
            Text(text = value, color = Color.White)
        }
    }
}

@Preview(name = "Info Card - Episode Count")
@Composable
private fun InfoCardPreviewEpisodes() {
    Box(
        modifier = Modifier
            .wrapContentSize()
            .background(Color(0xFF0D0D1A))
            .padding(16.dp)
    ) {
        InfoCard(
            title = "Episodes",
            value = "34"
        )
    }
}