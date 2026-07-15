
package com.t8rin.imagetoolbox.core.domain.image.model

sealed interface ImageFrames {

    data object All : ImageFrames {
        override fun getFramePositions(
            frameCount: Int
        ): List<Int> = List(frameCount) { it + 1 }
    }

    data class ManualSelection(
        val framePositions: List<Int>
    ) : ImageFrames {
        override fun getFramePositions(
            frameCount: Int
        ): List<Int> = framePositions.filter { it - 1 < frameCount }
    }

    fun isEmpty(): Boolean = when (this) {
        All -> false
        is ManualSelection -> framePositions.isEmpty()
    }

    fun isNotEmpty(): Boolean = !isEmpty()

    fun getFramePositions(
        frameCount: Int
    ): List<Int>
}