
package com.template.compose.core.domain.model

enum class Position {
    Center,
    TopLeft,
    TopRight,
    BottomLeft,
    BottomRight,
    TopCenter,
    CenterRight,
    BottomCenter,
    CenterLeft;

    companion object {
        val entriesSorted by lazy {
            listOf(
                TopLeft,
                TopCenter,
                TopRight,
                CenterLeft,
                Center,
                CenterRight,
                BottomLeft,
                BottomCenter,
                BottomRight
            )
        }
    }
}