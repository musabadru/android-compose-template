
package com.template.compose.feature.settings.presentation.components

import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.template.compose.core.resources.Icons
import com.template.compose.core.resources.R
import com.template.compose.core.resources.icons.MotionPlay
import com.template.compose.core.settings.presentation.provider.LocalSettingsState
import com.template.compose.core.ui.widget.enhanced.EnhancedSliderItem
import com.template.compose.core.ui.widget.modifier.ShapeDefaults
import kotlin.math.roundToInt

@Composable
fun MotionDurationScaleSettingItem(
    onValueChange: (Float) -> Unit,
    shape: Shape = ShapeDefaults.center,
    modifier: Modifier = Modifier.padding(horizontal = 8.dp)
) {
    val settingsState = LocalSettingsState.current
    var value by remember(settingsState.motionDurationScale) {
        mutableFloatStateOf(settingsState.motionDurationScale.roundToStep())
    }

    EnhancedSliderItem(
        modifier = modifier,
        shape = shape,
        value = value,
        title = stringResource(R.string.motion_duration_scale),
        icon = Icons.Outlined.MotionPlay,
        valueSuffix = "x",
        onValueChange = {
            value = it.roundToStep()
        },
        onValueChangeFinished = {
            onValueChange(value)
        },
        internalStateTransformation = {
            it.roundToStep()
        },
        valueRange = 0f..5f,
        steps = 19
    )
}

private fun Float.roundToStep(): Float = (this * 4f).roundToInt() / 4f