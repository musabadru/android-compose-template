
package com.t8rin.imagetoolbox.core.ui.utils.helper

import android.content.Intent
import android.os.Parcelable
import androidx.core.content.IntentCompat

object IntentUtils {
    inline fun <reified T : Parcelable> Intent.parcelable(key: String): T? = runCatching {
        IntentCompat.getParcelableExtra(this, key, T::class.java)
    }.getOrNull()

    inline fun <reified T : Parcelable> Intent.parcelableArrayList(key: String): ArrayList<T>? =
        runCatching {
            IntentCompat.getParcelableArrayListExtra(this, key, T::class.java)
        }.getOrNull()
}