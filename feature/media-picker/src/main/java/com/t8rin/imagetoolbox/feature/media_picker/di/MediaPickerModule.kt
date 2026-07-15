
package com.t8rin.imagetoolbox.feature.media_picker.di

import com.t8rin.imagetoolbox.feature.media_picker.data.AndroidMediaRetriever
import com.t8rin.imagetoolbox.feature.media_picker.domain.MediaRetriever
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal interface MediaPickerModule {

    @Binds
    @Singleton
    fun mediaRetriever(
        impl: AndroidMediaRetriever
    ): MediaRetriever

}