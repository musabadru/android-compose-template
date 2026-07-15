
package com.t8rin.imagetoolbox.core.data.utils

import android.graphics.Bitmap
import coil3.size.Size
import coil3.size.pxOrElse
import com.t8rin.imagetoolbox.core.domain.model.IntegerSize
import com.t8rin.imagetoolbox.core.domain.transformation.Transformation
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.ensureActive
import coil3.transform.Transformation as CoilTransformation

fun Size.asDomain(): IntegerSize = if (this == Size.ORIGINAL) IntegerSize.Undefined
else IntegerSize(width.pxOrElse { 1 }, height.pxOrElse { 1 })

fun IntegerSize.asCoil(): Size = if (this == IntegerSize.Undefined) Size.ORIGINAL
else Size(width, height)

fun Transformation<Bitmap>.toCoil(): CoilTransformation = object : CoilTransformation() {
    override fun toString(): String = this@toCoil::class.simpleName.toString()

    override val cacheKey: String
        get() = this@toCoil.cacheKey

    override suspend fun transform(
        input: Bitmap,
        size: Size
    ): Bitmap = coroutineScope {
        ensureActive()
        this@toCoil.transform(input, size.asDomain())
    }

}

fun CoilTransformation.asDomain(): Transformation<Bitmap> = object : Transformation<Bitmap> {
    override val cacheKey: String
        get() = this@asDomain.cacheKey

    override suspend fun transform(
        input: Bitmap,
        size: IntegerSize
    ): Bitmap = coroutineScope {
        ensureActive()
        this@asDomain.transform(input, size.asCoil())
    }
}