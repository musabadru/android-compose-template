
package com.t8rin.imagetoolbox.core.settings.domain

import com.t8rin.imagetoolbox.core.settings.domain.model.SettingsState
import kotlinx.coroutines.flow.StateFlow

interface SettingsProvider {

    val settingsState: StateFlow<SettingsState>

    suspend fun getSettingsState(): SettingsState

}