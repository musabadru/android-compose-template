
package com.t8rin.imagetoolbox.core.data.utils

import kotlinx.coroutines.asCoroutineDispatcher
import java.util.concurrent.ExecutorService
import kotlin.coroutines.CoroutineContext

inline fun executorDispatcher(
    executor: () -> ExecutorService
): CoroutineContext = executor().asCoroutineDispatcher()