
@file:Suppress("FunctionName")

package com.t8rin.imagetoolbox.core.resources.shapes


import android.graphics.Matrix
import android.graphics.RectF
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.asAndroidPath
import androidx.compose.ui.graphics.asComposePath
import androidx.compose.ui.graphics.toAndroidRectF
import androidx.compose.ui.graphics.vector.PathParser
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.LayoutDirection

internal fun PathShape(pathData: String): Shape = PathShapeImpl(pathData)

private class PathShapeImpl(private val pathData: String) : Shape {

    override fun createOutline(
        size: Size,
        layoutDirection: LayoutDirection,
        density: Density
    ): Outline {
        return Outline.Generic(path = drawPath(size))
    }

    private fun drawPath(size: Size): Path {
        return Path().apply {
            reset()
            addPath(pathData.toPath(size))
            close()
        }
    }
}

private fun String.toPath(
    size: Size
): Path {
    if (isNotEmpty()) {
        val scaleMatrix = Matrix()
        val rectF = RectF()
        val path = PathParser().parsePathString(this).toPath()
        val rectPath = path.getBounds().toAndroidRectF()
        val scaleXFactor = size.width / rectPath.width()
        val scaleYFactor = size.height / rectPath.height()
        val androidPath = path.asAndroidPath()
        scaleMatrix.setScale(scaleXFactor, scaleYFactor, rectF.centerX(), rectF.centerY())
        @Suppress("DEPRECATION")
        androidPath.computeBounds(rectF, true)
        androidPath.transform(scaleMatrix)
        return androidPath.asComposePath()
    }
    return Path()
}