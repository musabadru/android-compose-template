
package com.t8rin.imagetoolbox.feature.settings.di

import com.t8rin.imagetoolbox.core.settings.domain.AutoCacheCleanupUseCase
import com.t8rin.imagetoolbox.core.settings.domain.SettingsInteractor
import com.t8rin.imagetoolbox.core.settings.domain.SettingsManager
import com.t8rin.imagetoolbox.core.settings.domain.SettingsProvider
import com.t8rin.imagetoolbox.feature.settings.data.AndroidSettingsManager
import com.t8rin.imagetoolbox.feature.settings.data.AutoCacheCleanupUseCaseImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
internal interface SettingsModule {

    @Singleton
    @Binds
    fun provideSettingsManager(
        repository: AndroidSettingsManager
    ): SettingsManager

    @Singleton
    @Binds
    fun provideSettingsProvider(
        repository: SettingsManager
    ): SettingsProvider

    @Singleton
    @Binds
    fun provideSettingsInteractor(
        repository: SettingsManager
    ): SettingsInteractor

    @Singleton
    @Binds
    fun useCase(
        impl: AutoCacheCleanupUseCaseImpl
    ): AutoCacheCleanupUseCase

}