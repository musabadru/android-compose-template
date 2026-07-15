
package com.template.compose.feature.settings.presentation.components

import androidx.compose.foundation.layout.padding
import com.template.compose.core.resources.Icons
import com.template.compose.core.resources.icons.Fullscreen
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.template.compose.core.resources.R
import com.template.compose.core.settings.presentation.provider.LocalSettingsState
import com.template.compose.core.ui.widget.modifier.ShapeDefaults
import com.template.compose.core.ui.widget.preferences.PreferenceRowSwitch
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun UseFullscreenSettingsSettingItem(
    onClick: () -> Unit,
    onNavigateToSettings: () -> Unit,
    shape: Shape = ShapeDefaults.center,
    modifier: Modifier = Modifier.padding(horizontal = 8.dp)
) {
    val settingsState = LocalSettingsState.current

    PreferenceRowSwitch(
        modifier = modifier,
        shape = shape,
        title = stringResource(R.string.fullscreen_settings),
        subtitle = stringResource(R.string.fullscreen_settings_sub),
        checked = settingsState.useFullscreenSettings,
        onClick = {
            if (it) {
                onNavigateToSettings()
                GlobalScope.launch {
                    delay(1000)
                    onClick()
                }
            } else onClick()
        },
        startIcon = Icons.Rounded.Fullscreen
    )
}