
package com.template.compose.feature.settings.presentation.components

import androidx.compose.foundation.layout.padding
import com.template.compose.core.resources.Icons
import com.template.compose.core.resources.icons.Casino
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.template.compose.core.resources.R
import com.template.compose.core.settings.presentation.provider.LocalSettingsState
import com.template.compose.core.ui.utils.helper.AppToastHost
import com.template.compose.core.ui.widget.modifier.ShapeDefaults
import com.template.compose.core.ui.widget.preferences.PreferenceRowSwitch
import com.template.compose.core.utils.getString

@Composable
fun UseRandomEmojisSettingItem(
    onClick: () -> Unit,
    shape: Shape = ShapeDefaults.bottom,
    modifier: Modifier = Modifier.padding(horizontal = 8.dp)
) {
    val settingsState = LocalSettingsState.current

    PreferenceRowSwitch(
        modifier = modifier,
        shape = shape,
        title = stringResource(R.string.random_emojis),
        subtitle = stringResource(R.string.random_emojis_sub),
        checked = settingsState.useRandomEmojis,
        enabled = settingsState.selectedEmoji != null,
        onClick = {
            onClick()
        },
        onDisabledClick = {
            AppToastHost.showToast(
                message = getString(R.string.random_emojis_error),
                icon = Icons.Outlined.Casino
            )
        },
        startIcon = Icons.Outlined.Casino
    )
}