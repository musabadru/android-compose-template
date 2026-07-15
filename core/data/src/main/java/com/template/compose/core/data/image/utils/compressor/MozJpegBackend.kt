
package com.template.compose.core.data.image.utils.compressor

import android.graphics.Bitmap
import com.awxkee.aire.Aire
import com.template.compose.core.data.image.utils.ImageCompressorBackend
import com.template.compose.core.domain.image.model.Quality

internal data object MozJpegBackend : ImageCompressorBackend {

    override suspend fun compress(
        image: Bitmap,
        quality: Quality
    ): ByteArray = Aire.mozjpeg(
        bitmap = image,
        quality = quality.qualityValue
    )

}