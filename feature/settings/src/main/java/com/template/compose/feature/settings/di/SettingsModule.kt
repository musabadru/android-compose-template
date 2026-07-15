
package com.template.compose.feature.settings.di

import com.template.compose.core.settings.domain.AutoCacheCleanupUseCase
import com.template.compose.core.settings.domain.SettingsInteractor
import com.template.compose.core.settings.domain.SettingsManager
import com.template.compose.core.settings.domain.SettingsProvider
import com.template.compose.feature.settings.data.AndroidSettingsManager
import com.template.compose.feature.settings.data.AutoCacheCleanupUseCaseImpl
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