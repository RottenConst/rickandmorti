package org.example.rickandmorti.presentation.screens.elements

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp

@Composable
fun StatusChip(status: String, textStyle: TextStyle = LocalTextStyle.current) {

    val color =
        when (status) {
            "Alive" -> Color(0xFF4CAF50)
            "Dead" -> Color(0xFFF44336)
            else -> Color.Gray
        }

    Surface(
        color = color.copy(alpha = .15f),
        shape = RoundedCornerShape(50)
    ) {
        Row(
            modifier = Modifier.padding(
                horizontal = 8.dp,
                vertical = 4.dp
            ),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Box(
                modifier = Modifier
                    .size(8.dp)
                    .background(
                        color,
                        CircleShape
                    )
            )

            Spacer(Modifier.width(6.dp))

            Text(
                text = status,
                color = color,
                style = textStyle
            )
        }
    }
}