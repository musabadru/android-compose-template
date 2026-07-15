
package com.t8rin.imagetoolbox.feature.media_picker.presentation.components

import android.content.Intent
import android.net.Uri
import androidx.activity.ComponentActivity
import androidx.appcompat.app.AppCompatActivity.RESULT_OK
import com.t8rin.imagetoolbox.core.ui.utils.helper.toClipData

internal fun ComponentActivity.sendMediaAsResult(selectedMedia: List<Uri>) {
    val newIntent = Intent(
        if (selectedMedia.size == 1) Intent.ACTION_SEND
        else Intent.ACTION_SEND_MULTIPLE
    ).apply {
        if (selectedMedia.size == 1) {
            data = selectedMedia.first()
            clipData = selectedMedia.toClipData()
            putExtra(
                Intent.EXTRA_STREAM,
                selectedMedia.first()
            )
        } else {
            clipData = selectedMedia.toClipData()
            putParcelableArrayListExtra(
                Intent.EXTRA_STREAM,
                ArrayList(selectedMedia)
            )
        }
        addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
    }
    setResult(RESULT_OK, newIntent)

    finish()
}