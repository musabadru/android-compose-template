
package com.t8rin.imagetoolbox.core.data.utils

import android.os.Build
import android.os.FileObserver
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import java.io.File

fun File.observeHasChanges(
    flags: Int = DEFAULT_FLAGS
): Flow<Unit> = callbackFlow {
    val observer = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
        object : FileObserver(this@observeHasChanges, flags) {
            override fun onEvent(event: Int, path: String?) {
                trySend(Unit)
            }
        }
    } else {
        @Suppress("DEPRECATION")
        object : FileObserver(absolutePath, flags) {
            override fun onEvent(event: Int, path: String?) {
                trySend(Unit)
            }
        }
    }
    send(Unit)
    observer.startWatching()
    awaitClose { observer.stopWatching() }
}

private const val DEFAULT_FLAGS =
    FileObserver.CREATE or FileObserver.DELETE or FileObserver.DELETE_SELF or FileObserver.DELETE_SELF or FileObserver.MODIFY or FileObserver.MOVE_SELF or FileObserver.MOVED_TO or FileObserver.MOVED_FROM