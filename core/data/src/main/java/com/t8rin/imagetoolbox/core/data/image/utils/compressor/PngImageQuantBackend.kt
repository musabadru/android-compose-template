
package com.t8rin.imagetoolbox.core.data.image.utils.compressor

import android.graphics.Bitmap
import com.t8rin.imagetoolbox.core.data.image.utils.ImageCompressorBackend
import com.t8rin.imagetoolbox.core.domain.image.model.Quality
import com.t8rin.trickle.ImageQuant

internal data object PngImageQuantBackend : ImageCompressorBackend {

    override suspend fun compress(
        image: Bitmap,
        quality: Quality
    ): ByteArray {
        val pngQuantQuality = quality as? Quality.PngQuant ?: Quality.PngQuant()
        return ImageQuant.compress(
            bitmap = image,
            options = ImageQuant.Options(
                quality = pngQuantQuality.quality,
                speed = pngQuantQuality.speed,
                maxColors = pngQuantQuality.maxColors
            )
        )
    }

}