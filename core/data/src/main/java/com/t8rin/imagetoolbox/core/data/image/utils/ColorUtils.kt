
@file:Suppress("NOTHING_TO_INLINE")

package com.t8rin.imagetoolbox.core.data.image.utils

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import com.t8rin.imagetoolbox.core.domain.model.ColorModel

object ColorUtils {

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

    inline fun Color.toAbgr() = run {
        Color(
            red = alpha,
            green = blue,
            blue = green,
            alpha = red,
            colorSpace = colorSpace
        ).toArgb()
    }
}