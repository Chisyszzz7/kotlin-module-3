package com.example.f1catalog.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.*
import androidx.compose.ui.unit.sp
import com.example.f1catalog.R

private val exo = FontFamily(
    Font(R.font.exo_400, FontWeight.Normal),
    Font(R.font.exo_700, FontWeight.Bold)
)

private fun style(size: Int, weight: FontWeight = FontWeight.Normal) =
    TextStyle(fontFamily = exo, fontSize = size.sp,
        lineHeight = (size + 5).sp, fontWeight = weight)

val raceType = Typography(
    headlineLarge = style(31, FontWeight.Bold),
    headlineMedium = style(25, FontWeight.Bold),
    titleMedium = style(17, FontWeight.Bold),
    bodyLarge = style(16),
    bodyMedium = style(14),
    labelLarge = style(15, FontWeight.Bold),
    labelMedium = style(13, FontWeight.Bold)
)
