
package com.t8rin.imagetoolbox.feature.main.presentation.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.RowScope
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.res.stringResource
import com.t8rin.imagetoolbox.core.resources.Icons
import com.t8rin.imagetoolbox.core.resources.R
import com.t8rin.imagetoolbox.core.resources.icons.Bookmark
import com.t8rin.imagetoolbox.core.ui.utils.navigation.Screen
import com.t8rin.imagetoolbox.core.ui.widget.enhanced.EnhancedNavigationBarItem
import com.t8rin.imagetoolbox.core.ui.widget.enhanced.longPress
import com.t8rin.imagetoolbox.core.ui.widget.modifier.drawHorizontalStroke
import com.t8rin.imagetoolbox.core.ui.widget.text.marquee

@Composable
internal fun MainNavigationBar(
    selectedIndex: Int,
    showFavorite: Boolean = false,
    showFavoriteAsLast: Boolean = false,
    onValueChange: (Int) -> Unit
) {
    NavigationBar(
        modifier = Modifier.drawHorizontalStroke(top = true)
    ) {
        if (showFavorite && !showFavoriteAsLast) {
            FavoriteNavigationBarItem(
                selected = selectedIndex == 0,
                favoriteIndex = 0,
                onValueChange = onValueChange
            )
        }

        Screen.typedEntries.forEachIndexed { index, group ->
            val navigationIndex = if (showFavorite && !showFavoriteAsLast) index + 1 else index
            val selected = navigationIndex == selectedIndex
            val haptics = LocalHapticFeedback.current
            EnhancedNavigationBarItem(
                modifier = Modifier.weight(1f),
                selected = selected,
                onClick = {
                    onValueChange(navigationIndex)
                    haptics.longPress()
                },
                icon = {
                    AnimatedContent(
                        targetState = selected,
                        transitionSpec = {
                            fadeIn() togetherWith fadeOut()
                        }
                    ) { selected ->
                        Icon(
                            imageVector = group.icon(selected),
                            contentDescription = stringResource(group.title)
                        )
                    }
                },
                label = {
                    Text(
                        text = stringResource(group.title),
                        modifier = Modifier.marquee()
                    )
                }
            )
        }
        if (showFavorite && showFavoriteAsLast) {
            val favoriteIndex = Screen.typedEntries.size
            FavoriteNavigationBarItem(
                selected = favoriteIndex == selectedIndex,
                favoriteIndex = favoriteIndex,
                onValueChange = onValueChange
            )
        }
    }
}

@Composable
private fun RowScope.FavoriteNavigationBarItem(
    selected: Boolean,
    favoriteIndex: Int,
    onValueChange: (Int) -> Unit
) {
    val haptics = LocalHapticFeedback.current
    EnhancedNavigationBarItem(
        modifier = Modifier.weight(1f),
        selected = selected,
        onClick = {
            onValueChange(favoriteIndex)
            haptics.longPress()
        },
        icon = {
            AnimatedContent(
                targetState = selected,
                transitionSpec = {
                    fadeIn() togetherWith fadeOut()
                }
            ) { selected ->
                Icon(
                    imageVector = if (selected) {
                        Icons.Rounded.Bookmark
                    } else {
                        Icons.Outlined.Bookmark
                    },
                    contentDescription = stringResource(R.string.favorite)
                )
            }
        },
        label = {
            Text(
                text = stringResource(R.string.favorite),
                modifier = Modifier.marquee()
            )
        }
    )
}