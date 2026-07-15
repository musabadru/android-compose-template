
package com.template.compose.core.ui.utils.helper

import android.os.Build
import com.template.compose.core.domain.image.model.BlendingMode

val BlendingMode.Companion.entries: List<BlendingMode>
    get() = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
        newEntries
    } else oldEntries