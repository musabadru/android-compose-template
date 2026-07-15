
package com.t8rin.imagetoolbox.feature.media_picker.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.t8rin.imagetoolbox.core.ui.theme.White
import com.t8rin.imagetoolbox.core.ui.widget.modifier.advancedShadow
import com.t8rin.imagetoolbox.feature.media_picker.domain.model.Media

@Composable
fun MediaExtensionHeader(
    modifier: Modifier = Modifier,
    media: Media
) {
    Row(
        modifier = modifier
            .padding(8.dp)
            .padding(vertical = 2.dp)
            .advancedShadow(
                cornersRadius = 4.dp,
                shadowBlurRadius = 6.dp,
                alpha = 0.4f
            )
            .padding(horizontal = 2.dp),
        horizontalArrangement = Arrangement.End,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            modifier = Modifier,
            text = media.fileExtension.uppercase(),
            style = MaterialTheme.typography.labelMedium,
            color = White
        )
    }
}