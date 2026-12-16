package com.example.f1catalog.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val palette = lightColorScheme(
    primary = primaryLight, onPrimary = onPrimaryLight,
    primaryContainer = primaryContainerLight,
    onPrimaryContainer = onPrimaryContainerLight,
    surface = surfaceLight, onSurface = onSurfaceLight,
    surfaceContainerLowest = surfaceContainerLowestLight,
    surfaceContainerHigh = surfaceContainerHighLight,
    onSurfaceVariant = onSurfaceVariantLight,
    outlineVariant = outlineVariantLight
)

@Composable
fun RaceTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = palette, typography = raceType,
        shapes = raceShapes, content = content)
}
