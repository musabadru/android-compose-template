
package com.template.compose.feature.root.presentation.components.utils

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import com.t8rin.dynamic.theme.LocalDynamicThemeState
import com.template.compose.core.settings.presentation.provider.rememberAppColorTuple
import com.template.compose.feature.root.presentation.screenLogic.RootComponent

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