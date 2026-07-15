
package com.template.compose.core.domain.image

import com.template.compose.core.domain.image.model.ImageInfo
import com.template.compose.core.domain.image.model.Preset
import com.template.compose.core.domain.model.IntegerSize
import com.template.compose.core.domain.transformation.Transformation

interface ImageTransformer<I> {

    suspend fun transform(
        image: I,
        transformations: List<Transformation<I>>,
        originalSize: Boolean = true
    ): I?

    suspend fun transform(
        image: I,
        transformations: List<Transformation<I>>,
        size: IntegerSize
    ): I?

    suspend fun rotate(
        image: I,
        degrees: Float
    ): I

    suspend fun flip(
        image: I,
        isFlipped: Boolean
    ): I

    suspend fun applyPresetBy(
        image: I?,
        preset: Preset,
        currentInfo: ImageInfo
    ): ImageInfo

}