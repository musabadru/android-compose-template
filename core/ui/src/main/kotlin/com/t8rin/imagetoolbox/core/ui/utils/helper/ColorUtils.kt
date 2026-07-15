
@file:Suppress("NOTHING_TO_INLINE")

package com.t8rin.imagetoolbox.core.ui.utils.helper

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import com.t8rin.imagetoolbox.core.domain.model.ColorModel

fun Color.toHex(): String =
    String.format("#%08X", (0xFFFFFFFF and this.toArgb().toLong())).replace("#FF", "#")

inline fun ColorModel.toColor() = Color(colorInt)

inline fun Color.toModel() = ColorModel(toArgb())

inline val ColorModel.red: Float
    get() = toColor().red

inline val ColorModel.green: Float
    get() = toColor().green

inline val ColorModel.blue: Float
    get() = toColor().blue

inline val ColorModel.alpha: Float
    get() = toColor().alpha
