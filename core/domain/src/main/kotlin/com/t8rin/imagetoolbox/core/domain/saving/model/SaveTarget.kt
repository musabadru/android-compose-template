
package com.t8rin.imagetoolbox.core.domain.saving.model

import com.t8rin.imagetoolbox.core.domain.model.MimeType

interface SaveTarget {
    val originalUri: String
    val data: ByteArray
    val filename: String?
    val mimeType: MimeType.Single
    val extension: String
}