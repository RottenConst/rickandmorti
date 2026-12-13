package org.example.rickandmorti.util

import androidx.compose.ui.graphics.Color

fun episodeGetSeasonColor(
    episodeCode: String
): Color {
    val season =
        episodeCode
            .substringAfter("S")
            .substringBefore("E")
            .toIntOrNull() ?: 1
    return when (season) {
        1 -> Color(0xFF76FF03)
        2 -> Color(0xFF00E5FF)
        3 -> Color(0xFF7C4DFF)
        4 -> Color(0xFFFF9100)
        5 -> Color(0xFF2979FF)
        6 -> Color(0xFFFF4081)
        7 -> Color(0xFFFFEA00)
        else -> Color(0xFF76FF03)
    }
}

fun getSeasonNumber(
    code: String
): String {

    return code
        .substringAfter("S")
        .substringBefore("E")
}

fun getEpisodeNumber(
    code: String
): String {

    return code
        .substringAfter("E")
}