
package com.t8rin.imagetoolbox.core.ui.widget.modifier

import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Paint
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.nativePaint
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

fun Modifier.advancedShadow(
    color: Color = Color.Black,
    alpha: Float = 1f,
    cornersRadius: Dp = 0.dp,
    shadowBlurRadius: Dp = 0.dp,
    offsetY: Dp = 0.dp,
    offsetX: Dp = 0.dp
) = drawWithCache {
    val shadowColor = color.copy(alpha = alpha).toArgb()
    val transparentColor = color.copy(alpha = 0f).toArgb()
    val cornersRadiusPx = cornersRadius.toPx()
    val shadowBlurRadiusPx = shadowBlurRadius.toPx()
    val offsetXPx = offsetX.toPx()
    val offsetYPx = offsetY.toPx()
    val paint = Paint().apply {
        nativePaint.color = transparentColor
        nativePaint.setShadowLayer(
            shadowBlurRadiusPx,
            offsetXPx,
            offsetYPx,
            shadowColor
        )
    }

    onDrawBehind {
        drawIntoCanvas {
            it.drawRoundRect(
                0f,
                0f,
                size.width,
                size.height,
                cornersRadiusPx,
                cornersRadiusPx,
                paint
            )
        }
    }
}