
package com.t8rin.imagetoolbox.feature.root.presentation.components.dialogs

import com.t8rin.imagetoolbox.core.resources.Icons
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.stringResource
import com.t8rin.imagetoolbox.core.domain.TELEGRAM_CHANNEL_LINK
import com.t8rin.imagetoolbox.core.domain.TELEGRAM_GROUP_LINK
import com.t8rin.imagetoolbox.core.resources.R
import com.t8rin.imagetoolbox.core.resources.icons.Cancel
import com.t8rin.imagetoolbox.core.resources.icons.Telegram
import com.t8rin.imagetoolbox.core.ui.widget.enhanced.EnhancedAlertDialog
import com.t8rin.imagetoolbox.core.ui.widget.enhanced.EnhancedButton
import com.t8rin.imagetoolbox.core.ui.widget.enhanced.EnhancedIconButton

@Composable
fun TelegramGroupDialog(
    visible: Boolean,
    onDismiss: () -> Unit,
    onRedirected: () -> Unit
) {
    val linkHandler = LocalUriHandler.current
    EnhancedAlertDialog(
        visible = visible,
        icon = {
            Icon(
                imageVector = Icons.Rounded.Telegram,
                contentDescription = "Telegram"
            )
        },
        title = {
            Text(stringResource(R.string.image_toolbox_in_telegram))
        },
        text = {
            Text(stringResource(R.string.image_toolbox_in_telegram_sub))
        },
        confirmButton = {
            EnhancedButton(
                onClick = {
                    onRedirected()
                    linkHandler.openUri(TELEGRAM_GROUP_LINK)
                }
            ) {
                Text(stringResource(R.string.group))
            }
        },
        dismissButton = {
            EnhancedIconButton(
                onClick = {
                    onRedirected()
                },
                containerColor = MaterialTheme.colorScheme.errorContainer,
                contentColor = MaterialTheme.colorScheme.onErrorContainer
            ) {
                Icon(
                    imageVector = Icons.Rounded.Cancel,
                    contentDescription = null
                )
            }
            EnhancedButton(
                onClick = {
                    onRedirected()
                    linkHandler.openUri(TELEGRAM_CHANNEL_LINK)
                },
                containerColor = MaterialTheme.colorScheme.tertiaryContainer
            ) {
                Text(stringResource(R.string.ci_channel))
            }
        },
        onDismissRequest = onDismiss
    )
}