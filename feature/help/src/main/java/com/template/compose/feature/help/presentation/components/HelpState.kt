
package com.template.compose.feature.help.presentation.components

import com.template.compose.feature.help.domain.model.HelpCategory
import com.template.compose.feature.help.domain.model.HelpTip

sealed interface HelpState {
    data class Categories(val categories: List<HelpCategory>) : HelpState

    data class TutorialCategory(val category: HelpCategory) : HelpState

    data class TutorialDetails(val tip: HelpTip) : HelpState
}