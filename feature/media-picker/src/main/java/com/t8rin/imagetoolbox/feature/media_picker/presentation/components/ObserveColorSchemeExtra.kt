
package com.t8rin.imagetoolbox.feature.media_picker.presentation.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import com.t8rin.dynamic.theme.ColorTuple
import com.t8rin.dynamic.theme.LocalDynamicThemeState
import com.t8rin.imagetoolbox.core.ui.utils.helper.ColorSchemeName
import com.t8rin.imagetoolbox.core.ui.utils.provider.LocalComponentActivity
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
internal fun ObserveColorSchemeExtra() {
    val context = LocalComponentActivity.current
    val dynamicTheme = LocalDynamicThemeState.current

    val scope = rememberCoroutineScope()
    SideEffect {
        context.intent.getIntExtra(ColorSchemeName, Color.Transparent.toArgb()).takeIf {
            it != Color.Transparent.toArgb()
        }?.let {
            scope.launch {
                while (dynamicTheme.colorTuple.value.primary != Color(it)) {
                    dynamicTheme.updateColorTuple(ColorTuple(Color(it)))
                    delay(500L)
                }
            }
        }
    }
}
