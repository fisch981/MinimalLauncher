package de.fisch981.minimallauncher.data.update

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.content.ContextCompat
import de.fisch981.minimallauncher.MainActivity
import de.fisch981.minimallauncher.R

object AppUpdateNotifier {

    const val CHANNEL_ID = "minimal_launcher_updates"
    const val NOTIFICATION_ID = 4201
    const val EXTRA_OPEN_UPDATE_DIALOG = "de.fisch981.minimallauncher.OPEN_UPDATE_DIALOG"

    fun hasNotificationPermission(context: Context): Boolean {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.POST_NOTIFICATIONS
            ) == PackageManager.PERMISSION_GRANTED
        } else {
            true
        }
    }

    fun showUpdateAvailableNotification(
        context: Context,
        release: AppUpdateRelease,
        isReadyToInstall: Boolean,
        isGerman: Boolean
    ): Boolean {
        if (!hasNotificationPermission(context)) return false
        val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as? NotificationManager
            ?: return false

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channelName = if (isGerman) "App-Updates" else "App updates"
            val channelDesc = if (isGerman) {
                "Benachrichtigungen über neue MinimalLauncher-Versionen"
            } else {
                "Notifications for new MinimalLauncher releases"
            }
            val channel = NotificationChannel(
                CHANNEL_ID,
                channelName,
                NotificationManager.IMPORTANCE_DEFAULT
            ).apply {
                description = channelDesc
                setShowBadge(false)
            }
            manager.createNotificationChannel(channel)
        }

        val intent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_SINGLE_TOP
            putExtra(EXTRA_OPEN_UPDATE_DIALOG, true)
        }
        val pendingIntent = PendingIntent.getActivity(
            context,
            NOTIFICATION_ID,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val title = if (isGerman) {
            "MinimalLauncher v${release.versionName}"
        } else {
            "MinimalLauncher v${release.versionName}"
        }
        val text = if (isReadyToInstall) {
            if (isGerman) "Update im WLAN geladen – zum Installieren tippen"
            else "Update downloaded on Wi-Fi – tap to install"
        } else {
            if (isGerman) "Neues Update verfügbar – zum Ansehen tippen"
            else "New update available – tap to view"
        }

        val notification = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_update_notification)
            .setContentTitle(title)
            .setContentText(text)
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setAutoCancel(true)
            .setOnlyAlertOnce(true)
            .setContentIntent(pendingIntent)
            .build()

        manager.notify(NOTIFICATION_ID, notification)
        return true
    }

    fun createNotificationSettingsIntent(context: Context): Intent {
        return Intent(android.provider.Settings.ACTION_APP_NOTIFICATION_SETTINGS).apply {
            putExtra(android.provider.Settings.EXTRA_APP_PACKAGE, context.packageName)
        }
    }

    fun cancelUpdateNotification(context: Context) {
        val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as? NotificationManager ?: return
        manager.cancel(NOTIFICATION_ID)
    }
}
