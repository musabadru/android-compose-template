
package com.template.compose.core.utils

import android.graphics.Typeface
import androidx.core.content.res.ResourcesCompat
import com.template.compose.core.settings.domain.model.FontType

fun FontType?.toTypeface(): Typeface? = when (this) {
    null -> null
    is FontType.File -> Typeface.createFromFile(this.path)
    is FontType.Resource -> ResourcesCompat.getFont(
        appContext,
        this.resId
    )
}