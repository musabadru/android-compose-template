
package com.t8rin.imagetoolbox.core.domain.image

import com.t8rin.imagetoolbox.core.domain.image.model.ImageScaleMode
import com.t8rin.imagetoolbox.core.domain.image.model.ResizeType

interface ImageScaler<I> {

    suspend fun scaleImage(
        image: I,
        width: Int,
        height: Int,
        resizeType: ResizeType = ResizeType.Explicit,
        imageScaleMode: ImageScaleMode = ImageScaleMode.NotPresent
    ): I

    suspend fun scaleUntilCanShow(
        image: I?
    ): I?

}