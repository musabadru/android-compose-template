
package com.t8rin.imagetoolbox.core.ui.widget.sheets

import androidx.compose.runtime.Composable

@Composable
fun UpdateSheet(
    changelog: String,
    tag: String,
    visible: Boolean,
    onDismiss: () -> Unit
) {
    UpdateSheetImpl(
        changelog = changelog,
        tag = tag,
        visible = visible,
        onDismiss = onDismiss
    )
}