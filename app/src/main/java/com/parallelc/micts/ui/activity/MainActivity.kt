package com.parallelc.micts.ui.activity

import android.annotation.SuppressLint
import android.content.Context
import android.media.AudioAttributes
import android.os.Build
import android.os.Bundle
import android.os.IBinder
import android.os.SystemClock
import android.os.VibrationEffect
import android.os.Vibrator
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.lifecycleScope
import com.parallelc.micts.AssistantService
import com.parallelc.micts.BuildConfig
import com.parallelc.micts.R
import com.parallelc.micts.config.AppConfig.CONFIG_NAME
import com.parallelc.micts.config.AppConfig.DEFAULT_CONFIG
import com.parallelc.micts.config.AppConfig.KEY_ASYNC_TRIGGER
import com.parallelc.micts.config.AppConfig.KEY_DEFAULT_DELAY
import com.parallelc.micts.config.AppConfig.KEY_TILE_DELAY
import com.parallelc.micts.config.AppConfig.KEY_VIBRATE
import com.parallelc.micts.module
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withTimeoutOrNull
import org.lsposed.hiddenapibypass.HiddenApiBypass

const val LOG_TAG = BuildConfig.APP_NAME

@SuppressLint("PrivateApi")
fun triggerCircleToSearch(entryPoint: Int, context: Context?, vibrate: Boolean): Boolean {
    val result =  runCatching {
        val bundle = Bundle()
        if (BuildConfig.APP_NAME == "MiCTS") {
            bundle.putLong("invocation_time_ms", SystemClock.elapsedRealtime())
            bundle.putInt("omni.entry_point", entryPoint)
            bundle.putBoolean("micts_trigger", true)
        }
        val iVimsClass = Class.forName("com.android.internal.app.IVoiceInteractionManagerService")
        val vis = Class.forName("android.os.ServiceManager").getMethod("getService", String::class.java).invoke(null, "voiceinteraction")
        val vims = Class.forName("com.android.internal.app.IVoiceInteractionManagerService\$Stub").getMethod("asInterface", IBinder::class.java).invoke(null, vis)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
            HiddenApiBypass.invoke(iVimsClass, vims, "showSessionFromSession", null, bundle, 7, "hyperOS_home") as Boolean
        } else {
            HiddenApiBypass.invoke(iVimsClass, vims, "showSessionFromSession", null, bundle, 7) as Boolean
        }
    }.onFailure { e ->
        val errMsg = "triggerCircleToSearch invoke omni failed: " + e.stackTraceToString()
        module?.log(Log.ERROR, LOG_TAG, errMsg) ?: Log.e(LOG_TAG, errMsg)
    }.getOrDefault(false)
    if (result && vibrate && context != null) {
        runCatching {
            (context.getSystemService(Context.VIBRATOR_SERVICE) as Vibrator).run {
                val attr = AudioAttributes.Builder()
                    .setUsage(AudioAttributes.USAGE_ASSISTANCE_ACCESSIBILITY)
                    .setFlags(128)
                    .build()
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                    vibrate(VibrationEffect.createPredefined(VibrationEffect.EFFECT_CLICK), attr)
                } else {
                    vibrate(longArrayOf(0, 1, 75, 76), -1, attr)
                }
            }
        }.onFailure { e ->
            val errMsg = "triggerCircleToSearch vibrate failed: " + e.stackTraceToString()
            module?.log(Log.ERROR, LOG_TAG, errMsg) ?: Log.e(LOG_TAG, errMsg)
        }
    }
    return result
}

// Outlives MainActivity, for triggers that run after it has finished
private val processScope = MainScope()

/**
 * Google can leave its previous session marked as shown after Circle to Search has closed, and
 * then ignores every new call into it. Hiding it first lets the next call open a fresh one.
 * @return true if there was a session to hide
 */
