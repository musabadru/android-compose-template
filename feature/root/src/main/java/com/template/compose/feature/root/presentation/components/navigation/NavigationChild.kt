package com.template.compose.feature.root.presentation.components.navigation

import androidx.compose.runtime.Composable
import com.template.compose.feature.easter_egg.presentation.EasterEggContent
import com.template.compose.feature.easter_egg.presentation.screenLogic.EasterEggComponent
import com.template.compose.feature.help.presentation.HelpContent
import com.template.compose.feature.help.presentation.screenLogic.HelpComponent
import com.template.compose.feature.main.presentation.MainContent
import com.template.compose.feature.main.presentation.screenLogic.MainComponent
import com.template.compose.feature.settings.presentation.SettingsContent
import com.template.compose.feature.settings.presentation.screenLogic.SettingsComponent

internal sealed interface NavigationChild {

    @Composable
    fun Content()

    class Main(private val component: MainComponent) : NavigationChild {
        @Composable
        override fun Content() = MainContent(component)
    }

    class Settings(private val component: SettingsComponent) : NavigationChild {
        @Composable
        override fun Content() = SettingsContent(component)
    }

    class Help(private val component: HelpComponent) : NavigationChild {
        @Composable
        override fun Content() = HelpContent(component)
    }

    class EasterEgg(private val component: EasterEggComponent) : NavigationChild {
        @Composable
        override fun Content() = EasterEggContent(component)
    }
}
