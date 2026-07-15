
package com.template.compose.feature.settings.data

import com.template.compose.core.domain.coroutines.AppScope
import com.template.compose.core.domain.saving.FileController
import com.template.compose.core.settings.domain.AutoCacheCleanupUseCase
import com.template.compose.core.settings.domain.SettingsManager
import com.template.compose.core.settings.domain.model.CacheAutoClearInterval
import com.template.compose.core.settings.domain.model.SettingsState
import kotlinx.coroutines.launch
import javax.inject.Inject

internal class AutoCacheCleanupUseCaseImpl @Inject constructor(
    private val fileController: FileController,
    private val settingsManager: SettingsManager,
    private val appScope: AppScope
) : AutoCacheCleanupUseCase {
    override fun clearCacheIfNeeded(settings: SettingsState) {
        if (!settings.clearCacheOnLaunch) return
        if (fileController.getCacheSize() <= settings.cacheAutoClearLimitBytes) return

        val now = System.currentTimeMillis()
        val intervalElapsed = settings.cacheAutoClearInterval ==
                CacheAutoClearInterval.OnAppLaunch ||
                settings.lastCacheAutoClearTimestampMillis <= 0L ||
                now - settings.lastCacheAutoClearTimestampMillis >=
                settings.cacheAutoClearInterval.duration.inWholeMilliseconds

        if (!intervalElapsed) return

        fileController.clearCache {
            appScope.launch {
                settingsManager.setLastCacheAutoClearTimestampMillis(now)
            }
        }
    }
}