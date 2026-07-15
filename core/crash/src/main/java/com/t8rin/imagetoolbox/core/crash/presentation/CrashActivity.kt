
package com.t8rin.imagetoolbox.core.crash.presentation

import androidx.compose.runtime.Composable
import com.arkivanov.decompose.retainedComponent
import com.t8rin.imagetoolbox.core.crash.presentation.components.CrashHandler
import com.t8rin.imagetoolbox.core.crash.presentation.components.CrashRootContent
import com.t8rin.imagetoolbox.core.crash.presentation.screenLogic.CrashComponent
import com.t8rin.imagetoolbox.core.ui.utils.ComposeActivity
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class CrashActivity : ComposeActivity(), CrashHandler {

    @Inject
    lateinit var componentFactory: CrashComponent.Factory

    private val component: CrashComponent by lazy {
        retainedComponent { componentContext ->
            componentFactory(
                componentContext = componentContext,
                crashInfo = getCrashInfo()
            )
        }
    }

    @Composable
    override fun Content() = CrashRootContent(component = component)

}