
package com.t8rin.imagetoolbox.core.settings.domain.model

sealed class FastSettingsSide(
    val ordinal: Int
) {

    data object None : FastSettingsSide(0)

    data object CenterEnd : FastSettingsSide(1)

    data object CenterStart : FastSettingsSide(2)

    companion object {

        val entries: List<FastSettingsSide> by lazy {
            listOf(
                None,
                CenterEnd,
                CenterStart
            )
        }

        fun fromOrdinal(ordinal: Int?): FastSettingsSide? = ordinal?.let(entries::getOrNull)
    }

}