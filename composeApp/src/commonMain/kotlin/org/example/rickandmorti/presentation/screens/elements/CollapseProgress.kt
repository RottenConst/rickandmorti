package org.example.rickandmorti.presentation.screens.elements

import androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Composable
fun rememberCollapseProgress(
    state: LazyStaggeredGridState,
    collapsePx: Dp = 180.dp
): Float {
    val density = LocalDensity.current

    return remember(state, density, collapsePx) {
        val targetPx = with(density) { collapsePx.toPx() }
        derivedStateOf {
            if (state.firstVisibleItemIndex > 0) {
                1f
            } else {
                (state.firstVisibleItemScrollOffset / targetPx).coerceIn(0f, 1f)
            }
        }
    }.value
}