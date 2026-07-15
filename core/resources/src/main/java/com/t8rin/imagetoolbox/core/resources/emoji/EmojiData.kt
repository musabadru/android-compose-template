
package com.t8rin.imagetoolbox.core.resources.emoji

import android.net.Uri
import androidx.annotation.StringRes
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.Stable
import androidx.compose.ui.graphics.vector.ImageVector
import kotlinx.collections.immutable.ImmutableList

@Stable
@Immutable
data class EmojiData(
    @StringRes val title: Int,
    val icon: ImageVector,
    val emojis: ImmutableList<Uri>
)