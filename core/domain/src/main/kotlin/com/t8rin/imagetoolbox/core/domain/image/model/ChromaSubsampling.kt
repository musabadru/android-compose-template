
package com.t8rin.imagetoolbox.core.domain.image.model

enum class AvifChromaSubsampling {
    Auto,
    Yuv420,
    Yuv422,
    Yuv444,
    Yuv400,
    Lossless
}

enum class HeicChromaSubsampling {
    Yuv420,
    Yuv422,
    Yuv444
}

enum class VvcChroma {
    MONOCHROME,
    YUV_420,
    YUV_422,
    YUV_444
}

enum class VvcBitDepth {
    EIGHT,
    TEN,
    TWELVE
}