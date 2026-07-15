
package com.t8rin.imagetoolbox.core.utils

import android.graphics.Typeface
import androidx.core.content.res.ResourcesCompat
import com.t8rin.imagetoolbox.core.settings.domain.model.FontType

fun FontType?.toTypeface(): Typeface? = when (this) {
    null -> null
    is FontType.File -> Typeface.createFromFile(this.path)
    is FontType.Resource -> ResourcesCompat.getFont(
        appContext,
        this.resId
    )
}