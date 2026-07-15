
package com.t8rin.imagetoolbox.core.data.image.utils.compressor

import android.graphics.Bitmap
import com.t8rin.imagetoolbox.core.data.image.utils.ImageCompressorBackend
import com.t8rin.imagetoolbox.core.domain.image.model.Quality
import io.github.awxkee.jpegli.coder.IccStrategy
import io.github.awxkee.jpegli.coder.JpegliCoder
import io.github.awxkee.jpegli.coder.Scalar
import java.io.ByteArrayOutputStream

internal data object JpegliBackend : ImageCompressorBackend {

    override suspend fun compress(
        image: Bitmap,
        quality: Quality
    ): ByteArray = ByteArrayOutputStream().apply {
        use { out ->
            JpegliCoder.compress(
                bitmap = image,
                quality = quality.qualityValue,
                background = Scalar.ZERO,
                progressive = true,
                strategy = IccStrategy.DEFAULT,
                outputStream = out
            )
        }
    }.toByteArray()

}