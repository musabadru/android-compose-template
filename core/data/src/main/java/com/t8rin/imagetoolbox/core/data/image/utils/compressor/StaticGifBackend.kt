
package com.t8rin.imagetoolbox.core.data.image.utils.compressor

import android.graphics.Bitmap
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import com.t8rin.gif_converter.GifEncoder
import com.t8rin.imagetoolbox.core.data.image.utils.ImageCompressorBackend
import com.t8rin.imagetoolbox.core.domain.image.model.Quality
import java.io.ByteArrayOutputStream

internal data object StaticGifBackend : ImageCompressorBackend {

    override suspend fun compress(
        image: Bitmap,
        quality: Quality
    ): ByteArray = ByteArrayOutputStream().use { out ->
        GifEncoder()
            .setSize(
                width = image.width,
                height = image.height
            )
            .setRepeat(1)
            .setQuality(quality.qualityValue)
            .setTransparent(Color.Transparent.toArgb()).apply {
                start(out)
                addFrame(image)
                finish()
            }

        out.toByteArray()
    }

}