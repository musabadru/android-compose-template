
package com.t8rin.imagetoolbox.core.settings.domain

import com.t8rin.imagetoolbox.core.domain.model.ColorModel
import com.t8rin.imagetoolbox.core.domain.model.DomainAspectRatio
import com.t8rin.imagetoolbox.core.settings.domain.model.OneTimeSaveLocation

interface SimpleSettingsInteractor {

    suspend fun toggleMagnifierEnabled()

    suspend fun toggleCropOverlayDraggable()

    suspend fun setOneTimeSaveLocations(value: List<OneTimeSaveLocation>)

    suspend fun toggleRecentColor(
        color: ColorModel,
        forceExclude: Boolean = false
    )

    suspend fun toggleFavoriteColor(
        color: ColorModel,
        forceExclude: Boolean = true
    )

    fun isInstalledFromPlayStore(): Boolean

    suspend fun toggleSettingsGroupVisibility(
        key: Int,
        value: Boolean
    )

    suspend fun clearRecentColors()

    suspend fun updateFavoriteColors(
        colors: List<ColorModel>
    )

    suspend fun setBackgroundColorForNoAlphaFormats(
        color: ColorModel
    )

    suspend fun setAspectRatios(aspectRatios: List<DomainAspectRatio.Custom>)

    suspend fun toggleCustomAsciiGradient(gradient: String)

    suspend fun toggleOverwriteFiles()

    suspend fun toggleSaveToOriginalFolder()

    suspend fun toggleDeleteOriginalsAfterSave()

    suspend fun setSpotHealMode(mode: Int)

    suspend fun setBorderWidth(width: Float)

}