
package com.t8rin.imagetoolbox.core.data.resource

import android.content.Context
import android.content.res.Configuration
import androidx.annotation.StringRes
import com.t8rin.imagetoolbox.core.domain.resource.ResourceManager
import dagger.hilt.android.qualifiers.ApplicationContext
import java.util.Locale
import javax.inject.Inject

internal class AndroidResourceManager @Inject constructor(
    @ApplicationContext private val context: Context
) : ResourceManager {

    override fun getString(
        resId: Int
    ): String = context.getString(resId)

    override fun getString(
        resId: Int,
        vararg formatArgs: Any
    ): String = context.getString(resId, *formatArgs)

    override fun getStringLocalized(
        resId: Int,
        language: String
    ): String = context.getStringLocalized(
        resId = resId,
        locale = Locale.forLanguageTag(language)
    )

    override fun getStringLocalized(
        resId: Int,
        language: String,
        vararg formatArgs: Any
    ): String = context.getStringLocalized(
        resId = resId,
        locale = Locale.forLanguageTag(language),
        formatArgs = formatArgs
    )

    private fun Context.getStringLocalized(
        @StringRes
        resId: Int,
        locale: Locale,
    ): String = createConfigurationContext(
        Configuration(resources.configuration).apply { setLocale(locale) }
    ).getText(resId).toString()

    private fun Context.getStringLocalized(
        @StringRes
        resId: Int,
        locale: Locale,
        vararg formatArgs: Any
    ): String = createConfigurationContext(
        Configuration(resources.configuration).apply { setLocale(locale) }
    ).getString(resId, *formatArgs)
}