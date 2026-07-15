
package com.t8rin.imagetoolbox.core.data.di

import com.t8rin.imagetoolbox.core.data.history.AppHistoryRepositoryImpl
import com.t8rin.imagetoolbox.core.data.saving.AndroidFileController
import com.t8rin.imagetoolbox.core.data.saving.AndroidFilenameCreator
import com.t8rin.imagetoolbox.core.data.saving.AndroidKeepAliveService
import com.t8rin.imagetoolbox.core.data.saving.AndroidRandomStringGenerator
import com.t8rin.imagetoolbox.core.data.saving.FileControllerEventEmitter
import com.t8rin.imagetoolbox.core.data.saving.OriginalFileDeletionHelper
import com.t8rin.imagetoolbox.core.domain.history.AppHistoryRepository
import com.t8rin.imagetoolbox.core.domain.image.MetadataProvider
import com.t8rin.imagetoolbox.core.domain.saving.FileController
import com.t8rin.imagetoolbox.core.domain.saving.FileController.Companion.toMetadataProvider
import com.t8rin.imagetoolbox.core.domain.saving.FilenameCreator
import com.t8rin.imagetoolbox.core.domain.saving.KeepAliveService
import com.t8rin.imagetoolbox.core.domain.saving.RandomStringGenerator
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal interface SavingModule {

    @Singleton
    @Binds
    fun provideFileController(
        impl: AndroidFileController
    ): FileController

    @Binds
    fun provideFileControllerEventEmitter(
        impl: OriginalFileDeletionHelper
    ): FileControllerEventEmitter

    @Singleton
    @Binds
    fun filenameCreator(
        impl: AndroidFilenameCreator
    ): FilenameCreator

    @Singleton
    @Binds
    fun randomStringGenerator(
        impl: AndroidRandomStringGenerator
    ): RandomStringGenerator

    @Singleton
    @Binds
    fun service(
        impl: AndroidKeepAliveService
    ): KeepAliveService

    @Singleton
    @Binds
    fun history(
        impl: AppHistoryRepositoryImpl
    ): AppHistoryRepository

    companion object {
        @Singleton
        @Provides
        fun provideMetadata(
            impl: AndroidFileController
        ): MetadataProvider = impl.toMetadataProvider()
    }

}