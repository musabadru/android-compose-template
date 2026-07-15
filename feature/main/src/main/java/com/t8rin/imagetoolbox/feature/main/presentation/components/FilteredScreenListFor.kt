
package com.t8rin.imagetoolbox.feature.main.presentation.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import com.t8rin.imagetoolbox.core.settings.presentation.provider.LocalSettingsState
import com.t8rin.imagetoolbox.core.ui.utils.navigation.Screen
import com.t8rin.imagetoolbox.core.ui.utils.navigation.matchesSearchQuery

@Composable
internal fun filteredScreenListFor(
    screenSearchKeyword: String,
    selectedNavigationItem: Int,
    showScreenSearch: Boolean
): State<List<Screen>> {
    val settingsState = LocalSettingsState.current
    val canSearchScreens = settingsState.screensSearchEnabled

    val screenList by remember(settingsState.screenList) {
        derivedStateOf {
            settingsState.screenList.mapNotNull {
                Screen.entries.find { s -> s.id == it }
            }.takeIf { it.isNotEmpty() } ?: Screen.entries
        }
    }

    return remember(
        settingsState.groupOptionsByTypes,
        settingsState.showFavoriteToolsInGroupedMode,
        settingsState.showFavoriteAsLast,
        settingsState.favoriteScreenList,
        screenSearchKeyword,
        screenList,
        selectedNavigationItem,
        showScreenSearch
    ) {
        derivedStateOf {
            when {
                settingsState.groupOptionsByTypes && (screenSearchKeyword.isEmpty() && !showScreenSearch) -> {
                    val favoriteIndex = if (settingsState.showFavoriteAsLast) {
                        Screen.typedEntries.size
                    } else {
                        0
                    }
                    val screenGroupIndex = if (
                        settingsState.showFavoriteToolsInGroupedMode &&
                        !settingsState.showFavoriteAsLast
                    ) {
                        selectedNavigationItem - 1
                    } else {
                        selectedNavigationItem
                    }

                    if (
                        settingsState.showFavoriteToolsInGroupedMode &&
                        selectedNavigationItem == favoriteIndex
                    ) {
                        screenList.filter {
                            it.id in settingsState.favoriteScreenList
                        }
                    } else {
                        Screen.typedEntries.getOrNull(screenGroupIndex)?.entries.orEmpty()
                    }
                }

                !settingsState.groupOptionsByTypes && (screenSearchKeyword.isEmpty() && !showScreenSearch) -> {
                    val favoriteIndex = if (settingsState.showFavoriteAsLast) 1 else 0
                    if (selectedNavigationItem == favoriteIndex) {
                        screenList.filter {
                            it.id in settingsState.favoriteScreenList
                        }
                    } else screenList
                }

                else -> screenList
            }.let { screens ->
                if (screenSearchKeyword.isNotEmpty() && canSearchScreens) {
                    screens.filter {
                        it.matchesSearchQuery(screenSearchKeyword)
                    }
                } else screens
            }
        }
    }
}