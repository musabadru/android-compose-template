
package com.t8rin.imagetoolbox.core.ui.utils.provider

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.takeOrElse

val LocalContainerShape = compositionLocalOf<Shape?> { null }

val LocalContainerColor = compositionLocalOf<Color?> { null }

val LocalContainerBrush = compositionLocalOf<Brush?> { null }

val SafeLocalContainerColor
    @Composable
    get() = LocalContainerColor.current?.takeOrElse {
        MaterialTheme.colorScheme.surfaceContainerLow
    } ?: MaterialTheme.colorScheme.surfaceContainerLow

@Composable
fun ProvideContainerDefaults(
    shape: Shape? = null,
    color: Color? = null,
    brush: Brush? = null,
    content: @Composable () -> Unit
) = CompositionLocalProvider(
    values = arrayOf(
        LocalContainerShape provides shape,
        LocalContainerColor provides color,
        LocalContainerBrush provides brush
    ),
    content = content
)