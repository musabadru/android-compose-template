
package com.template.compose.core.domain.remote

data class DownloadProgress(
    val currentPercent: Float,
    val currentTotalSize: Long
)