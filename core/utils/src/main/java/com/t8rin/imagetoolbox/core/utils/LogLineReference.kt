
package com.t8rin.imagetoolbox.core.utils

data class LogLineReference(
    val number: Int,
    val start: Long,
    val end: Long
) {
    val key: String = "$number:$start:$end"
}

data class LogLinesSnapshot(
    val lines: List<LogLineReference> = emptyList(),
    val endOffset: Long = 0L,
    val lastLineNumber: Int = 0
)
