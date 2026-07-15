
package com.template.compose.core.domain.saving.io

interface Writeable : IoCloseable {

    fun writeBytes(byteArray: ByteArray)

}