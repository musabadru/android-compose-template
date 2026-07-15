
package com.t8rin.imagetoolbox.core.resources.shapes

import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.LayoutDirection

val HeartShape: Shape = object : Shape {
    override fun createOutline(
        size: Size,
        layoutDirection: LayoutDirection,
        density: Density
    ): Outline {
        val path = Path().apply {
            val height = size.height
            val width = size.width
            moveTo(0.5f * width, 0.25f * height)
            cubicTo(
                0.5f * width,
                0.225f * height,
                0.45833334f * width,
                0.125f * height,
                0.29166666f * width,
                0.125f * height
            )
            cubicTo(
                0.041666668f * width,
                0.125f * height,
                0.041666668f * width,
                0.4f * height,
                0.041666668f * width,
                0.4f * height
            )
            cubicTo(
                0.041666668f * width,
                0.5833333f * height,
                0.20833333f * width,
                0.76666665f * height,
                0.5f * width,
                0.9166667f * height
            )
            cubicTo(
                0.7916667f * width,
                0.76666665f * height,
                0.9583333f * width,
                0.5833333f * height,
                0.9583333f * width,
                0.4f * height
            )
            cubicTo(
                0.9583333f * width,
                0.4f * height,
                0.9583333f * width,
                0.125f * height,
                0.7083333f * width,
                0.125f * height
            )
            cubicTo(
                0.5833333f * width,
                0.125f * height,
                0.5f * width,
                0.225f * height,
                0.5f * width,
                0.25f * height
            )
            close()
        }


        return Outline.Generic(path)
    }
}