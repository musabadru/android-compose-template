
package com.t8rin.imagetoolbox.core.crash.di

import com.t8rin.imagetoolbox.core.crash.data.AnalyticsManagerImpl
import com.t8rin.imagetoolbox.core.domain.remote.AnalyticsManager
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