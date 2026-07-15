
package com.t8rin.imagetoolbox.core.data.image.utils.compressor

import android.graphics.Bitmap
import com.awxkee.aire.Aire
import com.awxkee.aire.AireColorMapper
import com.awxkee.aire.AirePaletteDithering
import com.awxkee.aire.AireQuantize
import com.t8rin.imagetoolbox.core.data.image.utils.ImageCompressorBackend
import com.t8rin.imagetoolbox.core.domain.image.model.Quality

internal data object PngLossyBackend : ImageCompressorBackend {

    override suspend fun compress(
        image: Bitmap,
        quality: Quality
    ): ByteArray {
        val pngLossyQuality = quality as? Quality.PngLossy ?: Quality.PngLossy()
        return Aire.toPNG(
            bitmap = image,
            maxColors = pngLossyQuality.maxColors,
            quantize = AireQuantize.XIAOLING_WU,
            dithering = AirePaletteDithering.JARVIS_JUDICE_NINKE,
            colorMapper = AireColorMapper.COVER_TREE,
            compressionLevel = pngLossyQuality.compressionLevel.coerceIn(0..9)
        )
    }

}