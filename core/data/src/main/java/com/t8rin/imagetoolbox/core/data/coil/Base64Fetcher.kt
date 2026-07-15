
package com.t8rin.imagetoolbox.core.data.coil

import android.util.Base64
import coil3.ImageLoader
import coil3.Uri
import coil3.decode.DataSource
import coil3.decode.ImageSource
import coil3.fetch.FetchResult
import coil3.fetch.Fetcher
import coil3.fetch.SourceFetchResult
import coil3.request.Options
import com.t8rin.imagetoolbox.core.domain.utils.isBase64
import com.t8rin.imagetoolbox.core.domain.utils.trimToBase64
import okio.Buffer

internal class Base64Fetcher(
    private val options: Options,
    private val base64: String
) : Fetcher {

    override suspend fun fetch(): FetchResult? {
        val byteArray = runCatching {
            Base64.decode(base64, Base64.DEFAULT)
        }.getOrNull() ?: return null

        return SourceFetchResult(
            source = ImageSource(
                source = Buffer().apply { write(byteArray) },
                fileSystem = options.fileSystem,
            ),
            mimeType = null,
            dataSource = DataSource.MEMORY,
        )
    }

    class Factory : Fetcher.Factory<Uri> {
        override fun create(
            data: Uri,
            options: Options,
            imageLoader: ImageLoader,
        ): Fetcher? {
            val stripped = data.toString().trimToBase64()
            return if (stripped.isBase64()) {
                Base64Fetcher(
                    options = options,
                    base64 = stripped
                )
            } else null
        }
    }
}