
package com.template.compose.core.data.di

import android.graphics.Bitmap
import com.template.compose.core.data.image.AndroidImageCompressor
import com.template.compose.core.data.image.AndroidImageGetter
import com.template.compose.core.data.image.AndroidImagePreviewCreator
import com.template.compose.core.data.image.AndroidImageScaler
import com.template.compose.core.data.image.AndroidImageTransformer
import com.template.compose.core.data.image.AndroidShareProvider
import com.template.compose.core.data.image.ImageExportProfilesUseCaseImpl
import com.template.compose.core.domain.image.ImageCompressor
import com.template.compose.core.domain.image.ImageExportProfilesUseCase
import com.template.compose.core.domain.image.ImageGetter
import com.template.compose.core.domain.image.ImagePreviewCreator
import com.template.compose.core.domain.image.ImageScaler
import com.template.compose.core.domain.image.ImageShareProvider
import com.template.compose.core.domain.image.ImageTransformer
import com.template.compose.core.domain.image.ShareProvider
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal interface ImageModule {

    @Singleton
    @Binds
    fun provideImageManager(
        transformer: AndroidImageTransformer
    ): ImageTransformer<Bitmap>

    @Singleton
    @Binds
    fun provideImageScaler(
        scaler: AndroidImageScaler
    ): ImageScaler<Bitmap>

    @Singleton
    @Binds
    fun provideImageCompressor(
        compressor: AndroidImageCompressor
    ): ImageCompressor<Bitmap>

    @Singleton
    @Binds
    fun provideImageGetter(
        getter: AndroidImageGetter
    ): ImageGetter<Bitmap>

    @Singleton
    @Binds
    fun provideImagePreviewCreator(
        creator: AndroidImagePreviewCreator
    ): ImagePreviewCreator<Bitmap>

    @Singleton
    @Binds
    fun provideShareProvider(
        provider: AndroidShareProvider
    ): ShareProvider

    @Singleton
    @Binds
    fun provideImageShareProvider(
        provider: AndroidShareProvider
    ): ImageShareProvider<Bitmap>

    @Singleton
    @Binds
    fun provideImageExportProfilesUseCase(
        useCase: ImageExportProfilesUseCaseImpl
    ): ImageExportProfilesUseCase

}