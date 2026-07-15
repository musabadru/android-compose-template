
package com.template.compose.feature.settings.presentation.components

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.template.compose.core.resources.Icons
import com.template.compose.core.resources.icons.RadioButtonChecked
import com.template.compose.core.resources.icons.RadioButtonUnchecked
import com.template.compose.core.resources.utils.animation.animateColorAsState
import com.template.compose.core.settings.presentation.model.PicturePickerMode
import com.template.compose.core.settings.presentation.provider.LocalSettingsState
import com.template.compose.core.ui.theme.takeColorFromScheme
import com.template.compose.core.ui.utils.provider.SafeLocalContainerColor
import com.template.compose.core.ui.widget.modifier.ShapeDefaults
import com.template.compose.core.ui.widget.preferences.PreferenceItem

@Composable
fun ImagePickerModeSettingItemGroup(
    onValueChange: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val settingsState = LocalSettingsState.current
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        val data = remember {
            PicturePickerMode.entries
        }

        data.forEachIndexed { index, mode ->
            val selected = settingsState.picturePickerMode.ordinal == mode.ordinal

            val shape = ShapeDefaults.byIndex(
                index = index,
                size = data.size
            )
            PreferenceItem(
                shape = shape,
                onClick = { onValueChange(mode.ordinal) },
                title = stringResource(mode.title),
                startIcon = mode.icon,
                subtitle = stringResource(mode.subtitle),
                containerColor = takeColorFromScheme {
                    if (selected) secondaryContainer.copy(0.7f)
                    else SafeLocalContainerColor
                },
                contentColor = takeColorFromScheme {
                    if (selected) onSecondaryContainer
                    else MaterialTheme.colorScheme.onBackground
                },
                endIcon = if (selected) {
                    Icons.Rounded.RadioButtonChecked
                } else {
                    Icons.Rounded.RadioButtonUnchecked
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp)
                    .border(
                        width = settingsState.borderWidth,
                        color = animateColorAsState(
                            if (selected) {
                                MaterialTheme.colorScheme.onSecondaryContainer.copy(0.5f)
                            } else Color.Transparent
                        ).value,
                        shape = shape
                    )
            )
        }
    }
}