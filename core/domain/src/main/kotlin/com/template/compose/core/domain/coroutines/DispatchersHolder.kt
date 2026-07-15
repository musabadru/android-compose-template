
package com.template.compose.core.domain.coroutines

import kotlin.coroutines.CoroutineContext

interface DispatchersHolder {
    val uiDispatcher: CoroutineContext
    val ioDispatcher: CoroutineContext
    val encodingDispatcher: CoroutineContext
    val decodingDispatcher: CoroutineContext
    val defaultDispatcher: CoroutineContext
}