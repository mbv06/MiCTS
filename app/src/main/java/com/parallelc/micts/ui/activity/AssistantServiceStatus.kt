package com.parallelc.micts.ui.activity

import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.HelpOutline
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.LifecycleResumeEffect
import com.parallelc.micts.AssistantService
import com.parallelc.micts.R

/** One line saying whether the assistant's service is set up and whether MiCTS may fix it; details behind "i". */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AssistantServiceStatus() {
    val context = LocalContext.current
    // System screens open from the activity itself, so Back comes back here. LocalContext is a
    // locale-overriding context here, so take the activity from the view that hosts the screen
    val activity = LocalView.current.context.findActivity()
    var status by remember { mutableStateOf(AssistantService.status(context)) }
    var showInfo by remember { mutableStateOf(false) }
    // The permission and the setting change outside the app, so re-read them on every return
    LifecycleResumeEffect(Unit) {
        status = AssistantService.status(context)
        onPauseOrDispose {}
    }

    ListItem(
        headlineContent = { Text(stringResource(R.string.status)) },
        supportingContent = {
            FlowRow(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                StatusMark(status.serviceOk, stringResource(R.string.status_service))
                StatusMark(status.canFix, stringResource(R.string.status_permission))
                StatusMark(status.screenOk, stringResource(R.string.status_screen))
            }
        },
        trailingContent = {
            Row(verticalAlignment = Alignment.CenterVertically) {
                if (!status.isReady && activity != null) {
                    TextButton(onClick = {
                        AssistantService.guide(activity, status)
                        status = AssistantService.status(context)
                    }) {
                        Text(stringResource(R.string.fix))
                    }
                }
                IconButton(onClick = { showInfo = true }) {
                    Icon(Icons.Outlined.Info, contentDescription = null)
                }
            }
        }
    )

    if (showInfo) {
        val service = status.service
        AlertDialog(
            onDismissRequest = { showInfo = false },
            confirmButton = {
                TextButton(onClick = { showInfo = false }) { Text(stringResource(android.R.string.ok)) }
            },
            dismissButton = {
                if (activity != null) {
                    TextButton(onClick = {
                        showInfo = false
                        AssistantService.openSettings(activity)
                    }) { Text(stringResource(R.string.open_assistant_settings)) }
                }
            },
            title = { Text(stringResource(R.string.status)) },
            text = {
                SelectionContainer {
                    Column {
                        InfoSection(
                            stringResource(R.string.assistant_service),
                            when {
                                status.assistant == null -> stringResource(R.string.assistant_not_chosen)
                                !status.assistantOk -> stringResource(R.string.assistant_not_google)
                                service == null -> stringResource(R.string.assistant_service_unset)
                                else -> stringResource(R.string.assistant_service_set, service.className.substringAfterLast('.'))
                            }
                        )
                        InfoSection(
                            stringResource(R.string.fix_permission),
                            if (status.canFix) stringResource(R.string.fix_permission_granted)
                            else stringResource(R.string.fix_permission_missing, context.packageName)
                        )
                        InfoSection(
                            stringResource(R.string.screen_access),
                            stringResource(if (status.screenAccess) R.string.screen_access_on else R.string.screen_access_off)
                        )
                    }
                }
            }
        )
    }
}

internal tailrec fun Context.findActivity(): Activity? = when (this) {
    is Activity -> this
    is ContextWrapper -> baseContext.findActivity()
    else -> null
}

/** [ok] null means not known yet */
@Composable
internal fun StatusMark(ok: Boolean?, label: String) {
    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
        Icon(
            imageVector = when (ok) {
                true -> Icons.Filled.CheckCircle
                false -> Icons.Filled.Cancel
                null -> Icons.AutoMirrored.Outlined.HelpOutline
            },
            contentDescription = null,
            tint = when (ok) {
                true -> MaterialTheme.colorScheme.primary
                false -> MaterialTheme.colorScheme.error
                null -> MaterialTheme.colorScheme.onSurfaceVariant
            },
            modifier = Modifier.size(16.dp)
        )
        Text(label)
    }
}

@Composable
private fun InfoSection(title: String, body: String) {
    Text(title, fontWeight = FontWeight.Bold)
    Text(body, modifier = Modifier.padding(bottom = 12.dp))
}
