
package com.t8rin.imagetoolbox.core.data.image.utils.compressor

import android.graphics.Bitmap
import com.gemalto.jp2.JP2Encoder
import com.t8rin.imagetoolbox.core.data.image.utils.ImageCompressorBackend
import com.t8rin.imagetoolbox.core.domain.image.model.Quality

internal data class Jpeg2000Backend(
    private val isJ2K: Boolean
) : ImageCompressorBackend {

    override suspend fun compress(
        image: Bitmap,
        quality: Quality
    ): ByteArray = JP2Encoder(image)
        .setOutputFormat(
            if (isJ2K) {
                JP2Encoder.FORMAT_J2K
            } else {
                JP2Encoder.FORMAT_JP2
            }
        )
        .setVisualQuality(quality.qualityValue.toFloat())
        .encode()

}