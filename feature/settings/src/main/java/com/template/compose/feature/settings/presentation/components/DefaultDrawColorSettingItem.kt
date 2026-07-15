
package com.template.compose.feature.settings.presentation.components

import androidx.compose.foundation.layout.padding
import com.template.compose.core.resources.Icons
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.template.compose.core.domain.model.ColorModel
import com.template.compose.core.resources.R
import com.template.compose.core.resources.icons.BrushColor
import com.template.compose.core.settings.presentation.provider.LocalSettingsState
import com.template.compose.core.ui.utils.helper.toModel
import com.template.compose.core.ui.widget.color_picker.ColorSelectionRowDefaults
import com.template.compose.core.ui.widget.controls.selection.ColorRowSelector
import com.template.compose.core.ui.widget.modifier.ShapeDefaults
import com.template.compose.core.ui.widget.modifier.container

@Composable
fun DefaultDrawColorSettingItem(
    onValueChange: (ColorModel) -> Unit,
    shape: Shape = ShapeDefaults.center,
    modifier: Modifier = Modifier
        .padding(horizontal = 8.dp),
) {
    val settingsState = LocalSettingsState.current

    ColorRowSelector(
        modifier = modifier.container(shape = shape),
        value = settingsState.defaultDrawColor,
        onValueChange = {
            onValueChange(it.toModel())
        },
        icon = Icons.Outlined.BrushColor,
        title = stringResource(R.string.default_draw_color),
        defaultColors = ColorSelectionRowDefaults.colorList
    )
}