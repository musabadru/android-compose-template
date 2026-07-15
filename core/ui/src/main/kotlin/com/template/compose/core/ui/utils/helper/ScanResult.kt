
package com.template.compose.core.ui.utils.helper

import android.net.Uri

data class ScanResult(
    val imageUris: List<Uri> = emptyList(),
    val pdfUri: Uri? = null
)