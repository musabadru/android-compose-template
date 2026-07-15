
package com.t8rin.imagetoolbox.core.ui.utils.painter

import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.clipRect
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.graphics.painter.Painter

private class CenterCropPainter(
    private val wrappedPainter: Painter
) : Painter() {
    override val intrinsicSize: Size
        get() = wrappedPainter.intrinsicSize

    override fun DrawScope.onDraw() {
        val srcW = intrinsicSize.width
        val srcH = intrinsicSize.height
        val dstW = size.width
        val dstH = size.height

        val srcAspect = srcW / srcH
        val dstAspect = dstW / dstH

        val scale = if (srcAspect > dstAspect) {
            dstH / srcH
        } else {
            dstW / srcW
        }

        val scaledW = (srcW * scale)
        val scaledH = (srcH * scale)

        val offsetX = (dstW - scaledW) / 2f
        val offsetY = (dstH - scaledH) / 2f

        clipRect {
            translate(left = offsetX, top = offsetY) {
                with(wrappedPainter) {
                    draw(
                        Size(scaledW, scaledH)
                    )
                }
            }
        }
    }
}

fun Painter.centerCrop(): Painter = CenterCropPainter(this)