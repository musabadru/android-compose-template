
package com.template.compose.feature.settings.presentation.components

import androidx.compose.foundation.layout.padding
import com.template.compose.core.resources.Icons
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.t8rin.colors.util.roundToTwoDigits
import com.template.compose.core.resources.R
import com.template.compose.core.resources.icons.Percent
import com.template.compose.core.settings.domain.model.ShapeType
import com.template.compose.core.settings.presentation.provider.LocalSettingsState
import com.template.compose.core.settings.presentation.provider.LocalSimpleSettingsInteractor
import com.template.compose.core.ui.widget.enhanced.EnhancedSliderItem
import com.template.compose.core.ui.widget.modifier.ShapeDefaults
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.drop

@Composable
fun CornersSizeSettingItem(
    onValueChange: (ShapeType) -> Unit,
    shape: Shape = ShapeDefaults.center,
    modifier: Modifier = Modifier
        .padding(horizontal = 8.dp)
) {
    val settingsState = LocalSettingsState.current
    val settingsInteractor = LocalSimpleSettingsInteractor.current

    var value by remember {
        mutableFloatStateOf(settingsState.shapesType.strength)
    }

    var isSwapped by rememberSaveable {
        mutableStateOf(false)
    }
    var trigger by remember {
        mutableIntStateOf(0)
    }

    LaunchedEffect(settingsState.shapesType) {
        snapshotFlow { trigger }
            .drop(1)
            .collectLatest {
                if (settingsState.shapesType is ShapeType.Smooth && settingsState.drawContainerShadows && value > 1f) {
                    settingsInteractor.setBorderWidth(0.2f)
                    isSwapped = true
                } else if (isSwapped && settingsState.borderWidth.value == 0.2f) {
                    settingsInteractor.setBorderWidth(0f)
                    isSwapped = false
                }
                onValueChange(settingsState.shapesType.copy(value))
            }
    }

    EnhancedSliderItem(
        modifier = modifier,
        shape = shape,
        value = value,
        title = stringResource(R.string.corners_size),
        icon = Icons.Rounded.Percent,
        onValueChange = {
            value = it.roundToTwoDigits()
        },
        onValueChangeFinished = {
            trigger++
        },
        internalStateTransformation = {
            it.roundToTwoDigits()
        },
        valueRange = 0f..2f
    )
}