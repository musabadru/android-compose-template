
package com.t8rin.imagetoolbox.core.domain.image.model

sealed class Preset {

    data object Telegram : Preset()

    data object None : Preset()

    data class Percentage(val value: Int) : Preset()

    data class AspectRatio(
        val ratio: Float,
        val isFit: Boolean
    ) : Preset()

    fun isTelegram(): Boolean = this is Telegram

    fun value(): Int? = (this as? Percentage)?.value

    fun isEmpty(): Boolean = this is None

    fun isAspectRatio(): Boolean = this is AspectRatio

    fun asString() = when (this) {
        is AspectRatio -> "ratio($ratio)"
        None -> ""
        is Percentage -> "$value%"
        Telegram -> "telegram"
    }

    companion object {
        val Original by lazy {
            Percentage(100)
        }

        fun createListFromInts(presets: String?): List<Preset>? {
            return presets?.split("*")?.map {
                it.toInt()
            }?.map { Percentage(it) }
        }
    }
}