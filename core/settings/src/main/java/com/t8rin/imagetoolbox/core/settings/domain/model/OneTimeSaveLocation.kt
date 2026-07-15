
package com.t8rin.imagetoolbox.core.settings.domain.model

data class OneTimeSaveLocation(
    val uri: String,
    val date: Long?,
    val count: Int
) {

    override fun toString(): String {
        return listOf(uri, date, count).joinToString(delimiter)
    }

    companion object {
        fun fromString(string: String): OneTimeSaveLocation? {
            val data = string.split(delimiter)
            val uri = data.getOrNull(0) ?: return null
            val date = data.getOrNull(1)?.toLongOrNull()
            val count = data.getOrNull(2)?.toIntOrNull() ?: 0

            return OneTimeSaveLocation(uri, date, count)
        }
    }

}

private const val delimiter = "\n"