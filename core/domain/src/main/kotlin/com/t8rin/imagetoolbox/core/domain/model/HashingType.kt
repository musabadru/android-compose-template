
package com.t8rin.imagetoolbox.core.domain.model

import com.t8rin.imagetoolbox.core.domain.model.HashingType.Companion.registerSecurityMessageDigests


@ConsistentCopyVisibility
/**
 * [HashingType] multiplatform domain wrapper for java MessageDigest, in order to add custom digests, you need to call [registerSecurityMessageDigests] when process created
 **/
data class HashingType private constructor(
    val digest: String,
    val name: String = digest
) {
    companion object {
        val MD5 = HashingType("MD5")
        val SHA_1 = HashingType("SHA-1")
        val SHA_224 = HashingType("SHA-224")
        val SHA_256 = HashingType("SHA-256")
        val SHA_384 = HashingType("SHA-384")
        val SHA_512 = HashingType("SHA-512")

        private var securityMessageDigests: List<String>? = null

        fun registerSecurityMessageDigests(digests: List<String>) {
            if (!securityMessageDigests.isNullOrEmpty()) {
                throw IllegalArgumentException("SecurityMessageDigests already registered")
            }
            securityMessageDigests = digests.distinctBy { it.replace("OID.", "").uppercase() }
        }

        val entries: List<HashingType> by lazy {
            val available = securityMessageDigests?.mapNotNull { messageDigest ->
                if (messageDigest.isEmpty()) null
                else {
                    val digest = messageDigest.replace("OID.", "")
                    SecureAlgorithmsMapping.findMatch(digest)?.let { mapping ->
                        HashingType(
                            digest = messageDigest,
                            name = mapping.algorithm
                        )
                    } ?: HashingType(digest = messageDigest)
                }
            }?.sortedBy { it.digest } ?: emptyList()

            listOf(
                MD5,
                SHA_1,
                SHA_224,
                SHA_256,
                SHA_384,
                SHA_512,
            ).let {
                it + available
            }.distinctBy { it.name.replace("-", "") }
        }

        fun fromString(
            digest: String?
        ): HashingType? = digest?.let {
            entries.find {
                it.digest == digest
            }
        }
    }
}