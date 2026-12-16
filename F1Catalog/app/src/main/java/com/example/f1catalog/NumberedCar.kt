package com.example.f1catalog

import android.graphics.Paint
import android.graphics.Typeface
import androidx.compose.foundation.Image
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.res.painterResource

// Координаты в пикселях исходного ресурса. У Haas, Audi и Williams
// свободное место для номера находится на заднем антикрыле.
private data class NumberPanel(
    val background: Color,
    val digits: Color = Color.White,
    val x: Float = 204f,
    val y: Float = 44f
)

private fun numberPanel(image: Int) = when (image) {
    R.drawable.ferrari -> NumberPanel(Color(0xFFC40417))
    R.drawable.mercedes -> NumberPanel(Color(0xFF101214), Color(0xFF48F1DA))
    R.drawable.redbullracing -> NumberPanel(Color(0xFF131A3A))
    R.drawable.racingbulls -> NumberPanel(Color(0xFF16288C))
    R.drawable.astonmartin -> NumberPanel(Color(0xFF005643), Color(0xFFD9FC44))
    R.drawable.mclaren -> NumberPanel(Color(0xFFFF8200), Color.Black)
    R.drawable.haasf1team -> NumberPanel(Color(0xFFE9E9E9), Color.Black, 43f, 35f)
    R.drawable.audi -> NumberPanel(Color.Black, Color.White, 38f, 33f)
    R.drawable.williams -> NumberPanel(Color(0xFFE4E4E4), Color(0xFF102280), 42f, 71f)
    else -> NumberPanel(Color(0xFF151519))
}

@Composable
fun NumberedCar(entry: Entry, modifier: Modifier = Modifier) {
    val painter = painterResource(entry.image)
    val number = entry.driver.number.toString()
    Image(
        painter = painter,
        contentDescription = "${entry.team.chassis}, №$number",
        modifier = modifier.drawWithCache {
            // Совмещаем номер с рисунком при любом размере Image (ContentScale.Fit).
            val original = painter.intrinsicSize
            val scale = minOf(size.width / original.width, size.height / original.height)
            val panel = numberPanel(entry.image)
            val x = (size.width - original.width * scale) / 2 + panel.x * scale
            val y = (size.height - original.height * scale) / 2 + panel.y * scale
            val shape = Path().apply {
                moveTo(x, y)
                lineTo(x + 59 * scale, y - 3 * scale)
                lineTo(x + 48 * scale, y + 37 * scale)
                lineTo(x - 11 * scale, y + 41 * scale)
                close()
            }
            val ink = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                color = panel.digits.toArgb()
                typeface = Typeface.create("sans-serif-black", Typeface.BOLD)
                textAlign = Paint.Align.CENTER
                textSize = 41 * scale
                textSkewX = -0.17f
                isSubpixelText = true
            }
            onDrawWithContent {
                drawContent()
                drawPath(shape, panel.background)
                drawIntoCanvas {
                    it.nativeCanvas.drawText(number, x + 21 * scale, y + 34 * scale, ink)
                }
            }
        }
    )
}
