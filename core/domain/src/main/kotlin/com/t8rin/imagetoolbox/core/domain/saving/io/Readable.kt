
package com.t8rin.imagetoolbox.core.domain.saving.io

interface Readable : IoCloseable {

    fun readBytes(): ByteArray

    fun copyTo(writeable: Writeable)

}