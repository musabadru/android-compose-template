
package com.t8rin.imagetoolbox.core.domain.image.model

import com.t8rin.imagetoolbox.core.domain.model.ColorModel

data class ImageExportProfiles(
    val presets: List<ImageExportProfile> = emptyList()
)

data class ImageExportProfile(
    val name: String = "",
    val imageInfo: ImageInfo = ImageInfo(),
    val preset: Preset = Preset.None,
    val keepExif: Boolean? = null,
    val backgroundColorForNoAlphaFormats: Int? = null,
    val version: Int = 1
) {

    fun toImageInfo(current: ImageInfo): ImageInfo = imageInfo.copy(
        width = if (preset.isEmpty()) imageInfo.width else current.width,
        height = if (preset.isEmpty()) imageInfo.height else current.height,
        quality = imageInfo.quality.coerceIn(imageInfo.imageFormat),
        originalUri = current.originalUri,
        sizeInBytes = 0
    )

    fun applyExportSettingsTo(imageInfo: ImageInfo): ImageInfo = imageInfo.copy(
        imageFormat = this.imageInfo.imageFormat,
        quality = this.imageInfo.quality.coerceIn(this.imageInfo.imageFormat),
        resizeType = this.imageInfo.resizeType,
        imageScaleMode = this.imageInfo.imageScaleMode,
        rotationDegrees = this.imageInfo.rotationDegrees,
        isFlipped = this.imageInfo.isFlipped,
        sizeInBytes = 0
    )

    fun backgroundColorModel(): ColorModel? = backgroundColorForNoAlphaFormats?.let(::ColorModel)

    companion object {
        fun from(
            name: String,
            imageInfo: ImageInfo,
            preset: Preset,
            keepExif: Boolean? = null,
            backgroundColorForNoAlphaFormats: ColorModel? = null
        ): ImageExportProfile = ImageExportProfile(
            name = name.trim(),
            imageInfo = imageInfo.copy(
                originalUri = null,
                sizeInBytes = 0
            ),
            preset = preset,
            keepExif = keepExif,
            backgroundColorForNoAlphaFormats = backgroundColorForNoAlphaFormats?.colorInt
        )
    }
}
