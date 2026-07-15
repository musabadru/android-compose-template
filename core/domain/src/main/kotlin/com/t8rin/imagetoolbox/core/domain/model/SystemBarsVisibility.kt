
package com.t8rin.imagetoolbox.core.domain.model

sealed class SystemBarsVisibility(
    val ordinal: Int
) {

    data object Auto : SystemBarsVisibility(0)

    data object ShowAll : SystemBarsVisibility(1)

    data object HideAll : SystemBarsVisibility(2)

    data object HideNavigationBar : SystemBarsVisibility(3)

    data object HideStatusBar : SystemBarsVisibility(4)

    companion object {

        val entries: List<SystemBarsVisibility> by lazy {
            listOf(
                Auto,
                ShowAll,
                HideAll,
                HideNavigationBar,
                HideStatusBar
            )
        }

        fun fromOrdinal(ordinal: Int?): SystemBarsVisibility? = ordinal?.let {
            entries[ordinal]
        }
    }

}