
package com.template.compose.core.ui.widget.controls

import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.template.compose.core.resources.Icons
import com.template.compose.core.resources.icons.Redo
import com.template.compose.core.resources.icons.Undo
import com.template.compose.core.ui.widget.enhanced.EnhancedIconButton
import com.template.compose.core.ui.widget.modifier.ShapeDefaults
import com.template.compose.core.ui.widget.modifier.container

@Composable
fun UndoRedoButtons(
    canUndo: Boolean,
    canRedo: Boolean,
    onUndo: () -> Unit,
    onRedo: () -> Unit,
    modifier: Modifier = Modifier,
    color: Color = MaterialTheme.colorScheme.surface,
    resultPadding: Dp = 0.dp
) {
    Row(
        modifier = modifier.container(
            shape = ShapeDefaults.circle,
            color = color,
            resultPadding = resultPadding
        )
    ) {
        EnhancedIconButton(
            enabled = canUndo,
            onClick = onUndo
        ) {
            Icon(
                imageVector = Icons.Rounded.Undo,
                contentDescription = "Undo"
            )
        }
        EnhancedIconButton(
            enabled = canRedo,
            onClick = onRedo
        ) {
            Icon(
                imageVector = Icons.Rounded.Redo,
                contentDescription = "Redo"
            )
        }
    }
}