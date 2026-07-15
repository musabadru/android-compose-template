
package com.template.compose.feature.root.presentation.components.dialogs

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ProvideTextStyle
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.template.compose.core.domain.model.PerformanceClass
import com.template.compose.core.domain.utils.Flavor
import com.template.compose.core.resources.Icons
import com.template.compose.core.resources.R
import com.template.compose.core.resources.icons.Beta
import com.template.compose.core.resources.icons.MobileArrowDown
import com.template.compose.core.resources.icons.ReleaseAlert
import com.template.compose.core.resources.icons.Webhook
import com.template.compose.core.settings.presentation.model.isFirstLaunch
import com.template.compose.core.settings.presentation.provider.LocalSettingsState
import com.template.compose.core.ui.utils.helper.ContextUtils.isInstalledFromPlayStore
import com.template.compose.core.ui.utils.helper.ContextUtils.performanceClass
import com.template.compose.core.ui.widget.enhanced.EnhancedAlertDialog
import com.template.compose.core.ui.widget.enhanced.EnhancedButton
import com.template.compose.core.ui.widget.enhanced.enhancedVerticalScroll
import com.template.compose.core.ui.widget.modifier.ShapeDefaults
import com.template.compose.core.ui.widget.modifier.fadingEdges
import com.template.compose.core.ui.widget.preferences.PreferenceItem
import com.template.compose.core.ui.widget.preferences.PreferenceRowSwitch
import com.template.compose.core.ui.widget.saver.OneTimeEffect
import com.template.compose.core.utils.appContext

@Composable
internal fun FirstLaunchSetupDialog(
    toggleAllowBetas: () -> Unit,
    toggleShowUpdateDialog: () -> Unit,
    adjustPerformance: (PerformanceClass) -> Unit
) {
    val settingsState = LocalSettingsState.current
    var updateOnFirstOpen by rememberSaveable {
        mutableStateOf(false)
    }

    OneTimeEffect {
        updateOnFirstOpen = settingsState.isFirstLaunch(false)
        adjustPerformance(appContext.performanceClass)
    }

    EnhancedAlertDialog(
        visible = updateOnFirstOpen,
        onDismissRequest = {},
        icon = {
            Icon(
                imageVector = Icons.Rounded.MobileArrowDown,
                contentDescription = null
            )
        },
        title = {
            Text(stringResource(R.string.updates))
        },
        text = {
            val state = rememberScrollState()
            ProvideTextStyle(value = LocalTextStyle.current.copy(textAlign = TextAlign.Left)) {
                Column(
                    modifier = Modifier
                        .fadingEdges(
                            isVertical = true,
                            scrollableState = state,
                            scrollFactor = 1.1f
                        )
                        .enhancedVerticalScroll(state)
                        .padding(2.dp)
                ) {
                    if (Flavor.isFoss()) {
                        PreferenceItem(
                            title = stringResource(id = R.string.attention),
                            subtitle = stringResource(R.string.foss_update_checker_warning),
                            startIcon = Icons.Rounded.Webhook,
                            shape = ShapeDefaults.default,
                            modifier = Modifier.padding(bottom = 8.dp),
                            containerColor = MaterialTheme.colorScheme.surfaceContainerHighest
                        )
                    }
                    PreferenceRowSwitch(
                        shape = if (!appContext.isInstalledFromPlayStore()) {
                            ShapeDefaults.top
                        } else ShapeDefaults.default,
                        modifier = Modifier,
                        title = stringResource(R.string.check_updates),
                        subtitle = stringResource(R.string.check_updates_sub),
                        checked = settingsState.showUpdateDialogOnStartup,
                        onClick = {
                            toggleShowUpdateDialog()
                        },
                        startIcon = Icons.Rounded.ReleaseAlert
                    )
                    if (!appContext.isInstalledFromPlayStore()) {
                        Spacer(Modifier.height(4.dp))
                        PreferenceRowSwitch(
                            modifier = Modifier,
                            shape = ShapeDefaults.bottom,
                            title = stringResource(R.string.allow_betas),
                            subtitle = stringResource(R.string.allow_betas_sub),
                            checked = settingsState.allowBetas,
                            onClick = {
                                toggleAllowBetas()
                            },
                            startIcon = Icons.Rounded.Beta
                        )
                    }
                }
            }
        },
        confirmButton = {
            EnhancedButton(
                onClick = { updateOnFirstOpen = false }
            ) {
                Text(stringResource(id = R.string.ok))
            }
        }
    )
}