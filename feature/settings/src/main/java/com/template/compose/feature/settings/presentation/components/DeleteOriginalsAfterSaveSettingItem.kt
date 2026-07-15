
package com.template.compose.feature.settings.presentation.components

import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.template.compose.core.resources.Icons
import com.template.compose.core.resources.R
import com.template.compose.core.resources.icons.Delete
import com.template.compose.core.settings.domain.model.FilenameBehavior
import com.template.compose.core.settings.presentation.provider.LocalSettingsState
import com.template.compose.core.ui.widget.modifier.ShapeDefaults
import com.template.compose.core.ui.widget.preferences.PreferenceRowSwitch

@Composable
fun DeleteOriginalsAfterSaveSettingItem(
    onClick: () -> Unit,
    shape: Shape = ShapeDefaults.default,
    modifier: Modifier = Modifier.padding(horizontal = 8.dp)
) {
    val settingsState = LocalSettingsState.current

    PreferenceRowSwitch(
        shape = shape,
        modifier = modifier,
        onClick = { onClick() },
        enabled = settingsState.filenameBehavior !is FilenameBehavior.Overwrite,
        title = stringResource(R.string.delete_originals_after_save),
        subtitle = stringResource(R.string.delete_originals_after_save_sub),
        checked = settingsState.deleteOriginalsAfterSave,
        startIcon = Icons.Outlined.Delete
    )
}