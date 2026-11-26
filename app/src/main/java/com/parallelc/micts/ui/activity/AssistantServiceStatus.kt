package com.parallelc.micts.ui.activity

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.material.icons.Icons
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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.LifecycleResumeEffect
import com.parallelc.micts.AssistantService
import com.parallelc.micts.R

/** One line saying whether the assistant's service is set up and whether MiCTS may fix it; details behind "i". */
@Composable
fun AssistantServiceStatus() {
    val context = LocalContext.current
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
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                StatusMark(status.service != null, stringResource(R.string.status_service))
                StatusMark(status.canFix, stringResource(R.string.status_permission))
            }
        },
        trailingContent = {
            Row(verticalAlignment = Alignment.CenterVertically) {
                if (status.isUnset && status.canFix) {
                    TextButton(onClick = {
                        AssistantService.ensure(context)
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
            title = { Text(stringResource(R.string.status)) },
            text = {
                SelectionContainer {
                    Column {
                        InfoSection(
                            stringResource(R.string.assistant_service),
                            when {
                                status.assistant == null -> stringResource(R.string.assistant_not_chosen)
                                service == null -> stringResource(R.string.assistant_service_unset)
                                else -> stringResource(R.string.assistant_service_set, service.className.substringAfterLast('.'))
                            }
                        )
                        InfoSection(
                            stringResource(R.string.fix_permission),
                            if (status.canFix) stringResource(R.string.fix_permission_granted)
                            else stringResource(R.string.fix_permission_missing, context.packageName)
                        )
                    }
                }
            }
        )
    }
}

@Composable
private fun StatusMark(ok: Boolean, label: String) {
    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
        Icon(
            imageVector = if (ok) Icons.Filled.CheckCircle else Icons.Filled.Cancel,
            contentDescription = null,
            tint = if (ok) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error,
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
