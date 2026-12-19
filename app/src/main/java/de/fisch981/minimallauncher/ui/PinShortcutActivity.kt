package de.fisch981.minimallauncher.ui

import android.content.Context
import android.content.pm.LauncherApps
import android.os.Build
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import de.fisch981.minimallauncher.ui.theme.EnglishStrings
import de.fisch981.minimallauncher.ui.theme.GermanStrings
import java.util.Locale

class PinShortcutActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) {
            finish()
            return
        }

        val launcherApps = getSystemService(Context.LAUNCHER_APPS_SERVICE) as? LauncherApps
        if (launcherApps == null) {
            finish()
            return
        }

        val request = try {
            launcherApps.getPinItemRequest(intent)
        } catch (_: Exception) {
            null
        }

        if (request == null ||
            !request.isValid ||
            request.requestType != LauncherApps.PinItemRequest.REQUEST_TYPE_SHORTCUT
        ) {
            finish()
            return
        }

        val strings = if (Locale.getDefault().language.equals("de", ignoreCase = true)) {
            GermanStrings
        } else {
            EnglishStrings
        }

        val accepted = try {
            request.accept()
        } catch (e: Exception) {
            Toast.makeText(
                applicationContext,
                "Accept failed: ${e.javaClass.simpleName}",
                Toast.LENGTH_SHORT
            ).show()
            false
        }

        if (accepted) {
            Toast.makeText(
                applicationContext,
                strings.pinShortcutAddedToast,
                Toast.LENGTH_SHORT
            ).show()
        }

        finish()
    }
}
