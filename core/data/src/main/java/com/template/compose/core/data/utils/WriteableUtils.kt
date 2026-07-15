
package com.template.compose.core.data.utils

import com.template.compose.core.data.saving.io.StreamWriteable
import com.template.compose.core.domain.saving.io.Writeable
import java.io.OutputStream

fun Writeable.outputStream(): OutputStream = if (this is StreamWriteable) {
    stream
} else {
    object : OutputStream() {
        override fun write(b: Int) = writeBytes(byteArrayOf(b.toByte()))
    }
}