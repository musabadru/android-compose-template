
package com.t8rin.snowfall.types

import androidx.compose.ui.graphics.painter.Painter

/**
 * Type of flake used for animation.
 */
sealed interface FlakeType {
    class Custom(val data: List<Painter>) : FlakeType
}