
package com.template.compose.feature.settings.presentation.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import com.template.compose.core.resources.Icons
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.template.compose.core.domain.image.model.ImageScaleMode
import com.template.compose.core.domain.image.model.ScaleColorSpace
import com.template.compose.core.resources.R
import com.template.compose.core.resources.icons.Palette
import com.template.compose.core.settings.presentation.provider.LocalSettingsState
import com.template.compose.core.ui.widget.controls.selection.DataSelector
import com.template.compose.core.ui.widget.controls.selection.title
import com.template.compose.core.ui.widget.modifier.ShapeDefaults

@Composable
fun DefaultColorSpaceSettingItem(
    onValueChange: (ImageScaleMode) -> Unit,
    shape: Shape = ShapeDefaults.center,
    modifier: Modifier = Modifier.padding(horizontal = 8.dp)
) {
    val settingsState = LocalSettingsState.current

    AnimatedVisibility(
        visible = settingsState.defaultImageScaleMode != ImageScaleMode.Base,
        modifier = Modifier.fillMaxWidth()
    ) {
        val items = remember {
            ScaleColorSpace.entries
        }
        DataSelector(
            value = settingsState.defaultImageScaleMode.scaleColorSpace,
            onValueChange = {
                onValueChange(
                    settingsState.defaultImageScaleMode.copy(it)
                )
            },
            initialExpanded = true,
            spanCount = 2,
            entries = items,
            title = stringResource(R.string.tag_color_space),
            titleIcon = Icons.Outlined.Palette,
            itemContentText = { it.title },
            containerColor = Color.Unspecified,
            shape = shape,
            modifier = modifier,
            selectedItemColor = MaterialTheme.colorScheme.secondary
        )
    }
}