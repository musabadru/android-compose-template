
package com.t8rin.imagetoolbox.core.ui.utils.helper

import android.net.Uri
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.core.net.toUri

data object AppSkippedImagesHost {

    val state = SkippedImagesHostState()

    fun showSkippedImages(
        uris: List<String>
    ) {
        state.showSkippedImages(uris)
    }

    fun dismiss() {
        state.dismiss()
    }

}

@Stable
@Immutable
class SkippedImagesHostState {

    private val skippedImageUrisState = mutableStateOf<List<Uri>>(emptyList())
    val skippedImageUris by skippedImageUrisState

    fun showSkippedImages(
        uris: List<String>
    ) {
        skippedImageUrisState.value = uris
            .filter(String::isNotBlank)
            .distinct()
            .map { it.toUri() }
    }

    fun dismiss() {
        skippedImageUrisState.value = emptyList()
    }

}
