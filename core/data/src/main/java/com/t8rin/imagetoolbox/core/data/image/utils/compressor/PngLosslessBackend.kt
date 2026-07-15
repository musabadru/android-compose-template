
package com.t8rin.imagetoolbox.core.data.image.utils.compressor

import android.graphics.Bitmap
import com.t8rin.imagetoolbox.core.data.image.utils.ImageCompressorBackend
import com.t8rin.imagetoolbox.core.data.utils.compress
import com.t8rin.imagetoolbox.core.domain.image.model.Quality

internal data object PngLosslessBackend : ImageCompressorBackend {

    override suspend fun compress(
        image: Bitmap,
        quality: Quality
    ): ByteArray = image.compress(
        format = Bitmap.CompressFormat.PNG,
        quality = quality.qualityValue
    )

}