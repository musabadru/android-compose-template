
package com.t8rin.imagetoolbox.core.ui.widget.image

import android.graphics.Bitmap
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import com.t8rin.imagetoolbox.core.ui.utils.helper.ImageUtils.safeAspectRatio
import com.t8rin.imagetoolbox.core.ui.widget.modifier.container
import com.t8rin.imagetoolbox.core.ui.widget.modifier.shimmer
import com.t8rin.imagetoolbox.core.ui.widget.modifier.transparencyChecker

@Composable
fun SimplePicture(
    bitmap: Bitmap?,
    modifier: Modifier = Modifier,
    scale: ContentScale = ContentScale.Fit,
    boxModifier: Modifier = Modifier,
    enableContainer: Boolean = true,
    loading: Boolean = false,
    visible: Boolean = true
) {
    bitmap?.asImageBitmap()
        ?.takeIf { visible }
        ?.let {
            Box(
                modifier = boxModifier
                    .then(
                        if (enableContainer) {
                            Modifier
                                .container()
                                .padding(4.dp)
                        } else Modifier
                    ),
                contentAlignment = Alignment.Center
            ) {
                Picture(
                    model = it,
                    contentScale = scale,
                    contentDescription = null,
                    modifier = modifier
                        .aspectRatio(
                            it.safeAspectRatio
                        )
                        .clip(MaterialTheme.shapes.medium)
                        .transparencyChecker()
                        .shimmer(loading)
                )
            }
        }
}

//if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
//    val activity = LocalComponentActivity.current
//    DisposableEffect(it) {
//        activity.window.colorMode = if (bitmap.hasGainmap()) {
//            ActivityInfo.COLOR_MODE_HDR
//        } else ActivityInfo.COLOR_MODE_DEFAULT
//        onDispose {
//            activity.window.colorMode = ActivityInfo.COLOR_MODE_DEFAULT
//        }
//    }
//}