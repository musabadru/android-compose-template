
package com.template.compose.core.ui.widget.controls.selection

import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.res.stringResource
import com.template.compose.core.resources.Icons
import com.template.compose.core.resources.R
import com.template.compose.core.resources.icons.TouchApp
import com.template.compose.core.settings.presentation.provider.LocalSettingsState
import com.template.compose.core.settings.presentation.provider.LocalSimpleSettingsInteractor
import com.template.compose.core.ui.widget.modifier.ShapeDefaults
import com.template.compose.core.ui.widget.preferences.PreferenceRowSwitch
import kotlinx.coroutines.launch

@Composable
fun CropOverlayDraggableSelector(
    modifier: Modifier = Modifier,
    shape: Shape = ShapeDefaults.default,
) {
    val scope = rememberCoroutineScope()
    val settingsState = LocalSettingsState.current
    val settingsInteractor = LocalSimpleSettingsInteractor.current

    PreferenceRowSwitch(
        modifier = modifier,
        shape = shape,
        title = stringResource(R.string.crop_overlay_draggable),
        subtitle = stringResource(R.string.crop_overlay_draggable_sub),
        checked = settingsState.cropOverlayDraggable,
        onClick = {
            scope.launch {
                settingsInteractor.toggleCropOverlayDraggable()
            }
        },
        startIcon = Icons.Outlined.TouchApp
    )
}