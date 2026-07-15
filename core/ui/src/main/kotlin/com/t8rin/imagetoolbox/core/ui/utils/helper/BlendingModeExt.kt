
package com.t8rin.imagetoolbox.core.ui.utils.helper

import android.os.Build
import com.t8rin.imagetoolbox.core.domain.image.model.BlendingMode

val BlendingMode.Companion.entries: List<BlendingMode>
    get() = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
        newEntries
    } else oldEntries