
package com.template.compose.core.data.image.utils.compressor

import android.graphics.Bitmap
import com.template.compose.core.data.image.utils.ImageCompressorBackend
import com.template.compose.core.domain.image.model.Quality
import com.t8rin.qoi_coder.QOIEncoder

internal data object QoiBackend : ImageCompressorBackend {

    override suspend fun compress(
        image: Bitmap,
        quality: Quality
    ): ByteArray = QOIEncoder(image).encode()

}