
package com.template.compose.core.data.di

import com.template.compose.core.data.resource.AndroidResourceManager
import com.template.compose.core.domain.resource.ResourceManager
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