
package com.template.compose.core.ui.utils.provider

import androidx.activity.ComponentActivity
import androidx.activity.compose.LocalActivity
import androidx.compose.runtime.compositionLocalWithComputedDefaultOf

val LocalComponentActivity =
    compositionLocalWithComputedDefaultOf { LocalActivity.currentValue as ComponentActivity }