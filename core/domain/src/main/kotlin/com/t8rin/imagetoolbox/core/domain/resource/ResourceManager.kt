
package com.t8rin.imagetoolbox.core.domain.resource

interface ResourceManager {

    fun getString(resId: Int): String

    fun getString(
        resId: Int,
        vararg formatArgs: Any
    ): String

    fun getStringLocalized(
        resId: Int,
        language: String
    ): String

    fun getStringLocalized(
        resId: Int,
        language: String,
        vararg formatArgs: Any
    ): String


}