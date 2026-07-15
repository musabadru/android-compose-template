
package com.t8rin.imagetoolbox.feature.root.presentation.components.utils

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import com.t8rin.dynamic.theme.LocalDynamicThemeState
import com.t8rin.imagetoolbox.core.settings.presentation.provider.rememberAppColorTuple
import com.t8rin.imagetoolbox.feature.root.presentation.screenLogic.RootComponent

@Composable
internal fun ResetThemeOnGoBack(
    component: RootComponent
) {
    val appColorTuple = rememberAppColorTuple()
    val themeState = LocalDynamicThemeState.current

    DisposableEffect(component, themeState, appColorTuple) {
        val observer = BackEventObserver {
            themeState.updateColorTuple(appColorTuple)
        }

        component.addBackEventsObserver(observer)

        onDispose {
            component.removeBackEventsObserver(observer)
        }
    }
}