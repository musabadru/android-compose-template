
package com.template.compose.core.settings.domain

import com.template.compose.core.settings.domain.model.SettingsState

interface AutoCacheCleanupUseCase {
    fun clearCacheIfNeeded(settings: SettingsState)
}