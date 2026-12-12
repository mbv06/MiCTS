package com.parallelc.micts

import android.Manifest
import android.app.Activity
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.provider.Settings
import android.service.voice.VoiceInteractionService
import android.util.Log
import android.widget.Toast
import com.parallelc.micts.ui.activity.LOG_TAG
import com.parallelc.micts.ui.activity.SettingsActivity

/**
 * ColorOS CN can leave the assistant's service unset while Google holds the assistant role,
 * and then there is nothing for showSessionFromSession to show. With WRITE_SECURE_SETTINGS
 * granted over adb, MiCTS sets it from the assistant's package.
 */
object AssistantService {
    private const val GOOGLE = "com.google.android.googlequicksearchbox"

    // Circle to Search needs Google and the screen; VISTrigger works with any voice assistant
    private val needsGoogle get() = BuildConfig.APP_NAME == "MiCTS"

    data class Status(
        /** Package of the default assistant, null if none is chosen */
        val assistant: String?,
        /** The system's voice_interaction_service, null if unset */
        val service: ComponentName?,
        /** WRITE_SECURE_SETTINGS is granted, so an unset service can be set */
        val canFix: Boolean,
        /** The assistant may read the screen's content and take a screenshot of it */
        val screenAccess: Boolean,
    ) {
        /** The default assistant is the one this app triggers */
        val assistantOk get() = assistant != null && (!needsGoogle || assistant == GOOGLE)
        val isUnset get() = assistantOk && service == null
        val serviceOk get() = assistantOk && service != null
        val screenOk get() = !needsGoogle || screenAccess
        val isReady get() = serviceOk && screenOk
    }

    fun status(context: Context): Status {
        val resolver = context.contentResolver
        return Status(
            assistant = Settings.Secure.getString(resolver, "assistant")
                ?.let(ComponentName::unflattenFromString)?.packageName,
            service = Settings.Secure.getString(resolver, "voice_interaction_service")
                ?.let(ComponentName::unflattenFromString),
            canFix = context.checkSelfPermission(Manifest.permission.WRITE_SECURE_SETTINGS) == PackageManager.PERMISSION_GRANTED,
            // The system treats an unset value as on; if a ROM hides these, don't report a problem
            screenAccess = runCatching {
                Settings.Secure.getInt(resolver, "assist_structure_enabled", 1) != 0 &&
                    Settings.Secure.getInt(resolver, "assist_screenshot_enabled", 1) != 0
            }.getOrDefault(true),
        )
    }

    /**
     * Takes the next step towards a working setup: asks for Google as the assistant, sets up its
     * service, or asks for screen access. System screens open on top of [host] so Back returns
     * to it; with [withAppSettings] the MiCTS settings go underneath, for launches that have no
     * MiCTS screen of their own.
     * @return false if there was nothing to do
     */
    fun guide(host: Activity, status: Status = status(host), withAppSettings: Boolean = false): Boolean {
        if (!status.assistantOk) {
            toast(host, if (needsGoogle) R.string.toast_choose_google else R.string.toast_choose_assistant)
            openSettings(host, withAppSettings)
            return true
        }
        var fixed = false
        if (status.isUnset) {
            if (!status.canFix) {
                toast(host, R.string.toast_need_permission)
                if (withAppSettings) host.startActivity(appSettingsIntent(host))
                return true
            }
            fixed = ensure(host)
        }
        if (!status.screenOk) {
            toast(host, R.string.toast_enable_screen_access)
            openSettings(host, withAppSettings)
            return true
        }
        return fixed
    }

    /**
     * Opens the screen where the default assistant and its screen access are chosen.
     * The role screen itself needs MANAGE_ROLE_HOLDERS, but VOICE_INPUT_SETTINGS leads there.
     */
    fun openSettings(host: Activity, withAppSettings: Boolean = false) {
        for (action in listOf(Settings.ACTION_VOICE_INPUT_SETTINGS, Settings.ACTION_MANAGE_DEFAULT_APPS_SETTINGS)) {
            try {
                if (withAppSettings) {
                    host.startActivities(arrayOf(appSettingsIntent(host), Intent(action)))
                } else {
                    host.startActivity(Intent(action))
                }
                return
            } catch (e: Exception) {
                Log.w(LOG_TAG, "cannot open $action", e)
            }
        }
    }

    /** Sets the service if it is unset; returns true if it was written. */
    @Suppress("DEPRECATION")
    fun ensure(context: Context): Boolean = runCatching {
        val status = status(context)
        if (!status.isUnset) return false
        if (!status.canFix) {
            Log.w(LOG_TAG, "assistant service is unset, but WRITE_SECURE_SETTINGS is missing to set it")
            return false
        }
        val service = context.packageManager.queryIntentServices(
            Intent(VoiceInteractionService.SERVICE_INTERFACE).setPackage(status.assistant), 0
        ).firstOrNull()?.serviceInfo ?: return false
        Settings.Secure.putString(
            context.contentResolver, "voice_interaction_service",
            ComponentName(service.packageName, service.name).flattenToString()
        )
    }.onFailure { e ->
        Log.e(LOG_TAG, "could not set the assistant service", e)
    }.getOrDefault(false)

    // SettingsActivity lives in its own task, so it never takes over a later tap on the app icon;
    // a fresh task each time keeps leftover copies from piling up
    private fun appSettingsIntent(context: Context) = Intent(context, SettingsActivity::class.java)
        .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK)

    private fun toast(context: Context, text: Int) = Toast.makeText(context, text, Toast.LENGTH_LONG).show()
}
