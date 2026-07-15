
package com.template.compose.core.ui.utils.helper

import android.os.Handler
import android.os.Looper


fun mainLooperDelayedAction(
    delay: Long,
    action: () -> Unit
) = Handler(Looper.getMainLooper()).postDelayed(action, delay)

fun mainLooperAction(
    action: () -> Unit
) = Handler(Looper.getMainLooper()).post(action)