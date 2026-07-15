package com.t8rin.imagetoolbox.core.data.saving

import com.t8rin.imagetoolbox.core.domain.saving.RandomStringGenerator
import java.security.SecureRandom
import javax.inject.Inject

private const val CHARS = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz"

internal class AndroidRandomStringGenerator @Inject constructor() : RandomStringGenerator {

    private val secureRandom = SecureRandom()

    override fun generate(length: Int): String = buildString {
        repeat(length) {
            append(CHARS[secureRandom.nextInt(CHARS.length)])
        }
    }

}
