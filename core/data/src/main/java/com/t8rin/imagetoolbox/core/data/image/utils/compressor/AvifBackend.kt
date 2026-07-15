
package com.t8rin.imagetoolbox.core.data.image.utils.compressor

import android.graphics.Bitmap
import com.radzivon.bartoshyk.avif.coder.AvKind
import com.radzivon.bartoshyk.avif.coder.AvSpeed
import com.radzivon.bartoshyk.avif.coder.Coder
import com.radzivon.bartoshyk.avif.coder.PreciseMode
import com.t8rin.imagetoolbox.core.data.image.utils.ImageCompressorBackend
import com.t8rin.imagetoolbox.core.domain.image.model.AvifChromaSubsampling
import com.t8rin.imagetoolbox.core.domain.image.model.Quality
import com.radzivon.bartoshyk.avif.coder.AvifChromaSubsampling as BackendChromaSubsampling

internal data class AvifBackend(
    private val isLossless: Boolean,
    private val isAv1: Boolean
) : ImageCompressorBackend {

    override suspend fun compress(
        image: Bitmap,
        quality: Quality
    ): ByteArray {
        val avifQuality = quality as? Quality.Avif ?: Quality.Avif()

        return Coder().encodeAvif(
            bitmap = image,
            quality = avifQuality.qualityValue,
            preciseMode = if (isLossless) {
                PreciseMode.LOSSLESS
            } else {
                PreciseMode.LOSSY
            },
            avifChromaSubsampling = avifQuality.chromaSubsampling.toBackend(),
            avKind = if (isAv1) {
                AvKind.AV1
            } else {
                AvKind.AV2
            },
            speed = AvSpeed.entries.firstOrNull {
                it.ordinal == (3 - avifQuality.effort)
            } ?: AvSpeed.FAST
        )
    }

}

private fun AvifChromaSubsampling.toBackend(): BackendChromaSubsampling = when (this) {
    AvifChromaSubsampling.Auto -> BackendChromaSubsampling.AUTO
    AvifChromaSubsampling.Yuv420 -> BackendChromaSubsampling.YUV420
    AvifChromaSubsampling.Yuv422 -> BackendChromaSubsampling.YUV422
    AvifChromaSubsampling.Yuv444 -> BackendChromaSubsampling.YUV444
    AvifChromaSubsampling.Yuv400 -> BackendChromaSubsampling.YUV400
    AvifChromaSubsampling.Lossless -> BackendChromaSubsampling.LOSELESS
}