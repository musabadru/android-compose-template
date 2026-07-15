
package com.t8rin.imagetoolbox.core.domain.image.model

import com.t8rin.imagetoolbox.core.domain.model.IntegerSize
import com.t8rin.imagetoolbox.core.domain.model.Position

sealed class ResizeType {
    data object Explicit : ResizeType()

    data class Flexible(
        val resizeAnchor: ResizeAnchor = ResizeAnchor.Default
    ) : ResizeType()

    data class CenterCrop(
        val canvasColor: Int? = 0,
        val blurRadius: Int = 35,
        val originalSize: IntegerSize = IntegerSize.Undefined,
        val scaleFactor: Float = 1f,
        val position: Position = Position.Center
    ) : ResizeType()

    data class Fit(
        val canvasColor: Int? = 0,
        val blurRadius: Int = 35,
        val position: Position = Position.Center
    ) : ResizeType()

    fun withOriginalSizeIfCrop(
        originalSize: IntegerSize?
    ): ResizeType = if (this is CenterCrop) {
        copy(originalSize = originalSize ?: IntegerSize.Undefined)
    } else this

    companion object {
        val Flexible = Flexible()

        val entries by lazy {
            listOf(
                Explicit,
                Flexible(),
                CenterCrop(),
                Fit()
            )
        }
    }
}