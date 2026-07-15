
package com.t8rin.imagetoolbox.feature.media_picker.domain

import com.t8rin.imagetoolbox.feature.media_picker.domain.model.Album
import com.t8rin.imagetoolbox.feature.media_picker.domain.model.AllowedMedia
import com.t8rin.imagetoolbox.feature.media_picker.domain.model.Media
import kotlinx.coroutines.flow.Flow

interface MediaRetriever {

    fun getAlbumsWithType(
        allowedMedia: AllowedMedia
    ): Flow<Result<List<Album>>>

    fun mediaFlowWithType(
        albumId: Long,
        allowedMedia: AllowedMedia
    ): Flow<Result<List<Media>>>

    fun getMediaByAlbumIdWithType(
        albumId: Long,
        allowedMedia: AllowedMedia
    ): Flow<Result<List<Media>>>

    fun getMediaByType(
        allowedMedia: AllowedMedia
    ): Flow<Result<List<Media>>>

}