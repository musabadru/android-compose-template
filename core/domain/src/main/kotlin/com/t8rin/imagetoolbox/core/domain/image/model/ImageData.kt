
package com.t8rin.imagetoolbox.core.domain.image.model

import com.t8rin.imagetoolbox.core.domain.image.Metadata

interface ImageData<I> {
    val image: I
    val imageInfo: ImageInfo
    val metadata: Metadata?

    fun copy(
        image: I = this.image,
        imageInfo: ImageInfo = this.imageInfo,
        metadata: Metadata? = this.metadata,
    ): ImageData<I> = ImageData(image, imageInfo, metadata)

    operator fun component1() = image
    operator fun component2() = imageInfo
    operator fun component3() = metadata

    companion object {
        operator fun <I> invoke(
            image: I,
            imageInfo: ImageInfo,
            metadata: Metadata? = null,
        ): ImageData<I> = ImageDataWrapper(image, imageInfo, metadata)
    }
}

private class ImageDataWrapper<I>(
    override val image: I,
    override val imageInfo: ImageInfo,
    override val metadata: Metadata? = null,
) : ImageData<I>