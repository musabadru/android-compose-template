
package com.t8rin.imagetoolbox.core.ui.widget.enhanced

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.LocalAbsoluteTonalElevation
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.PopupProperties
import com.t8rin.imagetoolbox.core.settings.presentation.provider.LocalSettingsState
import com.t8rin.imagetoolbox.core.ui.theme.outlineVariant

@Composable
fun EnhancedDropdownMenu(
    expanded: Boolean,
    onDismissRequest: () -> Unit,
    modifier: Modifier = Modifier,
    shape: Shape = MaterialTheme.shapes.medium,
    containerColor: Color = MaterialTheme.colorScheme.surfaceContainerHighest,
    offset: DpOffset = DpOffset(0.dp, 0.dp),
    scrollState: ScrollState = rememberScrollState(),
    properties: PopupProperties = PopupProperties(focusable = true),
    enableAutoShadows: Boolean = true,
    content: @Composable ColumnScope.() -> Unit
) {
    val settings = LocalSettingsState.current
    CompositionLocalProvider(
        LocalAbsoluteTonalElevation provides (-3).dp
    ) {
        DropdownMenu(
            expanded = expanded,
            onDismissRequest = onDismissRequest,
            modifier = modifier,
            offset = offset,
            shape = shape,
            scrollState = scrollState,
            properties = properties,
            content = content,
            containerColor = containerColor,
            tonalElevation = 0.dp,
            shadowElevation = if (settings.drawContainerShadows && enableAutoShadows) 1.dp else 0.dp,
            border = if (settings.borderWidth > 0.dp) {
                BorderStroke(
                    width = settings.borderWidth,
                    color = MaterialTheme.colorScheme.outlineVariant()
                )
            } else null
        )
    }
}