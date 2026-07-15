
package com.template.compose.feature.easter_egg.presentation.screenLogic

import com.arkivanov.decompose.ComponentContext
import com.template.compose.core.domain.coroutines.DispatchersHolder
import com.template.compose.core.ui.utils.BaseComponent
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject

class EasterEggComponent @AssistedInject internal constructor(
    @Assisted componentContext: ComponentContext,
    @Assisted val onGoBack: () -> Unit,
    dispatchersHolder: DispatchersHolder
) : BaseComponent(dispatchersHolder, componentContext) {

    @AssistedFactory
    fun interface Factory {
        operator fun invoke(
            componentContext: ComponentContext,
            onGoBack: () -> Unit,
        ): EasterEggComponent
    }

}