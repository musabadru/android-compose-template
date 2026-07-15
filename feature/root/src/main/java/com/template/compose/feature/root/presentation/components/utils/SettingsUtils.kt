
package com.template.compose.feature.root.presentation.components.utils

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import com.arkivanov.decompose.extensions.compose.subscribeAsState
import com.arkivanov.decompose.router.stack.ChildStack
import com.arkivanov.decompose.value.Value
import com.template.compose.core.settings.domain.model.SettingsState
import com.template.compose.core.settings.presentation.model.UiSettingsState
import com.template.compose.core.settings.presentation.model.toUiState
import com.template.compose.core.ui.utils.navigation.Screen
import com.template.compose.feature.root.presentation.screenLogic.RootComponent
import kotlinx.coroutines.delay

@Composable
internal fun RootComponent.uiSettingsState(): UiSettingsState = settingsState.toUiState(
    randomEmojiKey = childStack.randomEmojiKey()
)

@Composable
internal fun HandleLookForUpdates(component: RootComponent) {
    if (component.settingsState.shouldTryGetUpdate) {
        LaunchedEffect(Unit) {
            delay(500)
            component.tryGetUpdate(
                onNoUpdates = null
            )
        }
    }
}


private val SettingsState.shouldTryGetUpdate: Boolean
    get() = appOpenCount >= 2 && showUpdateDialogOnStartup

@Composable
private fun Value<ChildStack<Screen, *>>.randomEmojiKey(): Any {
    val randomEmojiKey = remember {
        mutableIntStateOf(0)
    }

    val currentDestination = subscribeAsState().value.items
    LaunchedEffect(currentDestination) {
        delay(200L) // Delay for transition
        randomEmojiKey.intValue++
    }

    return randomEmojiKey.intValue
}