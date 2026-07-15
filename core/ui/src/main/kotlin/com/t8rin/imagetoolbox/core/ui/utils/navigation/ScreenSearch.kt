package com.t8rin.imagetoolbox.core.ui.utils.navigation

import com.t8rin.imagetoolbox.core.ui.utils.helper.ContextUtils.getStringEnglish
import com.t8rin.imagetoolbox.core.utils.appContext

fun Screen.matchesSearchQuery(query: String): Boolean {
    val trimmedQuery = query.trim()

    if (trimmedQuery.isEmpty()) return true

    val searchableText = listOf(
        appContext.getString(title),
        appContext.getString(subtitle),
        appContext.getStringEnglish(title),
        appContext.getStringEnglish(subtitle),
        simpleName.replace("_", " ")
    ).joinToString(separator = " ")

    return searchableText.contains(
        other = trimmedQuery,
        ignoreCase = true
    ) || trimmedQuery.split(Regex("\\s+")).all { word ->
        searchableText.contains(
            other = word,
            ignoreCase = true
        )
    }
}
