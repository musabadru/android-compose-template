
package com.t8rin.imagetoolbox.feature.settings.presentation.components

import androidx.compose.foundation.layout.padding
import com.t8rin.imagetoolbox.core.resources.Icons
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.dp
import com.t8rin.imagetoolbox.core.domain.image.model.ImageFormat
import com.t8rin.imagetoolbox.core.domain.image.model.Quality
import com.t8rin.imagetoolbox.core.resources.icons.ShineDiamond
import com.t8rin.imagetoolbox.core.settings.presentation.provider.LocalSettingsState
import com.t8rin.imagetoolbox.core.ui.widget.controls.selection.QualitySelector
import com.t8rin.imagetoolbox.core.ui.widget.modifier.ShapeDefaults

@Composable
fun DefaultQualitySettingItem(
    onValueChange: (Quality) -> Unit,
    shape: Shape = ShapeDefaults.center,
    modifier: Modifier = Modifier.padding(horizontal = 8.dp)
) {
    val settingsState = LocalSettingsState.current

    var quality by remember {
        mutableStateOf(settingsState.defaultQuality)
    }

    QualitySelector(
        modifier = modifier,
        shape = shape,
        imageFormat = settingsState.defaultImageFormat ?: ImageFormat.Default,
        quality = quality,
        onQualityChange = {
            quality = it
            onValueChange(quality)
        },
        icon = Icons.Outlined.ShineDiamond,
        activeButtonColor = MaterialTheme.colorScheme.surfaceContainerHighest,
        inactiveButtonColor = MaterialTheme.colorScheme.surfaceContainer,
    )
}