
package com.t8rin.imagetoolbox.feature.root.presentation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import com.arkivanov.decompose.extensions.compose.subscribeAsState
import com.t8rin.imagetoolbox.core.ui.utils.provider.ImageToolboxCompositionLocals
import com.t8rin.imagetoolbox.feature.root.presentation.components.FileControllerEventsHandler
import com.t8rin.imagetoolbox.feature.root.presentation.components.RootDialogs
import com.t8rin.imagetoolbox.feature.root.presentation.components.ScreenSelector
import com.t8rin.imagetoolbox.feature.root.presentation.components.utils.uiSettingsState
import com.t8rin.imagetoolbox.feature.root.presentation.screenLogic.RootComponent

@Composable
fun RootContent(
    component: RootComponent
) {
    val stack by component.childStack.subscribeAsState()

    ImageToolboxCompositionLocals(
        settingsState = component.uiSettingsState(),
        currentScreen = stack.items.lastOrNull()?.configuration,
        onNavigate = component::navigateTo
    ) {
        ScreenSelector(component)

        RootDialogs(component)

        FileControllerEventsHandler(component)
    }
}