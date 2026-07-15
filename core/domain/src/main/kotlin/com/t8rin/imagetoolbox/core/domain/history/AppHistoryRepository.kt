
package com.t8rin.imagetoolbox.core.domain.history

import com.t8rin.imagetoolbox.core.domain.history.model.AppUsageStatistics
import com.t8rin.imagetoolbox.core.domain.history.model.LastUsedTool
import kotlinx.coroutines.flow.Flow

interface AppHistoryRepository {

    fun lastUsedTools(maxCount: Int = 5): Flow<List<LastUsedTool>>

    fun toolUsageStatistics(): Flow<List<LastUsedTool>>

    fun successfulSavesCount(): Flow<Int>

    fun appUsageStatistics(): Flow<AppUsageStatistics>

    suspend fun pushLastTool(screenId: Int)

    suspend fun registerSuccessfulSave(
        savedBytes: Long,
        savedFormat: String
    )

    suspend fun resetUsageStatistics()

}