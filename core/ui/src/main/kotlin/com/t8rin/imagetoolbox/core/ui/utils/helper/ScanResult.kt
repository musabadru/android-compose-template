
package com.t8rin.imagetoolbox.core.ui.utils.helper

import android.net.Uri

data class ScanResult(
    val imageUris: List<Uri> = emptyList(),
    val pdfUri: Uri? = null
)