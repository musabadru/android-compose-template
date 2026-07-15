
package com.t8rin.imagetoolbox.core.ui.widget.color_picker

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun ColorSelection(
    value: Color,
    onValueChange: (Color) -> Unit,
    withAlpha: Boolean = false,
    infoContainerColor: Color = Color.Unspecified,
) {
    Column {
        ColorInfo(
            color = value.let {
                if (withAlpha) it else it.copy(1f)
            },
            onColorChange = onValueChange,
            infoContainerColor = infoContainerColor
        )
        Spacer(Modifier.height(16.dp))
        ColorPicker(
            onColorSelected = onValueChange,
            selectedColor = value,
            containerColor = infoContainerColor,
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp),
            hueSliderConfig = HueSliderThumbConfig(
                withAlpha = withAlpha
            )
        )
        Spacer(Modifier.height(16.dp))
    }
}