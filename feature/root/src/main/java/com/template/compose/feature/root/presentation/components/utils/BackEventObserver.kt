
package com.template.compose.feature.root.presentation.components.utils

import com.template.compose.core.ui.utils.navigation.Screen

fun interface BackEventObserver {
    fun onBack(closedScreen: Screen?)
}