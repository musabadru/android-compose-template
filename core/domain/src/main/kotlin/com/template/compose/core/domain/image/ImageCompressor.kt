
package com.template.compose.core.domain.image

import android.graphics.Bitmap
import com.template.compose.core.domain.image.model.ImageFormat
import com.template.compose.core.domain.image.model.ImageInfo
import com.template.compose.core.domain.image.model.Quality

interface ImageCompressor<Image> {

    suspend fun compress(
        image: Image,
        imageFormat: ImageFormat,
        quality: Quality
    ): ByteArray

    suspend fun compressAndTransform(
        image: Image,
        imageInfo: ImageInfo,
        onImageReadyToCompressInterceptor: suspend (Bitmap) -> Bitmap = { it },
        applyImageTransformations: Boolean = true
    ): ByteArray

    suspend fun calculateImageSize(
        image: Image,
        imageInfo: ImageInfo
    ): Long

}