
package com.t8rin.imagetoolbox.core.settings.domain.model

sealed class ColorHarmonizer(
    val ordinal: Int
) {
    data class Custom(
        val color: Int
    ) : ColorHarmonizer(color)

    data object Primary : ColorHarmonizer(1)
    data object Secondary : ColorHarmonizer(2)
    data object Tertiary : ColorHarmonizer(3)

    companion object {
        val entries by lazy {
            listOf(
                Primary,
                Secondary,
                Tertiary,
                Custom(0)
            )
        }

        fun fromInt(ordinal: Int) = when (ordinal) {
            1 -> Primary
            2 -> Secondary
            3 -> Tertiary
            else -> Custom(ordinal)
        }
    }

}