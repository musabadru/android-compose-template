
package com.t8rin.imagetoolbox.core.data.image.utils.compressor

import android.content.Context
import android.graphics.Bitmap
import com.t8rin.imagetoolbox.core.data.image.utils.ImageCompressorBackend
import com.t8rin.imagetoolbox.core.domain.image.model.Quality
import org.beyka.tiffbitmapfactory.CompressionScheme
import org.beyka.tiffbitmapfactory.Orientation
import org.beyka.tiffbitmapfactory.TiffSaver
import java.io.File

internal data class TiffBackend(
    private val context: Context
) : ImageCompressorBackend {

    override suspend fun compress(
        image: Bitmap,
        quality: Quality
    ): ByteArray {
        val tiffQuality = quality as? Quality.Tiff ?: Quality.Tiff()

        val file = File(context.cacheDir, "temp.tiff").apply { createNewFile() }
        val options = TiffSaver.SaveOptions().apply {
            compressionScheme = CompressionScheme.entries[tiffQuality.compressionScheme]
            orientation = Orientation.TOP_LEFT
        }
        TiffSaver.saveBitmap(file, image, options)

        return file.readBytes().also {
            file.delete()
        }
    }
}