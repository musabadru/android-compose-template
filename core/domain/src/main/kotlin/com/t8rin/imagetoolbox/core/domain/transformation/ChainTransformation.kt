
package com.t8rin.imagetoolbox.core.domain.transformation

import com.t8rin.imagetoolbox.core.domain.model.IntegerSize
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.ensureActive

interface ChainTransformation<T> : Transformation<T> {

    fun getTransformations(): List<Transformation<T>>

    override suspend fun transform(
        input: T,
        size: IntegerSize
    ): T = coroutineScope {
        getTransformations().fold(input) { acc, filter ->
            ensureActive()
            filter.transform(acc, size)
        }
    }

}