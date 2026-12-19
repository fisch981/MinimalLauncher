package de.fisch981.minimallauncher.data.model

import android.content.pm.ShortcutInfo
import android.graphics.Bitmap
import android.os.UserHandle
import java.text.Normalizer

data class AppItem(
    val packageName: String,
    val activityName: String,
    val label: String,
    val userHandle: UserHandle,
    val icon: Bitmap? = null,
    val isFavorite: Boolean = false,
    val isHidden: Boolean = false,
    val originalLabel: String = label,
    val shortcutId: String? = null,
    val shortcutInfo: ShortcutInfo? = null
) {
    val isPinnedShortcut: Boolean get() = shortcutId != null

    val key: String get() = "$packageName/$activityName#${userHandle.hashCode()}"

    val sortKey: String
        get() = normalizeSortKey(label)

    val initialChar: Char
        get() {
            val first = sortKey.firstOrNull()?.uppercaseChar() ?: '#'
            return if (first in 'A'..'Z') first else '#'
        }

    companion object {
        const val SHORTCUT_ACTIVITY_PREFIX = "__shortcut__:"

        fun shortcutActivityName(shortcutId: String): String =
            "$SHORTCUT_ACTIVITY_PREFIX$shortcutId"

        private val DIACRITICS_REGEX = Regex("\\p{Mn}+")

        fun normalizeSortKey(raw: String): String {
            val trimmed = raw.trim()
            if (trimmed.isEmpty()) return ""
            val decomposed = Normalizer.normalize(trimmed, Normalizer.Form.NFD)
            val stripped = DIACRITICS_REGEX.replace(decomposed, "")
            return stripped.replace("ß", "ss").replace("ẞ", "ss").lowercase()
        }

        val ALPHABETICAL_COMPARATOR: Comparator<AppItem> =
            compareBy<AppItem> { if (it.initialChar == '#') 1 else 0 }
                .thenBy { it.sortKey }
                .thenBy { it.label.lowercase() }
    }
}
