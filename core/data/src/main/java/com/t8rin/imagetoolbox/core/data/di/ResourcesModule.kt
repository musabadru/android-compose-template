
package com.t8rin.imagetoolbox.core.data.di

import com.t8rin.imagetoolbox.core.data.resource.AndroidResourceManager
import com.t8rin.imagetoolbox.core.domain.resource.ResourceManager
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
internal interface ResourcesModule {

    @Binds
    @Singleton
    fun resManager(
        impl: AndroidResourceManager
    ): ResourceManager


}