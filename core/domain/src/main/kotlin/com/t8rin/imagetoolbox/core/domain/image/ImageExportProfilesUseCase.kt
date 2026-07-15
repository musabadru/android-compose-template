
package com.t8rin.imagetoolbox.core.domain.image

import com.t8rin.imagetoolbox.core.domain.image.model.ImageExportProfile
import kotlinx.coroutines.flow.Flow

interface ImageExportProfilesUseCase {

    val profiles: Flow<List<ImageExportProfile>>

    suspend fun upsert(profile: ImageExportProfile)

    suspend fun delete(profile: ImageExportProfile)

    suspend fun export(
        profile: ImageExportProfile,
        uri: String
    )

    suspend fun share(profile: ImageExportProfile)

    suspend fun importProfile(uri: String)

}
