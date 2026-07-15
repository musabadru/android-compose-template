
package com.t8rin.imagetoolbox.feature.media_picker.domain.model

sealed class AllowedMedia {
    data class Photos(val ext: String?) : AllowedMedia()
    data object Videos : AllowedMedia()
    data object Both : AllowedMedia()
}