
package com.template.compose.core.settings.domain

import com.template.compose.core.settings.domain.model.SettingsState
import kotlinx.coroutines.flow.StateFlow

interface SettingsProvider {

    val settingsState: StateFlow<SettingsState>

    suspend fun getSettingsState(): SettingsState

}