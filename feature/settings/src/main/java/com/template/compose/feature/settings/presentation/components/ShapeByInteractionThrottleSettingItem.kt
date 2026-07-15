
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
import com.template.compose.core.resources.icons.Timelapse
import com.template.compose.core.settings.presentation.provider.LocalSettingsState
import com.template.compose.core.ui.widget.enhanced.EnhancedSliderItem
import com.template.compose.core.ui.widget.modifier.ShapeDefaults
import kotlin.math.roundToInt
import kotlin.math.roundToLong

@Composable
fun ShapeByInteractionThrottleSettingItem(
    onValueChange: (Long) -> Unit,
    shape: Shape = ShapeDefaults.center,
    modifier: Modifier = Modifier.padding(horizontal = 8.dp)
) {
    val settingsState = LocalSettingsState.current
    var value by remember(settingsState.shapeByInteractionThrottle) {
        mutableFloatStateOf(settingsState.shapeByInteractionThrottle.toFloat())
    }

    EnhancedSliderItem(
        modifier = modifier,
        shape = shape,
        valueSuffix = " ms",
        value = value,
        title = stringResource(R.string.shape_by_interaction_throttle),
        icon = Icons.Outlined.Timelapse,
        onValueChange = {
            value = it.roundToInt().toFloat()
        },
        onValueChangeFinished = {
            onValueChange(value.roundToLong())
        },
        internalStateTransformation = {
            it.roundToInt()
        },
        valueRange = 0f..500f
    )
}