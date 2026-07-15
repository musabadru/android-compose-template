
package com.template.compose.feature.settings.presentation.components

import androidx.compose.foundation.layout.padding
import com.template.compose.core.resources.Icons
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.t8rin.colors.util.roundToTwoDigits
import com.template.compose.core.resources.R
import com.template.compose.core.resources.icons.Exercise
import com.template.compose.core.settings.presentation.provider.LocalSettingsState
import com.template.compose.core.ui.widget.enhanced.EnhancedSliderItem
import com.template.compose.core.ui.widget.modifier.ShapeDefaults


@Composable
fun ConfettiHarmonizationLevelSettingItem(
    onValueChange: (Float) -> Unit,
    shape: Shape = ShapeDefaults.center,
    modifier: Modifier = Modifier
        .padding(horizontal = 8.dp)
) {
    val settingsState = LocalSettingsState.current
    var value by remember {
        mutableFloatStateOf(settingsState.confettiHarmonizationLevel)
    }

    EnhancedSliderItem(
        modifier = modifier,
        shape = shape,
        value = value,
        title = stringResource(R.string.harmonization_level),
        enabled = settingsState.isConfettiEnabled,
        icon = Icons.Outlined.Exercise,
        onValueChange = {
            value = it.roundToTwoDigits()
            onValueChange(value)
        },
        internalStateTransformation = {
            it.roundToTwoDigits()
        },
        valueRange = 0f..1f
    )
}