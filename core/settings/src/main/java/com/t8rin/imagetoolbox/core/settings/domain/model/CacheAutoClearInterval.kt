
package com.t8rin.imagetoolbox.core.settings.domain.model

import kotlin.time.Duration
import kotlin.time.Duration.Companion.days

enum class CacheAutoClearInterval(
    val key: String,
    val duration: Duration,
) {
    OnAppLaunch(
        key = "on_app_launch",
        duration = Duration.ZERO
    ),
    Day(
        key = "day",
        duration = 1.days
    ),
    Week(
        key = "week",
        duration = 7.days
    ),
    Month(
        key = "month",
        duration = 30.days
    );

    companion object {
        fun fromKey(key: String?): CacheAutoClearInterval? = entries.find {
            it.key == key
        }
    }
}