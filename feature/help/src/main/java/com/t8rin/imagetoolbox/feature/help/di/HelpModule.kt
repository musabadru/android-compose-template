
package com.t8rin.imagetoolbox.feature.help.di

import com.t8rin.imagetoolbox.feature.help.data.HelpRepositoryImpl
import com.t8rin.imagetoolbox.feature.help.domain.HelpRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal interface HelpModule {

    @Binds
    @Singleton
    fun repository(
        impl: HelpRepositoryImpl
    ): HelpRepository

}