@SuppressLint("PrivateApi")
private fun hideLeftoverSession(): Boolean = runCatching {
    val iVimsClass = Class.forName("com.android.internal.app.IVoiceInteractionManagerService")
    val vis = Class.forName("android.os.ServiceManager").getMethod("getService", String::class.java).invoke(null, "voiceinteraction")
    val vims = Class.forName("com.android.internal.app.IVoiceInteractionManagerService\$Stub").getMethod("asInterface", IBinder::class.java).invoke(null, vis)
    HiddenApiBypass.invoke(iVimsClass, vims, "hideSessionFromSession", null) as Boolean
}.onFailure { e ->
    Log.w(LOG_TAG, "could not hide the assistant session", e)
}.getOrDefault(false)

/** Triggers Circle to Search, sets up the assistant service if needed and says why it failed. */
private suspend fun triggerOrReport(context: Context, vibrate: Boolean) {
    // No pause after the hide: it reaches the assistant before the show over the same binder,
    // and any wait here would let a launcher's opening animation into the screenshot
    if (hideLeftoverSession()) Log.i(LOG_TAG, "hid a leftover assistant session")
    var result = triggerCircleToSearch(1, context, vibrate)
    if (!result && AssistantService.ensure(context)) {
        // Give the system a moment to pick up the new setting and bind the assistant
        for (attempt in 1..10) {
            delay(200)
            result = triggerCircleToSearch(1, context, vibrate)
            if (result) break
        }
    }
    if (!result) {
        if (AssistantService.status(context).isUnset) {
            Toast.makeText(context, context.getString(R.string.assistant_service_unset_toast), Toast.LENGTH_LONG).show()
        } else {
            Toast.makeText(context, context.getString(R.string.trigger_failed), Toast.LENGTH_SHORT).show()
        }
    }
}

class MainActivity : ComponentActivity() {
    private val windowFocused = CompletableDeferred<Unit>()

    override fun onWindowFocusChanged(hasFocus: Boolean) {
        super.onWindowFocusChanged(hasFocus)
        if (hasFocus) windowFocused.complete(Unit)
    }

    suspend fun delayAndTrigger(delayMs: Long, vibrate: Boolean, fromTile: Boolean = false) {
        if (fromTile) {
            // The tile collapses the shade while launching us; focus moves to our window once it has closed
            withTimeoutOrNull(2000) { windowFocused.await() }
        }
        if (delayMs > 0) {
            delay(delayMs)
        }
        triggerOrReport(this, vibrate)
        finish()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            window.isNavigationBarContrastEnforced = false
        }
        val prefs = getSharedPreferences(CONFIG_NAME, MODE_PRIVATE)
        val fromTile = intent.getBooleanExtra("from_tile", false)
        val key = if (fromTile) KEY_TILE_DELAY else KEY_DEFAULT_DELAY
        val delayMs = prefs.getLong(key, DEFAULT_CONFIG[key] as Long)
        val vibrate = prefs.getBoolean(KEY_VIBRATE, DEFAULT_CONFIG[KEY_VIBRATE] as Boolean)

        // Someone who has not set things up yet is taken to the right settings instead of getting
        // a failure; an unset service that MiCTS can set itself is handled by the trigger below
        val status = AssistantService.status(this)
        if (!status.assistantOk || !status.screenOk || (status.isUnset && !status.canFix)) {
            AssistantService.guide(this, status, withAppSettings = true)
            finish()
            return
        }

        if (!fromTile && delayMs > 0) {
            // A launcher keeps its app opening animation (black on ColorOS) behind us until we finish,
            // so leave at once and trigger from the process when the delay is over
            val app = applicationContext
            processScope.launch {
                delay(delayMs)
                triggerOrReport(app, vibrate)
            }
            finish()
            return
        }

        // Waiting for the shade to close needs a free main thread
        if (fromTile || prefs.getBoolean(KEY_ASYNC_TRIGGER, DEFAULT_CONFIG[KEY_ASYNC_TRIGGER] as Boolean)) {
            lifecycleScope.launch {
                delayAndTrigger(delayMs, vibrate, fromTile)
            }
        } else {
            runBlocking {
                delayAndTrigger(delayMs, vibrate)
            }
        }
    }
}
