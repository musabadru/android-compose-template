
package com.t8rin.imagetoolbox.feature.help.domain.model

import com.t8rin.imagetoolbox.core.ui.utils.navigation.Screen

data class HelpTip(
    val id: String,
    val title: Int,
    val subtitle: Int,
    val icon: Any,
    val category: HelpCategory,
    val pages: List<HelpPage>,
    val deepLink: Screen? = null
)