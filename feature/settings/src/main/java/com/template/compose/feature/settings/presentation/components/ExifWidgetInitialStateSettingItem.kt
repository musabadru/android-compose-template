
package com.template.compose.feature.settings.presentation.components

import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.template.compose.core.resources.Icons
import com.template.compose.core.resources.R
import com.template.compose.core.resources.icons.DataSaverOff
import com.template.compose.core.settings.presentation.provider.LocalSettingsState
import com.template.compose.core.ui.widget.modifier.ShapeDefaults
import com.template.compose.core.ui.widget.preferences.PreferenceRowSwitch

@Composable
fun ExifWidgetInitialStateSettingItem(
    onClick: () -> Unit,
    shape: Shape = ShapeDefaults.center,
    modifier: Modifier = Modifier.padding(horizontal = 8.dp)
) {
    val settingsState = LocalSettingsState.current
    PreferenceRowSwitch(
        modifier = modifier,
        shape = shape,
        title = stringResource(R.string.force_exif_widget_initial_value),
        subtitle = stringResource(R.string.force_exif_widget_initial_value_sub),
        checked = settingsState.exifWidgetInitialState,
        enabled = !settingsState.isAlwaysClearExif,
        onClick = {
            onClick()
        },
        startIcon = Icons.Rounded.DataSaverOff
    )
}