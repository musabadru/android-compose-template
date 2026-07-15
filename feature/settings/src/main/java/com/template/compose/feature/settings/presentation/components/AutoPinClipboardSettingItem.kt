
package com.template.compose.feature.settings.presentation.components

import androidx.compose.foundation.layout.padding
import com.template.compose.core.resources.Icons
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.template.compose.core.resources.R
import com.template.compose.core.resources.icons.PushPin
import com.template.compose.core.settings.domain.model.CopyToClipboardMode
import com.template.compose.core.settings.presentation.provider.LocalSettingsState
import com.template.compose.core.ui.widget.modifier.ShapeDefaults
import com.template.compose.core.ui.widget.preferences.PreferenceRowSwitch


@Composable
fun AutoPinClipboardSettingItem(
    onClick: (Boolean) -> Unit,
    shape: Shape = ShapeDefaults.top,
    modifier: Modifier = Modifier.padding(horizontal = 8.dp)
) {
    val settingsState = LocalSettingsState.current
    PreferenceRowSwitch(
        modifier = modifier,
        shape = shape,
        title = stringResource(R.string.auto_pin),
        subtitle = stringResource(R.string.auto_pin_sub),
        checked = settingsState.copyToClipboardMode is CopyToClipboardMode.Enabled,
        onClick = onClick,
        startIcon = Icons.Outlined.PushPin
    )
}