
package com.t8rin.imagetoolbox.core.data.image.utils

import coil3.gif.repeatCount
import coil3.request.ImageRequest
import com.awxkee.jxlcoder.coil.enableJxlAnimation
import com.t8rin.imagetoolbox.core.data.coil.SvgDecoderCompat

fun ImageRequest.Builder.static() = repeatCount(0)
    .enableJxlAnimation(false)
    .decoderFactory(SvgDecoderCompat.Factory(minimumSize = 2048))