
package com.template.compose.feature.settings.presentation.components

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import com.template.compose.core.resources.Icons
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.template.compose.core.domain.image.model.ImageFormat
import com.template.compose.core.resources.R
import com.template.compose.core.resources.icons.Png
import com.template.compose.core.settings.presentation.provider.LocalSettingsState
import com.template.compose.core.ui.widget.controls.selection.ImageFormatSelector
import com.template.compose.core.ui.widget.icon_shape.IconShapeContainer
import com.template.compose.core.ui.widget.modifier.ShapeDefaults
import com.template.compose.core.ui.widget.preferences.PreferenceItemDefaults

@Composable
fun DefaultImageFormatSettingItem(
    onValueChange: (ImageFormat?) -> Unit,
    shape: Shape = ShapeDefaults.center,
    modifier: Modifier = Modifier.padding(horizontal = 8.dp)
) {
    val settingsState = LocalSettingsState.current

    ImageFormatSelector(
        modifier = modifier,
        shape = shape,
        quality = settingsState.defaultQuality,
        backgroundColor = Color.Unspecified,
        value = settingsState.defaultImageFormat,
        onValueChange = onValueChange,
        enableItemsCardBackground = false,
        onAutoClick = { onValueChange(null) },
        title = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp)
                    .padding(top = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconShapeContainer(
                    content = {
                        Icon(
                            imageVector = Icons.Outlined.Png,
                            contentDescription = null
                        )
                    }
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = stringResource(R.string.image_format),
                    style = PreferenceItemDefaults.TitleFontStyle,
                    modifier = Modifier.weight(1f, false)
                )
            }
        }
    )
}