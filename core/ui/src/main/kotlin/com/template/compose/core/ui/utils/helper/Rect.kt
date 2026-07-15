
package com.template.compose.core.ui.utils.helper

import androidx.compose.ui.geometry.Rect
import com.template.compose.core.domain.model.RectModel

fun Rect.toModel() = RectModel(
    left = left,
    top = top,
    right = right,
    bottom = bottom
)