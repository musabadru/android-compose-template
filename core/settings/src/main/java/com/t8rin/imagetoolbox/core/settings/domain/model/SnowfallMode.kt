
package com.t8rin.imagetoolbox.core.settings.domain.model

sealed interface SnowfallMode {
    val ordinal: Int get() = entries.indexOf(this)

    data object Auto : SnowfallMode
    data object Enabled : SnowfallMode
    data object Disabled : SnowfallMode

    companion object {
        val entries by lazy {
            listOf(
                Auto, Enabled, Disabled
            )
        }
    }
}