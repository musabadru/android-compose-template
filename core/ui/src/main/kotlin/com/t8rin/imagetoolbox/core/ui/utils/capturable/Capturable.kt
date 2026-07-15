
package com.t8rin.imagetoolbox.core.ui.utils.capturable

import android.os.Build
import androidx.compose.ui.Modifier
import com.t8rin.imagetoolbox.core.ui.utils.capturable.impl.capturableNew
import com.t8rin.imagetoolbox.core.ui.utils.capturable.impl.capturableOld

/**
 * Adds a capture-ability on the Composable which can draw Bitmap from the Composable component.
 *
 * Example usage:
 *
 * ```
 *  val captureController = rememberCaptureController()
 *  val uiScope = rememberCoroutineScope()
 *
 *  // The content to be captured in to Bitmap
 *  Column(
 *      modifier = Modifier.capturable(captureController),
 *  ) {
 *      // Composable content
 *  }
 *
 *  Button(onClick = {
 *      // Capture content
 *      val bitmapAsync = captureController.captureAsync()
 *      try {
 *          val bitmap = bitmapAsync.await()
 *          // Do something with `bitmap`.
 *      } catch (error: Throwable) {
 *          // Error occurred, do something.
 *      }
 *  }) { ... }
 * ```
 *
 * @param controller A [com.t8rin.imagetoolbox.core.ui.utils.capturable.CaptureController] which gives control to capture the Composable content.
 */
fun Modifier.capturable(controller: CaptureController): Modifier {
    val sdk = Build.VERSION.SDK_INT

    return when {
        sdk > Build.VERSION_CODES.N -> capturableNew(controller)
        else -> capturableOld(controller)
    }
}
