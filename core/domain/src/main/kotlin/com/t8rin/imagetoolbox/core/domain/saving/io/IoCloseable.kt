
package com.t8rin.imagetoolbox.core.domain.saving.io

import kotlin.contracts.InvocationKind
import kotlin.contracts.contract

interface IoCloseable {
    fun close()
}

inline fun <T : IoCloseable?, R> T.use(block: (T) -> R): R {
    contract {
        callsInPlace(block, InvocationKind.EXACTLY_ONCE)
    }
    var exception: Throwable? = null
    try {
        return block(this)
    } catch (e: Throwable) {
        exception = e
        throw e
    } finally {
        closeFinally(exception)
    }
}

@SinceKotlin("1.1")
@PublishedApi
internal fun IoCloseable?.closeFinally(cause: Throwable?) = when {
    this == null -> {}
    cause == null -> close()
    else ->
        try {
            close()
        } catch (closeException: Throwable) {
            cause.addSuppressed(closeException)
        }
}