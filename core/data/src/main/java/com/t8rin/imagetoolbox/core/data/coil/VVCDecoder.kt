
package com.t8rin.imagetoolbox.core.data.coil

import coil3.ImageLoader
import coil3.asImage
import coil3.decode.DecodeResult
import coil3.decode.Decoder
import coil3.fetch.SourceFetchResult
import coil3.request.Options
import coil3.size.Scale
import coil3.size.Size
import coil3.size.pxOrElse
import com.t8rin.trickle.VvcDecoder
import com.t8rin.trickle.VvcScaleMode
import kotlinx.coroutines.runInterruptible
import okio.ByteString.Companion.encodeUtf8
import okio.ByteString.Companion.toByteString

class VVCDecoder(
    private val source: SourceFetchResult,
    private val options: Options,
    private val exceptionLogger: ((Exception) -> Unit)? = null
) : Decoder {

    override suspend fun decode(): DecodeResult? = runInterruptible {
        try {
            val sourceData = source.source.source().readByteArray()

            if (options.size == Size.ORIGINAL) {
                return@runInterruptible DecodeResult(
                    image = VvcDecoder.decode(sourceData).asImage(),
                    isSampled = false
                )
            }

            val width = options.size.width.pxOrElse { 0 }
            val height = options.size.height.pxOrElse { 0 }
            val scaleMode = when (options.scale) {
                Scale.FILL -> VvcScaleMode.FILL
                Scale.FIT -> VvcScaleMode.FIT
            }

            DecodeResult(
                image = VvcDecoder.decodeSampled(
                    encoded = sourceData,
                    scaledWidth = width,
                    scaledHeight = height,
                    scaleMode = scaleMode
                ).asImage(),
                isSampled = true
            )
        } catch (e: Exception) {
            exceptionLogger?.invoke(e)
            null
        }
    }

    class Factory : Decoder.Factory {
        override fun create(
            result: SourceFetchResult,
            options: Options,
            imageLoader: ImageLoader
        ): Decoder? {
            val source = result.source.source()
            val isRawVvc = RAW_VVC_START_CODES.any { source.rangeEquals(0, it) }
            val isVvcInHeif = source.rangeEquals(4, FTYP) &&
                    source.indexOf(VVC_ITEM_TYPE, 0, SEARCH_LIMIT) >= 0

            return if (isRawVvc || isVvcInHeif) {
                VVCDecoder(
                    source = result,
                    options = options
                )
            } else null
        }

        private companion object {
            const val SEARCH_LIMIT = 64L * 1024L
            val FTYP = "ftyp".encodeUtf8()
            val VVC_ITEM_TYPE = "vvc1".encodeUtf8()
            val RAW_VVC_START_CODES = listOf(
                byteArrayOf(0, 0, 1).toByteString(),
                byteArrayOf(0, 0, 0, 1).toByteString()
            )
        }
    }
}