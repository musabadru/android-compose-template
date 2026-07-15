
package com.t8rin.imagetoolbox.core.domain.history.model

data class LastUsedTool(
    val screenId: Int,
    val openCount: Int,
    val lastOpenedTimestamp: Long
)