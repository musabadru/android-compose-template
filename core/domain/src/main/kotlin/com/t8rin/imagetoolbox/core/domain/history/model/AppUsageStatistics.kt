
package com.t8rin.imagetoolbox.core.domain.history.model

data class AppUsageStatistics(
    val successfulSavesCount: Int = 0,
    val savedBytes: Long = 0,
    val lastActivityDayEpoch: Long = 0,
    val currentActivityStreak: Int = 0,
    val savedFormatCounts: Map<String, Int> = emptyMap()
)