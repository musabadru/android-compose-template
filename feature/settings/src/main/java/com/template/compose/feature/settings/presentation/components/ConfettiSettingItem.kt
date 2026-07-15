
package com.template.compose.feature.settings.presentation.components

import androidx.compose.foundation.layout.padding
import com.template.compose.core.resources.Icons
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.template.compose.core.resources.R
import com.template.compose.core.resources.icons.Celebration
import com.template.compose.core.settings.presentation.provider.LocalSettingsState
import com.template.compose.core.ui.utils.helper.AppToastHost
import com.template.compose.core.ui.widget.modifier.ShapeDefaults
import com.template.compose.core.ui.widget.preferences.PreferenceRowSwitch
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun ConfettiSettingItem(
    onClick: () -> Unit,
    shape: Shape = ShapeDefaults.top,
    modifier: Modifier = Modifier.padding(horizontal = 8.dp)
) {
    val scope = rememberCoroutineScope()
    val settingsState = LocalSettingsState.current
    PreferenceRowSwitch(
        modifier = modifier,
        shape = shape,
        title = stringResource(R.string.confetti),
        subtitle = stringResource(R.string.confetti_sub),
        checked = settingsState.isConfettiEnabled,
        onClick = { isEnabled ->
            onClick()
            if (isEnabled) {
                scope.launch {
                    //Wait for setting to be applied
                    delay(200L)
                    AppToastHost.showConfetti()
                }
            }
        },
        startIcon = Icons.Outlined.Celebration
    )
}