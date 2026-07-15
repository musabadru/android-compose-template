
package com.t8rin.imagetoolbox.core.ui.utils.content_pickers

import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import com.t8rin.imagetoolbox.core.ui.widget.dialogs.LoadingDialog
import com.t8rin.imagetoolbox.core.ui.widget.text.AutoSizeText
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.receiveAsFlow
import java.util.concurrent.atomic.AtomicLong

internal interface ImagePickerEventEmitter {
    val events: Flow<ImagePickerEvent>

    fun onFolderProcessingStarted(): Long

    fun onFolderProcessingProgress(requestId: Long, count: Int)

    fun onFolderProcessingFinished(requestId: Long)
}

@Composable
internal fun rememberImagePickerEventEmitter(): ImagePickerEventEmitter =
    remember { ImagePickerEventEmitterImpl() }

internal sealed interface ImagePickerEvent {
    data class FolderProcessingStarted(val requestId: Long) : ImagePickerEvent
    data class FolderProcessingProgress(val requestId: Long, val count: Int) : ImagePickerEvent
    data class FolderProcessingFinished(val requestId: Long) : ImagePickerEvent
}

private class ImagePickerEventEmitterImpl : ImagePickerEventEmitter {

    private val eventChannel = Channel<ImagePickerEvent>(Channel.UNLIMITED)
    override val events: Flow<ImagePickerEvent> = eventChannel.receiveAsFlow()

    private val nextRequestId = AtomicLong()

    override fun onFolderProcessingStarted(): Long = nextRequestId.incrementAndGet().also {
        eventChannel.trySend(ImagePickerEvent.FolderProcessingStarted(it))
    }

    override fun onFolderProcessingProgress(requestId: Long, count: Int) {
        eventChannel.trySend(ImagePickerEvent.FolderProcessingProgress(requestId, count))
    }

    override fun onFolderProcessingFinished(requestId: Long) {
        eventChannel.trySend(ImagePickerEvent.FolderProcessingFinished(requestId))
    }
}

internal val LocalImagePickerEventEmitter = compositionLocalOf<ImagePickerEventEmitter> {
    error("ImagePickerEventEmitter not registered")
}

@Composable
internal fun ImagePickerEventsHandler() {
    val eventEmitter = LocalImagePickerEventEmitter.current
    var activeRequests by remember { mutableStateOf(emptyMap<Long, Int>()) }

    LaunchedEffect(eventEmitter) {
        eventEmitter.events.collect { event ->
            activeRequests = when (event) {
                is ImagePickerEvent.FolderProcessingStarted -> {
                    activeRequests + (event.requestId to 0)
                }

                is ImagePickerEvent.FolderProcessingProgress -> {
                    activeRequests + (event.requestId to event.count)
                }

                is ImagePickerEvent.FolderProcessingFinished -> {
                    activeRequests - event.requestId
                }
            }
        }
    }

    val count = remember(activeRequests) {
        activeRequests.values.sum()
    }

    LoadingDialog(
        visible = activeRequests.isNotEmpty(),
        progress = { if (count <= 0) 1f else 0f },
        canCancel = false,
        isLayoutSwappable = count <= 0,
        additionalContent = { size ->
            if (count > 0) {
                AutoSizeText(
                    text = count.toString(),
                    maxLines = 1,
                    fontWeight = FontWeight.Medium,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.width(size * 0.7f)
                )
            }
        }
    )
}