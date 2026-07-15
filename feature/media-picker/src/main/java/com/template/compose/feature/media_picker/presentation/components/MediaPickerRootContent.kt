
package com.template.compose.feature.media_picker.presentation.components

import android.content.Intent
import androidx.compose.runtime.Composable
import com.template.compose.core.settings.presentation.model.toUiState
import com.template.compose.core.ui.utils.provider.ImageToolboxCompositionLocals
import com.template.compose.core.ui.utils.provider.LocalComponentActivity
import com.template.compose.feature.media_picker.domain.model.AllowedMedia
import com.template.compose.feature.media_picker.presentation.screenLogic.MediaPickerComponent

@Composable
internal fun MediaPickerRootContent(component: MediaPickerComponent) {
    val context = LocalComponentActivity.current

    ImageToolboxCompositionLocals(
        settingsState = component.settingsState.toUiState()
    ) {
        MediaPickerRootContentEmbeddable(
            component = component,
            allowedMedia = context.intent.type.allowedMedia,
            allowMultiple = context.intent.allowMultiple,
            onPicked = context::sendMediaAsResult,
            onBack = context::finish
        )

        ObserveColorSchemeExtra()
    }
}

private val Intent.allowMultiple get() = getBooleanExtra(Intent.EXTRA_ALLOW_MULTIPLE, false)
private val String?.pickImage: Boolean get() = this?.startsWith("image") == true
private val String?.pickVideo: Boolean get() = this?.startsWith("video") == true
private val String?.allowedMedia: AllowedMedia
    get() = if (pickImage) AllowedMedia.Photos(this?.takeLastWhile { it != '/' })
    else if (pickVideo) AllowedMedia.Videos
    else AllowedMedia.Both