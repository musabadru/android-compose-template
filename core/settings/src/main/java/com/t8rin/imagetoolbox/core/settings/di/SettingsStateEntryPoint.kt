
package com.t8rin.imagetoolbox.core.settings.di

import com.t8rin.imagetoolbox.core.settings.domain.SettingsManager
import dagger.hilt.EntryPoint
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@EntryPoint
@InstallIn(SingletonComponent::class)
interface SettingsStateEntryPoint {
    val settingsManager: SettingsManager
}