
package com.t8rin.imagetoolbox.core.ui.widget.dialogs

import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.t8rin.imagetoolbox.core.resources.R
import com.t8rin.imagetoolbox.core.ui.widget.enhanced.EnhancedAlertDialog
import com.t8rin.imagetoolbox.core.ui.widget.enhanced.EnhancedButton
import com.t8rin.imagetoolbox.core.ui.widget.enhanced.EnhancedCircularProgressIndicator

@Composable
fun WantCancelLoadingDialog(
    visible: Boolean,
    onCancelLoading: () -> Unit,
    onDismissDialog: () -> Unit,
    modifier: Modifier = Modifier,
    isForSaving: Boolean = true,
) {
    EnhancedAlertDialog(
        visible = visible,
        onDismissRequest = onDismissDialog,
        confirmButton = {
            EnhancedButton(
                onClick = onDismissDialog
            ) {
                Text(stringResource(id = R.string.wait))
            }
        },
        title = {
            Text(stringResource(id = R.string.loading))
        },
        text = {
            Text(
                text = stringResource(
                    if (isForSaving) R.string.saving_almost_complete
                    else R.string.operation_almost_complete
                )
            )
        },
        dismissButton = {
            EnhancedButton(
                containerColor = MaterialTheme.colorScheme.secondaryContainer,
                onClick = onCancelLoading
            ) {
                Text(stringResource(id = R.string.cancel))
            }
        },
        icon = {
            EnhancedCircularProgressIndicator(
                modifier = Modifier.size(24.dp),
                trackColor = MaterialTheme.colorScheme.primary.copy(0.2f),
                strokeWidth = 3.dp
            )
        },
        modifier = modifier
    )
}