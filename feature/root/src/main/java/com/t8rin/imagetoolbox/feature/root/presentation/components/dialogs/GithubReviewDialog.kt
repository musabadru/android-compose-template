
package com.t8rin.imagetoolbox.feature.root.presentation.components.dialogs

import com.t8rin.imagetoolbox.core.resources.Icons
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.stringResource
import com.t8rin.imagetoolbox.core.domain.APP_GITHUB_LINK
import com.t8rin.imagetoolbox.core.resources.R
import com.t8rin.imagetoolbox.core.resources.icons.Star
import com.t8rin.imagetoolbox.core.ui.widget.enhanced.EnhancedAlertDialog
import com.t8rin.imagetoolbox.core.ui.widget.enhanced.EnhancedButton

@Composable
internal fun GithubReviewDialog(
    visible: Boolean,
    onDismiss: () -> Unit,
    isNotShowAgainButtonVisible: Boolean,
    onNotShowAgain: () -> Unit
) {
    val linkHandler = LocalUriHandler.current
    EnhancedAlertDialog(
        visible = visible,
        onDismissRequest = onDismiss,
        confirmButton = {
            EnhancedButton(
                onClick = {
                    linkHandler.openUri(APP_GITHUB_LINK)
                }
            ) {
                Text(text = stringResource(id = R.string.rate))
            }
        },
        dismissButton = {
            EnhancedButton(
                containerColor = MaterialTheme.colorScheme.secondaryContainer,
                onClick = {
                    if (isNotShowAgainButtonVisible) onNotShowAgain()

                    onDismiss()
                }
            ) {
                Text(stringResource(id = R.string.close))
            }
        },
        title = {
            Text(stringResource(R.string.rate_app))
        },
        icon = {
            Icon(
                imageVector = Icons.Rounded.Star,
                contentDescription = null
            )
        },
        text = {
            Text(stringResource(R.string.rate_app_sub))
        }
    )
}