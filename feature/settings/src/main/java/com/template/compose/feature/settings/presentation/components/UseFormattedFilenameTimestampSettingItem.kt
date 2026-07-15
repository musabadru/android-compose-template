
package com.template.compose.feature.settings.presentation.components

import androidx.compose.foundation.layout.padding
import com.template.compose.core.resources.Icons
import com.template.compose.core.resources.icons.Timer
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.template.compose.core.resources.R
import com.template.compose.core.resources.icons.FormatParagraph
import com.template.compose.core.settings.domain.model.FilenameBehavior
import com.template.compose.core.settings.presentation.provider.LocalSettingsState
import com.template.compose.core.ui.utils.helper.AppToastHost
import com.template.compose.core.ui.widget.modifier.ShapeDefaults
import com.template.compose.core.ui.widget.preferences.PreferenceRowSwitch
import com.template.compose.core.utils.getString

@Composable
fun UseFormattedFilenameTimestampSettingItem(
    onClick: () -> Unit,
    shape: Shape = ShapeDefaults.center,
    modifier: Modifier = Modifier.padding(horizontal = 8.dp)
) {
    val settingsState = LocalSettingsState.current

    PreferenceRowSwitch(
        shape = shape,
        modifier = modifier,
        onClick = {
            onClick()
        },
        enabled = settingsState.filenameBehavior is FilenameBehavior.None && settingsState.addTimestampToFilename,
        onDisabledClick = {
            AppToastHost.showToast(
                message = getString(R.string.enable_timestamps_to_format_them),
                icon = Icons.Outlined.Timer
            )
        },
        title = stringResource(R.string.formatted_timestamp),
        subtitle = stringResource(R.string.formatted_timestamp_sub),
        checked = settingsState.useFormattedFilenameTimestamp,
        startIcon = Icons.Rounded.FormatParagraph
    )
}