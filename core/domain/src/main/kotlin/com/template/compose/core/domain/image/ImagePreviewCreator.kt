
package com.template.compose.core.domain.image

import com.template.compose.core.domain.image.model.ImageInfo
import com.template.compose.core.domain.transformation.Transformation

interface ImagePreviewCreator<I> {

    suspend fun createPreview(
        image: I,
        imageInfo: ImageInfo,
        transformations: List<Transformation<I>> = emptyList(),
        onGetByteCount: (Int) -> Unit
    ): I?

    fun canShow(image: I?): Boolean

}