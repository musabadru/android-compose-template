
package com.template.compose.core.domain.model

@JvmInline
value class ColorModel(
    val colorInt: Int
)

fun Int.toColorModel() = ColorModel(this)