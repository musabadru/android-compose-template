
package com.t8rin.imagetoolbox.feature.settings.presentation.components.additional

import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsDraggedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyItemScope
import com.t8rin.imagetoolbox.core.resources.Icons
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.t8rin.imagetoolbox.core.resources.R
import com.t8rin.imagetoolbox.core.resources.icons.Delete
import com.t8rin.imagetoolbox.core.settings.presentation.model.UiFontFamily
import com.t8rin.imagetoolbox.core.ui.widget.enhanced.hapticsClickable
import com.t8rin.imagetoolbox.core.ui.widget.modifier.ShapeDefaults
import com.t8rin.imagetoolbox.core.ui.widget.modifier.animateShape
import com.t8rin.imagetoolbox.core.ui.widget.modifier.container
import com.t8rin.imagetoolbox.core.ui.widget.other.FontSelectionItem
import com.t8rin.imagetoolbox.core.ui.widget.other.RevealDirection
import com.t8rin.imagetoolbox.core.ui.widget.other.RevealValue
import com.t8rin.imagetoolbox.core.ui.widget.other.SwipeToReveal
import com.t8rin.imagetoolbox.core.ui.widget.other.rememberRevealState
import kotlinx.coroutines.launch

@Composable
internal fun LazyItemScope.FontItem(
    font: UiFontFamily,
    onFontSelected: (UiFontFamily) -> Unit,
    onRemoveFont: (UiFontFamily.Custom) -> Unit
) {
    if (font is UiFontFamily.Custom) {
        val scope = rememberCoroutineScope()
        val state = rememberRevealState()
        val interactionSource = remember {
            MutableInteractionSource()
        }
        val isDragged by interactionSource.collectIsDraggedAsState()
        val shape = animateShape(
            if (isDragged) ShapeDefaults.extraSmall
            else ShapeDefaults.default
        )
        SwipeToReveal(
            state = state,
            modifier = Modifier.animateItem(),
            revealedContentEnd = {
                Box(
                    Modifier
                        .fillMaxSize()
                        .container(
                            color = MaterialTheme.colorScheme.errorContainer,
                            shape = shape,
                            autoShadowElevation = 0.dp,
                            resultPadding = 0.dp
                        )
                        .hapticsClickable {
                            scope.launch {
                                state.animateTo(RevealValue.Default)
                            }
                            onRemoveFont(font)
                        }
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Delete,
                        contentDescription = stringResource(R.string.delete),
                        modifier = Modifier
                            .padding(16.dp)
                            .padding(end = 8.dp)
                            .align(Alignment.CenterEnd),
                        tint = MaterialTheme.colorScheme.onErrorContainer
                    )
                }
            },
            directions = setOf(RevealDirection.EndToStart),
            swipeableContent = {
                FontSelectionItem(
                    font = font,
                    onClick = {
                        onFontSelected(font)
                    },
                    onLongClick = {
                        scope.launch {
                            state.animateTo(RevealValue.FullyRevealedStart)
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    shape = shape
                )
            },
            interactionSource = interactionSource
        )
    } else {
        FontSelectionItem(
            font = font,
            onClick = {
                onFontSelected(font)
            }
        )
    }
}