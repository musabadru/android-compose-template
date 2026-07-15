
package com.template.compose.core.crash.di

import com.template.compose.core.crash.data.AnalyticsManagerImpl
import com.template.compose.core.domain.remote.AnalyticsManager
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal object CrashModule {

    @Provides
    @Singleton
    fun analyticsManager(): AnalyticsManager = AnalyticsManagerImpl

}