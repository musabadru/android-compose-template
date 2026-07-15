
package com.t8rin.imagetoolbox.core.domain.image.model

data class ImageInfo(
    val width: Int = 0,
    val height: Int = 0,
    val quality: Quality = Quality.Base(),
    val imageFormat: ImageFormat = ImageFormat.Default,
    val resizeType: ResizeType = ResizeType.Explicit,
    val rotationDegrees: Float = 0f,
    val isFlipped: Boolean = false,
    val sizeInBytes: Int = 0,
    val imageScaleMode: ImageScaleMode = ImageScaleMode.Default,
    val originalUri: String? = null
)