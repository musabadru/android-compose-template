
package com.template.compose.feature.settings.presentation.components

import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.template.compose.core.resources.Icons
import com.template.compose.core.resources.R
import com.template.compose.core.resources.icons.LastPage
import com.template.compose.core.settings.presentation.provider.LocalSettingsState
import com.template.compose.core.ui.widget.modifier.ShapeDefaults
import com.template.compose.core.ui.widget.preferences.PreferenceRowSwitch

@Composable
fun ShowFavoriteAsLastSettingItem(
    onClick: () -> Unit,
    shape: Shape = ShapeDefaults.bottom,
    modifier: Modifier = Modifier.padding(horizontal = 8.dp)
) {
    val settingsState = LocalSettingsState.current
    PreferenceRowSwitch(
        shape = shape,
        modifier = modifier,
        enabled = settingsState.showFavoriteToolsInGroupedMode || !settingsState.groupOptionsByTypes,
        startIcon = Icons.Outlined.LastPage,
        title = stringResource(R.string.show_favorite_as_last),
        subtitle = stringResource(R.string.show_favorite_as_last_sub),
        checked = settingsState.showFavoriteAsLast,
        onClick = {
            onClick()
        }
    )
}