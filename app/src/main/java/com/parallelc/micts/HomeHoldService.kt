package com.parallelc.micts

import android.accessibilityservice.AccessibilityService
import android.app.ActivityManager
import android.app.KeyguardManager
import android.content.BroadcastReceiver
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.Build
import android.provider.Settings
import android.view.accessibility.AccessibilityEvent
import com.parallelc.micts.config.AppConfig.CONFIG_NAME
import com.parallelc.micts.config.AppConfig.DEFAULT_CONFIG
import com.parallelc.micts.config.AppConfig.KEY_VIBRATE
import com.parallelc.micts.ui.activity.triggerOrReport
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

/**
 * Holding Home triggers Circle to Search without root. ColorOS CN starts nothing for this hold
 * whatever the assistant setting says, and its navigation bar keys bypass key filtering, but the
 * system still closes its dialogs with the reason "assist" first, and any running app hears that.
 *
 * With gesture navigation nothing but Breeno's screen search hears a hold on the handle, so MiCTS
 * lets it open, closes it and triggers in its place. ColorOS freezes MiCTS for a few seconds while
 * Breeno starts, so Circle to Search comes late. The only events the service gets are Breeno's
 * windows opening, and it reads nothing on screen.
 */
class HomeHoldService : AccessibilityService() {
    companion object {
        private const val BREENO_SEARCH = "com.coloros.directui.ui.CollectInfoActivity"

        // Off by default: some may want the service for nothing, or Breeno's search left alone
        private const val KEY_ON = "home_hold"

        fun isOn(context: Context) =
            context.getSharedPreferences(CONFIG_NAME, Context.MODE_PRIVATE).getBoolean(KEY_ON, false)

        fun setOn(context: Context, on: Boolean) =
            context.getSharedPreferences(CONFIG_NAME, Context.MODE_PRIVATE).edit().putBoolean(KEY_ON, on).apply()

        // ColorOS's own action for holding Home or the gesture handle: Breeno's screen search
        private fun breenoHoldKey(handle: Boolean) =
            if (handle) "oplus_home_handle_wake_up_ocr_enable" else "oplus_home_button_wake_up_ocr_enable"

        /**
         * ColorOS passes this broadcast to an app in the background only if it may auto-launch, and
         * apps cannot read that permission, so hearing it in the background is the only proof
         */
        @Volatile
        var heardInBackground = false
            private set

        fun isEnabled(context: Context): Boolean {
            val self = ComponentName(context, HomeHoldService::class.java)
            return Settings.Secure.getString(context.contentResolver, Settings.Secure.ENABLED_ACCESSIBILITY_SERVICES)
                ?.split(':')?.any { ComponentName.unflattenFromString(it) == self } == true
        }

        fun gestureNav(context: Context) =
            Settings.Secure.getInt(context.contentResolver, "navigation_mode", 0) == 2

        /**
         * Whether ColorOS shows the gesture bar; hiding it also removes Breeno's hold on it. Only its
         * navigation settings can change it, a plain write is not picked up. Null on other ROMs.
         */
        fun gestureBarShown(context: Context): Boolean? = runCatching {
            Settings.Secure.getInt(context.contentResolver, "navbar_gesture_visibility") == 0
        }.getOrNull()

        /** Whether holding Home, or the [handle], opens Breeno; null on ROMs without that setting */
        fun breenoHold(context: Context, handle: Boolean): Boolean? = runCatching {
            Settings.Secure.getInt(context.contentResolver, breenoHoldKey(handle)) != 0
        }.getOrNull()

        /** Needs WRITE_SECURE_SETTINGS; returns false without it */
        fun setBreenoHold(context: Context, handle: Boolean, on: Boolean): Boolean = runCatching {
            Settings.Secure.putInt(context.contentResolver, breenoHoldKey(handle), if (on) 1 else 0)
        }.getOrDefault(false)
    }

    private val scope = MainScope()

    private val assistReceiver = object : BroadcastReceiver() {
        override fun onReceive(context: Context, intent: Intent) {
            val state = ActivityManager.RunningAppProcessInfo().also(ActivityManager::getMyMemoryState)
            if (state.importance > ActivityManager.RunningAppProcessInfo.IMPORTANCE_FOREGROUND) heardInBackground = true
            if (intent.getStringExtra("reason") != "assist" || !isOn(context)) return
            trigger()
        }
    }

    override fun onServiceConnected() {
        // Only sending this broadcast is restricted, the system's own still reaches receivers
        @Suppress("DEPRECATION")
        val filter = IntentFilter(Intent.ACTION_CLOSE_SYSTEM_DIALOGS)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            registerReceiver(assistReceiver, filter, RECEIVER_NOT_EXPORTED)
        } else {
            registerReceiver(assistReceiver, filter)
        }
    }

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        if (event?.eventType != AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED || event.className != BREENO_SEARCH) return
        // With buttons the hold is heard directly, and Breeno is left alone on the lock screen
        if (!isOn(this) || !gestureNav(this) || locked()) return
        performGlobalAction(GLOBAL_ACTION_BACK)
        scope.launch {
            // Let Breeno's screen close first, or it ends up in the screenshot
            delay(300)
            trigger()
        }
    }

    private fun locked() = getSystemService(KeyguardManager::class.java)?.isKeyguardLocked == true

    private fun trigger() {
        if (locked()) return
        val vibrate = getSharedPreferences(CONFIG_NAME, MODE_PRIVATE)
            .getBoolean(KEY_VIBRATE, DEFAULT_CONFIG[KEY_VIBRATE] as Boolean)
        scope.launch { triggerOrReport(this@HomeHoldService, vibrate) }
    }

    override fun onInterrupt() {}

    override fun onDestroy() {
        runCatching { unregisterReceiver(assistReceiver) }
        scope.cancel()
        super.onDestroy()
    }
}
