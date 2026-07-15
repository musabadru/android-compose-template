
package com.template.compose.core.ui.widget.other

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import com.template.compose.core.resources.Icons
import androidx.compose.material3.FabPosition
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.template.compose.core.domain.APP_RELEASES
import com.template.compose.core.resources.R
import com.template.compose.core.resources.icons.ArrowBack
import com.template.compose.core.resources.icons.Block
import com.template.compose.core.resources.icons.Github
import com.template.compose.core.settings.presentation.provider.LocalSettingsState
import com.template.compose.core.ui.theme.Black
import com.template.compose.core.ui.theme.White
import com.template.compose.core.ui.widget.enhanced.EnhancedFloatingActionButton
import com.template.compose.core.ui.widget.enhanced.EnhancedIconButton
import com.template.compose.core.ui.widget.enhanced.EnhancedTopAppBar
import com.template.compose.core.ui.widget.enhanced.EnhancedTopAppBarType
import com.template.compose.core.ui.widget.enhanced.enhancedVerticalScroll
import com.template.compose.core.ui.widget.image.SourceNotPickedWidget
import com.template.compose.core.ui.widget.text.AutoSizeText

@Composable
fun FeatureNotAvailableContent(
    title: @Composable () -> Unit,
    onGoBack: () -> Unit
) {
    val scrollBehavior = TopAppBarDefaults.exitUntilCollapsedScrollBehavior()
    val linkHandler = LocalUriHandler.current
    val settingsState = LocalSettingsState.current

    Scaffold(
        topBar = {
            EnhancedTopAppBar(
                type = EnhancedTopAppBarType.Large,
                scrollBehavior = scrollBehavior,
                title = title,
                navigationIcon = {
                    EnhancedIconButton(
                        onClick = onGoBack
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.ArrowBack,
                            contentDescription = stringResource(R.string.exit)
                        )
                    }
                },
                actions = {
                    TopAppBarEmoji()
                }
            )
        },
        floatingActionButtonPosition = when (settingsState.fabAlignment) {
            Alignment.BottomStart -> FabPosition.Start
            Alignment.BottomCenter -> FabPosition.Center
            else -> FabPosition.End
        },
        floatingActionButton = {
            EnhancedFloatingActionButton(
                onClick = {
                    linkHandler.openUri(APP_RELEASES)
                },
                containerColor = Black,
                contentColor = White,
                content = {
                    Spacer(Modifier.width(16.dp))
                    Icon(
                        imageVector = Icons.Rounded.Github,
                        contentDescription = stringResource(R.string.restart_app)
                    )
                    Spacer(Modifier.width(16.dp))
                    AutoSizeText(
                        text = stringResource(R.string.open_github_page),
                        maxLines = 1
                    )
                    Spacer(Modifier.width(16.dp))
                }
            )
        }
    ) {
        Column(
            modifier = Modifier
                .nestedScroll(scrollBehavior.nestedScrollConnection)
                .enhancedVerticalScroll(rememberScrollState())
                .fillMaxSize()
                .padding(it)
                .padding(20.dp)
        ) {
            SourceNotPickedWidget(
                onClick = {
                    linkHandler.openUri(APP_RELEASES)
                },
                text = stringResource(R.string.wallpapers_export_not_avaialbe),
                icon = Icons.TwoTone.Block,
                maxLines = Int.MAX_VALUE
            )
        }
    }
}