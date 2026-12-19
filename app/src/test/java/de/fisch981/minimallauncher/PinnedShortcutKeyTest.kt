package de.fisch981.minimallauncher

import de.fisch981.minimallauncher.data.model.AppItem
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class PinnedShortcutKeyTest {

    @Test
    fun shortcutActivityNameUsesPrefixAndId() {
        val id = "webapp-12345"
        val activityName = AppItem.shortcutActivityName(id)
        assertEquals("__shortcut__:webapp-12345", activityName)
        assertTrue(activityName.startsWith(AppItem.SHORTCUT_ACTIVITY_PREFIX))
    }

    @Test
    fun differentShortcutsFromSamePackageProduceUniqueActivityNames() {
        val first = AppItem.shortcutActivityName("site-a")
        val second = AppItem.shortcutActivityName("site-b")
        assertNotEquals(first, second)
        assertNotEquals("com.google.android.apps.chrome.Main", first)
    }

    @Test
    fun isPinnedShortcutReflectsShortcutIdPresence() {
        val regularApp = AppItem(
            packageName = "com.android.chrome",
            activityName = "com.google.android.apps.chrome.Main",
            label = "Chrome",
            userHandle = android.os.UserHandle.getUserHandleForUid(0)
        )
        val shortcut = AppItem(
            packageName = "com.android.chrome",
            activityName = AppItem.shortcutActivityName("web-1"),
            label = "News",
            userHandle = android.os.UserHandle.getUserHandleForUid(0),
            shortcutId = "web-1"
        )

        assertFalse(regularApp.isPinnedShortcut)
        assertTrue(shortcut.isPinnedShortcut)
        assertNotEquals(regularApp.key, shortcut.key)
    }
}
