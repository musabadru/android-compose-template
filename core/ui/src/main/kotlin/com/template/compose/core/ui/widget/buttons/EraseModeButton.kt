
package com.template.compose.core.ui.widget.buttons

import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import com.template.compose.core.resources.Icons
import com.template.compose.core.resources.R
import com.template.compose.core.resources.icons.Eraser
import com.template.compose.core.resources.utils.animation.animateColorAsState
import com.template.compose.core.ui.theme.mixedContainer
import com.template.compose.core.ui.theme.onMixedContainer
import com.template.compose.core.ui.theme.outlineVariant
import com.template.compose.core.ui.widget.enhanced.EnhancedIconButton


@Composable
fun EraseModeButton(
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true
) {
    EnhancedIconButton(
        modifier = modifier,
        enabled = enabled,
        containerColor = animateColorAsState(
            if (selected) MaterialTheme.colorScheme.mixedContainer
            else Color.Transparent
        ).value,
        contentColor = animateColorAsState(
            if (selected) MaterialTheme.colorScheme.onMixedContainer
            else MaterialTheme.colorScheme.onSurface
        ).value,
        borderColor = MaterialTheme.colorScheme.outlineVariant(
            luminance = 0.1f
        ),
        onClick = onClick
    ) {
        Icon(
            imageVector = Icons.Rounded.Eraser,
            contentDescription = stringResource(R.string.erase_mode)
        )
    }
}