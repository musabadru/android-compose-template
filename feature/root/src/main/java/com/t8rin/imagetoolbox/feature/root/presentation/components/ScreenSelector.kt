
package com.t8rin.imagetoolbox.feature.root.presentation.components

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import com.arkivanov.decompose.extensions.compose.stack.Children
import com.arkivanov.decompose.extensions.compose.subscribeAsState
import com.t8rin.imagetoolbox.core.ui.utils.animation.toolboxPredictiveBackAnimation
import com.t8rin.imagetoolbox.core.ui.utils.provider.LocalCurrentScreen
import com.t8rin.imagetoolbox.feature.root.presentation.components.utils.ResetThemeOnGoBack
import com.t8rin.imagetoolbox.feature.root.presentation.components.utils.ScreenBasedMaxBrightnessEnforcement
import com.t8rin.imagetoolbox.feature.root.presentation.screenLogic.RootComponent

@Composable
internal fun ScreenSelector(
    component: RootComponent
) {
    ResetThemeOnGoBack(component)

    val childStack by component.childStack.subscribeAsState()
    val currentScreen = LocalCurrentScreen.current

    SettingsBackdropWrapper(
        currentScreen = currentScreen,
        concealBackdropFlow = component.concealBackdropFlow,
        settingsComponent = component.settingsComponent,
        children = {
            Children(
                stack = childStack,
                modifier = Modifier.fillMaxSize(),
                animation = remember(component) {
                    toolboxPredictiveBackAnimation(
                        backHandler = component.backHandler,
                        onBack = component::navigateBack
                    )
                },
                content = { child ->
                    child.instance.Content()
                }
            )
        }
    )

    ScreenBasedMaxBrightnessEnforcement(currentScreen)
}