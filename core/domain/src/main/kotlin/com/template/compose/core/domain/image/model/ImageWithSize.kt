
package com.template.compose.core.domain.image.model

import com.template.compose.core.domain.model.IntegerSize

data class ImageWithSize<I>(
    val image: I,
    val size: IntegerSize
)

infix fun <I> I.withSize(
    size: IntegerSize
): ImageWithSize<I> = ImageWithSize(
    image = this,
    size = size
)