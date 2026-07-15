
package com.t8rin.imagetoolbox.core.resources.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp
import com.t8rin.imagetoolbox.core.resources.Icons

val Icons.Outlined.GraphicEq: ImageVector by lazy(LazyThreadSafetyMode.NONE) {
    ImageVector.Builder(
        name = "Outlined.GraphicEq",
        defaultWidth = 24.dp,
        defaultHeight = 24.dp,
        viewportWidth = 960f,
        viewportHeight = 960f
    ).apply {
        path(fill = SolidColor(Color.Black)) {
            moveTo(280f, 720f)
            verticalLineToRelative(-480f)
            horizontalLineToRelative(80f)
            verticalLineToRelative(480f)
            horizontalLineToRelative(-80f)
            close()
            moveTo(440f, 880f)
            verticalLineToRelative(-800f)
            horizontalLineToRelative(80f)
            verticalLineToRelative(800f)
            horizontalLineToRelative(-80f)
            close()
            moveTo(120f, 560f)
            verticalLineToRelative(-160f)
            horizontalLineToRelative(80f)
            verticalLineToRelative(160f)
            horizontalLineToRelative(-80f)
            close()
            moveTo(600f, 720f)
            verticalLineToRelative(-480f)
            horizontalLineToRelative(80f)
            verticalLineToRelative(480f)
            horizontalLineToRelative(-80f)
            close()
            moveTo(760f, 560f)
            verticalLineToRelative(-160f)
            horizontalLineToRelative(80f)
            verticalLineToRelative(160f)
            horizontalLineToRelative(-80f)
            close()
        }
    }.build()
}
