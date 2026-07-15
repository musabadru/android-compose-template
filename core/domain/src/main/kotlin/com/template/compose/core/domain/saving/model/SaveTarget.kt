
package com.template.compose.core.domain.saving.model

import com.template.compose.core.domain.model.MimeType

interface SaveTarget {
    val originalUri: String
    val data: ByteArray
    val filename: String?
    val mimeType: MimeType.Single
    val extension: String
}