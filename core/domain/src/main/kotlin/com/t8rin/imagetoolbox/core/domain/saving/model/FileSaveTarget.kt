
package com.t8rin.imagetoolbox.core.domain.saving.model

import com.t8rin.imagetoolbox.core.domain.image.model.ImageFormat
import com.t8rin.imagetoolbox.core.domain.model.MimeType


data class FileSaveTarget(
    override val originalUri: String,
    override val filename: String,
    override val data: ByteArray,
    override val mimeType: MimeType.Single,
    override val extension: String,
) : SaveTarget {

    constructor(
        originalUri: String,
        filename: String,
        data: ByteArray,
        imageFormat: ImageFormat
    ) : this(originalUri, filename, data, imageFormat.mimeType, imageFormat.extension)

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (javaClass != other?.javaClass) return false

        other as FileSaveTarget

        if (originalUri != other.originalUri) return false
        if (filename != other.filename) return false
        if (!data.contentEquals(other.data)) return false
        if (mimeType != other.mimeType) return false
        if (extension != other.extension) return false

        return true
    }

    override fun hashCode(): Int {
        var result = originalUri.hashCode()
        result = 31 * result + filename.hashCode()
        result = 31 * result + data.contentHashCode()
        result = 31 * result + mimeType.hashCode()
        result = 31 * result + extension.hashCode()
        return result
    }
}