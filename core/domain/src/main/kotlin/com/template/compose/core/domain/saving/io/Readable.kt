
package com.template.compose.core.domain.saving.io

interface Readable : IoCloseable {

    fun readBytes(): ByteArray

    fun copyTo(writeable: Writeable)

}