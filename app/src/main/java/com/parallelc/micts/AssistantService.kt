package com.parallelc.micts

import android.Manifest
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.provider.Settings
import android.service.voice.VoiceInteractionService
import android.util.Log
import com.parallelc.micts.ui.activity.LOG_TAG

/**
 * ColorOS CN can leave the assistant's service unset while Google holds the assistant role,
 * and then there is nothing for showSessionFromSession to show. With WRITE_SECURE_SETTINGS
 * granted over adb, MiCTS sets it from the assistant's package.
 */
object AssistantService {
    data class Status(
        /** Package of the default assistant, null if none is chosen */
        val assistant: String?,
        /** The system's voice_interaction_service, null if unset */
        val service: ComponentName?,
        /** WRITE_SECURE_SETTINGS is granted, so an unset service can be set */
        val canFix: Boolean,
    ) {
        val isUnset get() = assistant != null && service == null
    }

    fun status(context: Context): Status {
        val resolver = context.contentResolver
        return Status(
            assistant = Settings.Secure.getString(resolver, "assistant")
                ?.let(ComponentName::unflattenFromString)?.packageName,
            service = Settings.Secure.getString(resolver, "voice_interaction_service")
                ?.let(ComponentName::unflattenFromString),
            canFix = context.checkSelfPermission(Manifest.permission.WRITE_SECURE_SETTINGS) == PackageManager.PERMISSION_GRANTED,
        )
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
}
