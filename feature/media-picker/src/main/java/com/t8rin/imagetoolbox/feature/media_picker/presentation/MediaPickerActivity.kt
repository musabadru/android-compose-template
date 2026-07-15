package com.t8rin.imagetoolbox.feature.media_picker.presentation

import androidx.compose.runtime.Composable
import com.arkivanov.decompose.retainedComponent
import com.t8rin.imagetoolbox.core.ui.utils.ComposeActivity
import com.t8rin.imagetoolbox.feature.media_picker.presentation.components.MediaPickerRootContent
import com.t8rin.imagetoolbox.feature.media_picker.presentation.screenLogic.MediaPickerComponent
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class MediaPickerActivity : ComposeActivity() {

    @Inject
    lateinit var componentFactory: MediaPickerComponent.Factory

    private val component: MediaPickerComponent by lazy {
        retainedComponent(factory = componentFactory::invoke)
    }

    @Composable
    override fun Content() = MediaPickerRootContent(component)

}