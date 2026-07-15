
package com.t8rin.imagetoolbox.core.settings.domain

import com.t8rin.imagetoolbox.core.settings.domain.model.SettingsState

interface AutoCacheCleanupUseCase {
    fun clearCacheIfNeeded(settings: SettingsState)
}