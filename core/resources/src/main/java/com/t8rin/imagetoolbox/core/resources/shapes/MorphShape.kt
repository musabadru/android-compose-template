
package com.t8rin.imagetoolbox.core.resources.shapes

import androidx.compose.material3.toPath
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Matrix
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.LayoutDirection
import androidx.graphics.shapes.Morph

class MorphShape(
    private val morph: Morph,
    private val percentage: () -> Float,
    private val rotation: Float = 0f,
) : Shape {

    private val matrix = Matrix()

    override fun createOutline(
        size: Size,
        layoutDirection: LayoutDirection,
        density: Density,
    ): Outline {
        matrix.reset()
        matrix.scale(size.width, size.height)
        matrix.rotateZ(rotation)

        val path = morph.toPath(progress = percentage())
        path.transform(matrix)
        return Outline.Generic(path)
    }
}