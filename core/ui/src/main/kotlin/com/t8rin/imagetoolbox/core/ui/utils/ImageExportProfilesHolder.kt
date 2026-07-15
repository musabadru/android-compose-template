
package com.t8rin.imagetoolbox.core.ui.utils

import android.net.Uri
import androidx.compose.runtime.Stable
import com.t8rin.imagetoolbox.core.domain.image.ImageExportProfilesUseCase
import com.t8rin.imagetoolbox.core.domain.image.model.ImageExportProfile
import com.t8rin.imagetoolbox.core.domain.image.model.Preset
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@Stable
interface ImageExportProfilesHolder {

    val imageProfiles: StateFlow<List<ImageExportProfile>>

    val currentProfileKeepExif: Boolean?
        get() = null

    fun updateProfile(profile: Preset)

    fun applyProfile(profile: ImageExportProfile)

    fun saveProfile(name: String)

    fun deleteProfile(profile: ImageExportProfile)

    fun exportProfile(
        preset: ImageExportProfile,
        uri: Uri
    )

    fun shareProfile(preset: ImageExportProfile)

    fun importProfile(uri: Uri)

    companion object {
        operator fun invoke(
            imageExportProfilesUseCase: ImageExportProfilesUseCase,
            componentScope: CoroutineScope
        ): ImageExportProfilesHolder = ImageExportProfilesHolderImpl(
            imageExportProfilesUseCase = imageExportProfilesUseCase,
            componentScope = componentScope
        )
    }

}

private class ImageExportProfilesHolderImpl(
    private val imageExportProfilesUseCase: ImageExportProfilesUseCase,
    private val componentScope: CoroutineScope
) : ImageExportProfilesHolder {

    override val imageProfiles: StateFlow<List<ImageExportProfile>> =
        imageExportProfilesUseCase.profiles
        .stateIn(componentScope, SharingStarted.Eagerly, emptyList())

    override fun updateProfile(profile: Preset) = Unit

    override fun applyProfile(profile: ImageExportProfile) = Unit

    override fun saveProfile(name: String) = Unit

    override fun deleteProfile(profile: ImageExportProfile) {
        componentScope.launch {
            imageExportProfilesUseCase.delete(profile)
        }
    }

    override fun exportProfile(
        preset: ImageExportProfile,
        uri: Uri
    ) {
        componentScope.launch {
            imageExportProfilesUseCase.export(
                profile = preset,
                uri = uri.toString()
            )
        }
    }

    override fun shareProfile(preset: ImageExportProfile) {
        componentScope.launch {
            imageExportProfilesUseCase.share(preset)
        }
    }

    override fun importProfile(uri: Uri) {
        componentScope.launch {
            imageExportProfilesUseCase.importProfile(uri.toString())
        }
    }

}
