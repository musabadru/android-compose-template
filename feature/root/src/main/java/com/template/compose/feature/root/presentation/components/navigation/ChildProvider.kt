package com.template.compose.feature.root.presentation.components.navigation

import com.arkivanov.decompose.ComponentContext
import com.template.compose.core.ui.utils.navigation.Screen
import com.template.compose.feature.easter_egg.presentation.screenLogic.EasterEggComponent
import com.template.compose.feature.help.presentation.screenLogic.HelpComponent
import com.template.compose.feature.main.presentation.screenLogic.MainComponent
import com.template.compose.feature.root.presentation.components.navigation.NavigationChild.EasterEgg
import com.template.compose.feature.root.presentation.components.navigation.NavigationChild.Help
import com.template.compose.feature.root.presentation.components.navigation.NavigationChild.Main
import com.template.compose.feature.root.presentation.components.navigation.NavigationChild.Settings
import com.template.compose.feature.root.presentation.screenLogic.RootComponent
import com.template.compose.feature.settings.presentation.screenLogic.SettingsComponent
import javax.inject.Inject

internal class ChildProvider @Inject constructor(
    private val mainComponentFactory: MainComponent.Factory,
    private val settingsComponentFactory: SettingsComponent.Factory,
    private val helpComponentFactory: HelpComponent.Factory,
    private val easterEggComponentFactory: EasterEggComponent.Factory,
) {
    fun RootComponent.createChild(
        config: Screen,
        componentContext: ComponentContext
    ): NavigationChild = when (config) {
        Screen.EasterEgg -> EasterEgg(
            easterEggComponentFactory(
                componentContext = componentContext,
                onGoBack = ::navigateBack
            )
        )

        Screen.Main -> Main(
            mainComponentFactory(
                componentContext = componentContext,
                onTryGetUpdate = ::tryGetUpdate,
                onGetClipList = ::updateUris,
                onNavigate = ::navigateToNew,
                isUpdateAvailable = isUpdateAvailable
            )
        )

        is Screen.Settings -> Settings(
            settingsComponentFactory(
                componentContext = componentContext,
                onTryGetUpdate = ::tryGetUpdate,
                onNavigate = ::navigateToNew,
                isUpdateAvailable = isUpdateAvailable,
                onGoBack = ::navigateBack,
                initialSearchQuery = config.searchQuery,
                targetSetting = config.targetSetting
            )
        )

        is Screen.Help -> Help(
            helpComponentFactory(
                componentContext = componentContext,
                initialCategory = config.categoryName,
                initialTipId = config.tipId,
                onGoBack = ::navigateBack,
                onNavigate = ::navigateTo
            )
        )
    }
}
