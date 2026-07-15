
package com.t8rin.imagetoolbox.core.ui.utils.painter

import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.RoundRect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.clipPath
import androidx.compose.ui.graphics.painter.Painter

private class RoundCornersPainter(
    private val wrappedPainter: Painter,
    private val cornerFactor: Float
) : Painter() {

    override val intrinsicSize: Size
        get() = wrappedPainter.intrinsicSize

    override fun DrawScope.onDraw() {
        val cornerRadius = size.minDimension / 2f * cornerFactor.coerceIn(0f, 1f)
        clipPath(
            Path().apply {
                addRoundRect(
                    RoundRect(
                        rect = Rect(Offset.Zero, size),
                        cornerRadius = CornerRadius(cornerRadius, cornerRadius)
                    )
                )
            }
        ) {
            with(wrappedPainter) {
                draw(size)
            }
        }
    }
}

fun Painter.roundCorners(size: Float): Painter = RoundCornersPainter(this, size)
