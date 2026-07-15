
package com.t8rin.imagetoolbox.core.data.image.utils.compressor

import android.graphics.Bitmap
import com.awxkee.aire.Aire
import com.awxkee.jxlcoder.JxlChannelsConfiguration
import com.awxkee.jxlcoder.JxlCoder
import com.awxkee.jxlcoder.JxlCompressionOption
import com.awxkee.jxlcoder.JxlDecodingSpeed
import com.awxkee.jxlcoder.JxlEffort
import com.t8rin.imagetoolbox.core.data.image.utils.ImageCompressorBackend
import com.t8rin.imagetoolbox.core.domain.image.model.Quality

internal data class JxlBackend(
    private val isLossless: Boolean
) : ImageCompressorBackend {

    override suspend fun compress(
        image: Bitmap,
        quality: Quality
    ): ByteArray {
        val jxlQuality = quality as? Quality.Jxl ?: Quality.Jxl()
        return JxlCoder.encode(
            bitmap = if (jxlQuality.channels == Quality.Channels.Monochrome) {
                Aire.grayscale(image)
            } else image,
            channelsConfiguration = when (jxlQuality.channels) {
                Quality.Channels.RGBA -> JxlChannelsConfiguration.RGBA
                Quality.Channels.RGB -> JxlChannelsConfiguration.RGB
                Quality.Channels.Monochrome -> JxlChannelsConfiguration.MONOCHROME
            },
            compressionOption = if (isLossless) {
                JxlCompressionOption.LOSSLESS
            } else {
                JxlCompressionOption.LOSSY
            },
            quality = if (isLossless) 100 else jxlQuality.qualityValue,
            effort = JxlEffort.entries.first { it.ordinal == jxlQuality.effort - 1 },
            decodingSpeed = JxlDecodingSpeed.entries.first { it.ordinal == jxlQuality.speed }
        )
    }

}