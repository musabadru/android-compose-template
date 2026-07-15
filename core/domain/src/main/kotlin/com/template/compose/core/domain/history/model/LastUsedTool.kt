
package com.template.compose.core.domain.history.model

data class LastUsedTool(
    val screenId: Int,
    val openCount: Int,
    val lastOpenedTimestamp: Long
)