
package com.t8rin.imagetoolbox.core.domain.utils

@JvmInline
value class FileMode(val mode: String) {
    operator fun plus(mode: FileMode) = FileMode(this.mode + mode.mode)

    override fun toString(): String = this.mode

    companion object {
        val Read = FileMode("r")
        val Write = FileMode("w")
        val Truncate = FileMode("t")
        val ReadWrite = Read + Write
        val WriteTruncate = Write + Truncate
    }
}