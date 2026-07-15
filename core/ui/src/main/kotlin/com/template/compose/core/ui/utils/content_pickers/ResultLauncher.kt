
package com.template.compose.core.ui.utils.content_pickers

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.Stable

@Stable
@Immutable
interface ResultLauncher {
    fun launch()
}