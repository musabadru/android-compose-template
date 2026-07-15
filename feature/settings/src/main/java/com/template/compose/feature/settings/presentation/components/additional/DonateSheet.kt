
package com.template.compose.feature.settings.presentation.components.additional

import androidx.compose.foundation.rememberScrollState
import com.template.compose.core.resources.Icons
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.template.compose.core.resources.R
import com.template.compose.core.resources.icons.VolunteerActivism
import com.template.compose.core.ui.widget.enhanced.EnhancedButton
import com.template.compose.core.ui.widget.enhanced.EnhancedModalBottomSheet
import com.template.compose.core.ui.widget.enhanced.enhancedVerticalScroll
import com.template.compose.core.ui.widget.text.AutoSizeText
import com.template.compose.core.ui.widget.text.TitleItem


@Composable
fun DonateSheet(
    visible: Boolean,
    onDismiss: () -> Unit
) {
    EnhancedModalBottomSheet(
        visible = visible,
        onDismiss = {
            if (!it) onDismiss()
        },
        title = {
            TitleItem(
                text = stringResource(R.string.donation),
                icon = Icons.Rounded.VolunteerActivism
            )
        },
        confirmButton = {
            EnhancedButton(
                containerColor = MaterialTheme.colorScheme.secondaryContainer,
                onClick = onDismiss,
            ) {
                AutoSizeText(stringResource(R.string.close))
            }
        },
        sheetContent = {
            DonateContainerContent(
                modifier = Modifier.enhancedVerticalScroll(rememberScrollState())
            )
        }
    )
}