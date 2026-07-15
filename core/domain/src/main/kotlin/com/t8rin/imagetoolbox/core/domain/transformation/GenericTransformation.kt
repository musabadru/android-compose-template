
package com.t8rin.imagetoolbox.core.domain.transformation

import com.t8rin.imagetoolbox.core.domain.model.IntegerSize
import kotlin.random.Random

class GenericTransformation<T>(
    val key: Any? = Random.nextInt(),
    val action: suspend (T, IntegerSize) -> T
) : Transformation<T> {

    constructor(
        key: Any? = Random.nextInt(),
        action: suspend (T) -> T
    ) : this(
        key, { t, _ -> action(t) }
    )

    override val cacheKey: String
        get() = (action to key).hashCode().toString()

    override suspend fun transform(
        input: T,
        size: IntegerSize
    ): T = action(input, size)
}

class EmptyTransformation<T> : Transformation<T> by GenericTransformation(
    key = Random.nextInt(),
    action = { i -> i }
)