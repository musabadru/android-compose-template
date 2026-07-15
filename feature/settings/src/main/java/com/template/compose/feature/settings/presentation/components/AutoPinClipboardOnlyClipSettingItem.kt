
package com.template.compose.feature.settings.presentation.components

import androidx.compose.foundation.layout.padding
import com.template.compose.core.resources.Icons
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.template.compose.core.resources.R
import com.template.compose.core.resources.icons.SaveAs
import com.template.compose.core.settings.domain.model.CopyToClipboardMode
import com.template.compose.core.settings.presentation.provider.LocalSettingsState
import com.template.compose.core.ui.widget.modifier.ShapeDefaults
import com.template.compose.core.ui.widget.preferences.PreferenceRowSwitch


@Composable
fun AutoPinClipboardOnlyClipSettingItem(
    onClick: (Boolean) -> Unit,
    shape: Shape = ShapeDefaults.center,
    modifier: Modifier = Modifier.padding(horizontal = 8.dp)
) {
    val settingsState = LocalSettingsState.current
    PreferenceRowSwitch(
        modifier = modifier,
        enabled = settingsState.copyToClipboardMode is CopyToClipboardMode.Enabled,
        shape = shape,
        title = stringResource(R.string.only_clip),
        subtitle = stringResource(R.string.only_clip_sub),
        checked = settingsState.copyToClipboardMode is CopyToClipboardMode.Enabled.WithoutSaving,
        onClick = onClick,
        startIcon = Icons.Outlined.SaveAs
    )
}