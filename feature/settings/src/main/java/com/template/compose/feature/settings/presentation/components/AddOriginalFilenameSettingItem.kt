
package com.template.compose.feature.settings.presentation.components

import androidx.compose.foundation.layout.padding
import com.template.compose.core.resources.Icons
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.template.compose.core.resources.R
import com.template.compose.core.resources.icons.Difference
import com.template.compose.core.settings.domain.model.FilenameBehavior
import com.template.compose.core.settings.presentation.provider.LocalSettingsState
import com.template.compose.core.ui.widget.modifier.ShapeDefaults
import com.template.compose.core.ui.widget.preferences.PreferenceRowSwitch

@Composable
fun AddOriginalFilenameSettingItem(
    onClick: () -> Unit,
    shape: Shape = ShapeDefaults.center,
    modifier: Modifier = Modifier.padding(horizontal = 8.dp)
) {
    val settingsState = LocalSettingsState.current
    PreferenceRowSwitch(
        shape = shape,
        enabled = settingsState.filenameBehavior is FilenameBehavior.None,
        modifier = modifier,
        startIcon = Icons.Outlined.Difference,
        onClick = {
            onClick()
        },
        title = stringResource(R.string.add_original_filename),
        subtitle = stringResource(R.string.add_original_filename_sub),
        checked = settingsState.addOriginalFilename
    )
}