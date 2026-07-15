
package com.t8rin.imagetoolbox.feature.help.domain

import com.t8rin.imagetoolbox.feature.help.domain.model.HelpCategory
import com.t8rin.imagetoolbox.feature.help.domain.model.HelpTip

interface HelpRepository {

    val categories: List<HelpCategory>

    val tips: List<HelpTip>

    fun getTipsForCategory(category: HelpCategory): List<HelpTip>

    fun getTip(id: String): HelpTip?

    fun getCategory(categoryKey: String): HelpCategory?

}