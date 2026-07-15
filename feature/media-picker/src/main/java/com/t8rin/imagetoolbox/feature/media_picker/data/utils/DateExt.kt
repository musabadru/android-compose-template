
package com.t8rin.imagetoolbox.feature.media_picker.data.utils

import android.icu.text.SimpleDateFormat
import com.t8rin.imagetoolbox.core.resources.R
import com.t8rin.imagetoolbox.core.utils.getString
import com.t8rin.imagetoolbox.feature.media_picker.domain.model.DEFAULT_DATE_FORMAT
import com.t8rin.imagetoolbox.feature.media_picker.domain.model.EXTENDED_DATE_FORMAT
import com.t8rin.imagetoolbox.feature.media_picker.domain.model.WEEKLY_DATE_FORMAT
import java.util.Calendar
import java.util.Locale

fun Long.getDate(
    format: String = DEFAULT_DATE_FORMAT,
    weeklyFormat: String = WEEKLY_DATE_FORMAT,
    extendedFormat: String = EXTENDED_DATE_FORMAT,
    stringToday: String = getString(R.string.header_today),
    stringYesterday: String = getString(R.string.header_yesterday)
): String {
    val currentDate = Calendar.getInstance(Locale.getDefault()).apply {
        timeInMillis = System.currentTimeMillis()
    }

    val mediaDate = Calendar.getInstance(Locale.getDefault()).apply {
        timeInMillis = this@getDate * 1000L
    }

    val daysDifference =
        (System.currentTimeMillis() - mediaDate.timeInMillis) / (1000 * 60 * 60 * 24)

    return when (daysDifference.toInt()) {
        0 -> if (currentDate.get(Calendar.DATE) != mediaDate.get(Calendar.DATE)) {
            stringYesterday
        } else {
            stringToday
        }

        1 -> stringYesterday

        else -> {
            if (daysDifference.toInt() in 2..5) {
                SimpleDateFormat(weeklyFormat, Locale.getDefault())
            } else {
                if (currentDate.get(Calendar.YEAR) > mediaDate.get(Calendar.YEAR)) {
                    SimpleDateFormat(extendedFormat, Locale.getDefault())
                } else {
                    SimpleDateFormat(format, Locale.getDefault())
                }
            }.format(mediaDate.time)
        }
    }.replaceFirstChar { it.titlecase(Locale.getDefault()) }
}