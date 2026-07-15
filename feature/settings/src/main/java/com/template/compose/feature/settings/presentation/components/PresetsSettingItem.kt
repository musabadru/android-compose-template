
package com.template.compose.feature.settings.presentation.components

import androidx.compose.foundation.layout.padding
import com.template.compose.core.resources.Icons
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.template.compose.core.resources.R
import com.template.compose.core.resources.icons.HashTag
import com.template.compose.core.resources.icons.MiniEdit
import com.template.compose.core.settings.presentation.provider.LocalEditPresetsController
import com.template.compose.core.settings.presentation.provider.LocalSettingsState
import com.template.compose.core.ui.widget.modifier.ShapeDefaults
import com.template.compose.core.ui.widget.preferences.PreferenceItem

@Composable
fun PresetsSettingItem(
    shape: Shape = ShapeDefaults.top,
    modifier: Modifier = Modifier.padding(horizontal = 8.dp)
) {
    val editPresetsController = LocalEditPresetsController.current
    val settingsState = LocalSettingsState.current
    PreferenceItem(
        shape = shape,
        onClick = editPresetsController::open,
        title = stringResource(R.string.values),
        subtitle = settingsState.presets.joinToString(", "),
        startIcon = Icons.Rounded.HashTag,
        endIcon = Icons.Rounded.MiniEdit,
        modifier = modifier
    )
}