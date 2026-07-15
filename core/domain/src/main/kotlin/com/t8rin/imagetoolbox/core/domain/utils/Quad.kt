
@file:Suppress("NOTHING_TO_INLINE")

package com.t8rin.imagetoolbox.core.domain.utils

data class Quad<A, B, C, D>(
    val first: A,
    val second: B,
    val third: C,
    val fourth: D
)

inline infix fun <A, B, C, D> Pair<A, B>.qto(
    other: Pair<C, D>
) = Quad(
    first = first,
    second = second,
    third = other.first,
    fourth = other.second
)