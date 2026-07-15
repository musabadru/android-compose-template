
package com.t8rin.imagetoolbox.core.domain.image

import com.t8rin.imagetoolbox.core.domain.image.model.ImageInfo
import com.t8rin.imagetoolbox.core.domain.transformation.Transformation

interface ImagePreviewCreator<I> {

    suspend fun createPreview(
        image: I,
        imageInfo: ImageInfo,
        transformations: List<Transformation<I>> = emptyList(),
        onGetByteCount: (Int) -> Unit
    ): I?

    fun canShow(image: I?): Boolean

}