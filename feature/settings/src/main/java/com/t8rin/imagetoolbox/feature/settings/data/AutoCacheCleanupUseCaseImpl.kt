
package com.t8rin.imagetoolbox.feature.settings.data

import com.t8rin.imagetoolbox.core.domain.coroutines.AppScope
import com.t8rin.imagetoolbox.core.domain.saving.FileController
import com.t8rin.imagetoolbox.core.settings.domain.AutoCacheCleanupUseCase
import com.t8rin.imagetoolbox.core.settings.domain.SettingsManager
import com.t8rin.imagetoolbox.core.settings.domain.model.CacheAutoClearInterval
import com.t8rin.imagetoolbox.core.settings.domain.model.SettingsState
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