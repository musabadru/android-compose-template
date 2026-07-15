
package com.t8rin.imagetoolbox.feature.help.presentation

import androidx.compose.runtime.Composable
import com.t8rin.imagetoolbox.feature.help.presentation.components.HelpListContent
import com.t8rin.imagetoolbox.feature.help.presentation.components.HelpState
import com.t8rin.imagetoolbox.feature.help.presentation.components.TutorialCategoryContent
import com.t8rin.imagetoolbox.feature.help.presentation.components.TutorialDetailContent
import com.t8rin.imagetoolbox.feature.help.presentation.screenLogic.HelpComponent

@Composable
fun HelpContent(
    component: HelpComponent
) {
    when (val state = component.state) {
        is HelpState.Categories -> {
            HelpListContent(
                categories = state.categories,
                filteredTips = component.filteredTips,
                isSearching = component.isSearching,
                searchKeyword = component.searchKeyword,
                onOpenCategory = component::openCategory,
                onOpenTip = component::openTip,
                onSearchingChange = component::updateIsSearching,
                onSearchKeywordChange = component::updateSearch,
                onGoBack = component.onGoBack
            )
        }

        is HelpState.TutorialCategory -> {
            TutorialCategoryContent(
                category = state.category,
                filteredTips = component.filteredTips,
                isSearching = component.isSearching,
                searchKeyword = component.searchKeyword,
                onOpenTip = component::openTip,
                onSearchingChange = component::updateIsSearching,
                onSearchKeywordChange = component::updateSearch,
                onGoBack = component.onGoBack
            )
        }

        is HelpState.TutorialDetails -> {
            TutorialDetailContent(
                tip = state.tip,
                onGoBack = component.onGoBack,
                onNavigate = component.onNavigate
            )
        }
    }
}