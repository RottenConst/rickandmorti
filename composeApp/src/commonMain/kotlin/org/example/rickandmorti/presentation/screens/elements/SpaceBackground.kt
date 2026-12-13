package org.example.rickandmorti.presentation.screens.elements

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.grid.LazyGridState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Composable
fun SpaceBackground(
    gridState: LazyGridState
) {
    val infiniteTransition = rememberInfiniteTransition(label = "space-bg-transition")

    val offset by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1000f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                30_000,
                easing = LinearEasing
            )
        ),
        label = "star-offset"
    )

    val collapseProgress = rememberCollapseProgress(gridState, 50.dp)

    Canvas(
        modifier = Modifier
            .fillMaxSize()
            .graphicsLayer {
                translationY = collapseProgress * -50f
            }
    ) {
        repeat(200) { index ->
            val baseX = index * 61f
            val baseY = index * 37f

            val x = (baseX + offset) % size.width
            val y = baseY % size.height

            val alpha = 0.2f + (index % 5) * 0.06f

            drawCircle(
                color = Color.White.copy(alpha = alpha),
                radius = if (index % 7 == 0) 2f else 1.2f,
                center = Offset(x, y),
            )
        }
    }
}