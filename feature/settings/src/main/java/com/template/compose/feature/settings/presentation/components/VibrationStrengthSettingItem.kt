
package com.template.compose.feature.settings.presentation.components

import androidx.compose.foundation.layout.padding
import com.template.compose.core.resources.Icons
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.template.compose.core.resources.R
import com.template.compose.core.resources.icons.Exercise
import com.template.compose.core.settings.presentation.provider.LocalSettingsState
import com.template.compose.core.ui.utils.provider.LocalResourceManager
import com.template.compose.core.ui.widget.enhanced.EnhancedSliderItem
import com.template.compose.core.ui.widget.modifier.ShapeDefaults
import kotlinx.collections.immutable.persistentMapOf
import kotlin.math.roundToInt

@Composable
fun VibrationStrengthSettingItem(
    onValueChange: (Int) -> Unit,
    modifier: Modifier = Modifier
        .padding(horizontal = 8.dp),
    shape: Shape = ShapeDefaults.default
) {
    val settingsState = LocalSettingsState.current
    val resources = LocalResourceManager.current

    EnhancedSliderItem(
        modifier = modifier,
        shape = shape,
        value = settingsState.hapticsStrength,
        title = stringResource(R.string.vibration_strength),
        icon = Icons.Outlined.Exercise,
        onValueChange = {
            onValueChange(it.roundToInt())
        },
        internalStateTransformation = {
            it.roundToInt()
        },
        valueRange = 0f..2f,
        valuesPreviewMapping = remember {
            persistentMapOf(0f to resources.getString(R.string.disabled))
        },
        steps = 1,
        valueTextTapEnabled = false
    )
}