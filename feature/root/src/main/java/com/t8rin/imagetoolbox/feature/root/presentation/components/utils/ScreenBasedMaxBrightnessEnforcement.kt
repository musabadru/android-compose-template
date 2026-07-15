
package com.t8rin.imagetoolbox.feature.root.presentation.components.utils

import android.view.WindowManager
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.ui.util.fastAny
import com.t8rin.imagetoolbox.core.settings.presentation.provider.LocalSettingsState
import com.t8rin.imagetoolbox.core.ui.utils.navigation.Screen
import com.t8rin.imagetoolbox.core.ui.utils.provider.LocalComponentActivity

@Composable
internal fun ScreenBasedMaxBrightnessEnforcement(
    currentScreen: Screen?
) {
    val context = LocalComponentActivity.current

    val listToForceBrightness = LocalSettingsState.current.screenListWithMaxBrightnessEnforcement

    DisposableEffect(currentScreen) {
        if (listToForceBrightness.fastAny { it == currentScreen?.id }) {
            context.window.apply {
                attributes.apply {
                    screenBrightness = WindowManager.LayoutParams.BRIGHTNESS_OVERRIDE_FULL
                }
                addFlags(WindowManager.LayoutParams.SCREEN_BRIGHTNESS_CHANGED)
            }
        }
        onDispose {
            context.window.apply {
                attributes.apply {
                    screenBrightness = WindowManager.LayoutParams.BRIGHTNESS_OVERRIDE_NONE
                }
                addFlags(WindowManager.LayoutParams.SCREEN_BRIGHTNESS_CHANGED)
            }
        }
    }
}