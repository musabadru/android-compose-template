
package com.t8rin.imagetoolbox.core.data.image.utils.compressor

import android.graphics.Bitmap
import android.os.Build
import com.t8rin.imagetoolbox.core.data.image.utils.ImageCompressorBackend
import com.t8rin.imagetoolbox.core.data.utils.compress
import com.t8rin.imagetoolbox.core.domain.image.model.Quality

internal data class WebpBackend(
    private val isLossless: Boolean
) : ImageCompressorBackend {

    override suspend fun compress(
        image: Bitmap,
        quality: Quality
    ): ByteArray = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
        image.compress(
            format = if (isLossless) {
                Bitmap.CompressFormat.WEBP_LOSSLESS
            } else {
                Bitmap.CompressFormat.WEBP_LOSSY
            },
            quality = quality.qualityValue
        )
    } else {
        @Suppress("DEPRECATION")
        image.compress(
            format = Bitmap.CompressFormat.WEBP,
            quality = quality.qualityValue
        )
    }

}