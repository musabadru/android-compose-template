
@file:Suppress("SameParameterValue")

package com.t8rin.imagetoolbox.core.domain.model

import kotlin.math.max

data class IntegerSize(
    val width: Int,
    val height: Int
) {
    val aspectRatio: Float
        get() = runCatching {
            val value = width.toFloat() / height
            if (value.isNaN()) throw IllegalArgumentException()

            value
        }.getOrNull() ?: 1f

    val safeAspectRatio: Float
        get() = aspectRatio
            .coerceAtLeast(0.005f)
            .coerceAtMost(1000f)

    operator fun times(i: Float): IntegerSize = IntegerSize(
        width = (width * i).toInt(),
        height = (height * i).toInt()
    ).coerceAtLeast(0, 0)

    private fun coerceAtLeast(
        minWidth: Int,
        minHeight: Int
    ): IntegerSize = IntegerSize(
        width = width.coerceAtLeast(minWidth),
        height = height.coerceAtLeast(minHeight)
    )

    fun isZero(): Boolean = width == 0 || height == 0

    fun isDefined(): Boolean = this != Undefined

    companion object {
        val Undefined by lazy {
            IntegerSize(-1, -1)
        }

        val Zero by lazy {
            IntegerSize(0, 0)
        }
    }
}

fun max(size: IntegerSize): Int = maxOf(size.width, size.height)

infix fun Int.sizeTo(int: Int): IntegerSize = IntegerSize(this, int)

fun IntegerSize.flexibleResize(
    w: Int,
    h: Int
): IntegerSize {
    val max = max(w, h)
    return runCatching {
        if (width > w) {
            val aspectRatio = width.toDouble() / height.toDouble()
            val targetHeight = w / aspectRatio
            return@runCatching IntegerSize(w, targetHeight.toInt())
        }

        if (height >= width) {
            val aspectRatio = width.toDouble() / height.toDouble()
            val targetWidth = (max * aspectRatio).toInt()
            IntegerSize(targetWidth, max)
        } else {
            val aspectRatio = height.toDouble() / width.toDouble()
            val targetHeight = (max * aspectRatio).toInt()
            IntegerSize(max, targetHeight)
        }
    }.getOrNull() ?: this
}