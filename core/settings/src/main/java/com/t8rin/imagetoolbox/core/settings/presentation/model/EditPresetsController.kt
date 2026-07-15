
package com.t8rin.imagetoolbox.core.settings.presentation.model

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.Saver

class EditPresetsController(
    initialVisibility: Boolean = false
) {

    private val _isVisible: MutableState<Boolean> = mutableStateOf(initialVisibility)
    val isVisible by _isVisible


    fun open() {
        _isVisible.value = true
    }

    fun close() {
        _isVisible.value = false
    }

    companion object {
        val Saver: Saver<EditPresetsController, Boolean> = Saver(
            save = {
                it.isVisible
            },
            restore = {
                EditPresetsController(it)
            }
        )
    }
}