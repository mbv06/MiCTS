package com.parallelc.micts.ui.activity

import android.app.Activity
import android.content.Intent
import android.provider.Settings
import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.LifecycleResumeEffect
import com.parallelc.micts.HomeHoldService
import com.parallelc.micts.R

/**
 * Switches holding Home on and off and, while on, says whether it can trigger: the service is on
 * and, on ColorOS, with buttons MiCTS may auto-launch and Breeno stays out, with gestures the bar
 * is shown and Breeno answers the hold on it.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun HomeHoldStatus() {
    val context = LocalContext.current
    val activity = LocalView.current.context.findActivity()
    var on by remember { mutableStateOf(HomeHoldService.isOn(context)) }
    var enabled by remember { mutableStateOf(HomeHoldService.isEnabled(context)) }
    var gesture by remember { mutableStateOf(HomeHoldService.gestureNav(context)) }
    var barShown by remember { mutableStateOf(HomeHoldService.gestureBarShown(context)) }
    var breenoHold by remember { mutableStateOf(HomeHoldService.breenoHold(context, gesture)) }
    var heard by remember { mutableStateOf(HomeHoldService.heardInBackground) }
    fun refresh() {
        enabled = HomeHoldService.isEnabled(context)
        gesture = HomeHoldService.gestureNav(context)
        barShown = HomeHoldService.gestureBarShown(context)
        breenoHold = HomeHoldService.breenoHold(context, gesture)
        heard = HomeHoldService.heardInBackground
    }
    // All of these change outside the app, so re-read them on every return
    LifecycleResumeEffect(Unit) {
        refresh()
        onPauseOrDispose {}
    }

    // Only ColorOS has Breeno's hold, and only it keeps the broadcast from apps without auto-launch.
    // With gestures MiCTS hears the hold through Breeno's window instead, which needs no auto-launch
    val colorOS = breenoHold != null
    val autoLaunch = if (!colorOS || gesture || heard) true else null
    val barOk = !colorOS || !gesture || barShown != false
    val breenoOk = !colorOS || breenoHold == gesture
    val ready = enabled && autoLaunch == true && barOk && breenoOk

    ListItem(
        headlineContent = { Text(stringResource(R.string.home_hold)) },
        supportingContent = {
            Column {
                Text(stringResource(if (gesture) R.string.home_hold_gestures_note else R.string.home_hold_buttons_note))
                if (on) {
                    FlowRow(
                        modifier = Modifier.padding(top = 4.dp),
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        StatusMark(enabled, stringResource(R.string.status_service))
                        if (colorOS) {
                            if (gesture) {
                                StatusMark(barOk, stringResource(R.string.status_gesture_bar))
                            } else {
                                StatusMark(autoLaunch, stringResource(R.string.status_auto_launch))
                            }
                            StatusMark(
                                breenoOk,
                                stringResource(if (gesture) R.string.status_breeno_handle else R.string.status_breeno_off)
                            )
                        }
                    }
                    if (enabled && autoLaunch == null) {
                        Text(stringResource(R.string.auto_launch_unknown), style = MaterialTheme.typography.bodySmall)
                    }
                    if (!ready && activity != null) {
                        TextButton(onClick = {
                            fixHomeHold(activity, enabled, autoLaunch, barOk, breenoOk, gesture)
                            refresh()
                        }) {
                            Text(stringResource(R.string.fix))
                        }
                    }
                }
            }
        },
        trailingContent = {
            Switch(checked = on, onCheckedChange = {
                on = it
                HomeHoldService.setOn(context, it)
            })
        }
    )
}

/**
 * Takes the next step: turn the service on, show the gesture bar, set Breeno's hold for the
 * [gesture] mode, allow auto-launch.
 */
private fun fixHomeHold(
    host: Activity, enabled: Boolean, autoLaunch: Boolean?, barOk: Boolean, breenoOk: Boolean, gesture: Boolean
) {
    if (!enabled) {
        // The service's own page needs OPEN_ACCESSIBILITY_DETAILS_SETTINGS, which only the system has
        toast(host, R.string.toast_enable_home_hold)
        open(host, Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS))
        return
    }
    if (!barOk) {
        // Only ColorOS's navigation settings can show the bar, a plain write is not picked up
        toast(host, R.string.toast_show_gesture_bar)
        openNavigationSettings(host)
        return
    }
    if (!breenoOk) {
        // With gestures Breeno has to open for MiCTS to notice the hold, with buttons it must not
        if (!HomeHoldService.setBreenoHold(host, handle = gesture, on = gesture)) {
            toast(host, if (gesture) R.string.toast_turn_on_breeno_handle else R.string.toast_turn_off_breeno_hold)
            openNavigationSettings(host)
            return
        }
        toast(host, if (gesture) R.string.toast_breeno_handle_on else R.string.toast_breeno_hold_off)
    }
    if (autoLaunch == null) {
        // ColorOS closes both its apps page and the auto-launch list to other apps
        toast(host, R.string.toast_allow_auto_launch)
        open(host, Intent(Settings.ACTION_SETTINGS))
    }
}

/** ColorOS's own "System navigation" page, with the gesture bar and Breeno's hold on it */
private fun openNavigationSettings(host: Activity) {
    if (!open(host, Intent("com.android.settings.NAVIGATION_MODE_SETTINGS"))) open(host, Intent(Settings.ACTION_SETTINGS))
}

/** @return false if nothing could be opened */
private fun open(host: Activity, intent: Intent) = runCatching { host.startActivity(intent) }
    .onFailure { e -> Log.w(LOG_TAG, "cannot open ${intent.action}", e) }
    .isSuccess

private fun toast(host: Activity, text: Int) = Toast.makeText(host, text, Toast.LENGTH_LONG).show()
