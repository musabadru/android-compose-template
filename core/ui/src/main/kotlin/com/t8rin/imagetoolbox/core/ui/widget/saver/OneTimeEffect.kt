
package com.t8rin.imagetoolbox.core.ui.widget.saver

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import kotlinx.coroutines.CoroutineScope

@Composable
fun OneTimeEffect(
    block: suspend CoroutineScope.() -> Unit
) {
    var isPerformed by rememberSaveable {
        mutableStateOf(false)
    }
    LaunchedEffect(Unit) {
        if (!isPerformed) {
            block()
            isPerformed = true
        }
    }
}