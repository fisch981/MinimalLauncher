package de.fisch981.minimallauncher.data.service

import de.fisch981.minimallauncher.data.model.AppNotificationItem
import de.fisch981.minimallauncher.data.model.NotificationActionItem

internal data class RankedNotification(
    val item: AppNotificationItem,
    val isGroupSummary: Boolean
)

internal data class RawNotificationAction(
    val originalIndex: Int,
    val title: String?,
    val hasIntent: Boolean,
    val hasRemoteInput: Boolean,
    val isReplySemanticAction: Boolean
)

internal object NotificationStateUtils {
    private val SYSTEM_NOISE_CATEGORIES = setOf("service", "sys", "status")
    private val USER_ACTIONABLE_ONGOING_CATEGORIES = setOf("alarm", "reminder", "event", "call")
    private val SYSTEM_NOISE_PACKAGES = setOf("android", "com.android.systemui")

    /**
     * Returns true when a notification represents an active or resumable media playback control,
     * which Android may keep in activeNotifications even after the user swipes it away.
     */
    fun isMediaNotification(
        hasMediaSession: Boolean,
        category: String?,
        template: String?
    ): Boolean {
        if (hasMediaSession) return true
        if (category.equals("transport", ignoreCase = true)) return true
        return template?.contains("MediaStyle", ignoreCase = true) == true
    }

    /**
     * Tracks normal clearable notifications as well as user-actionable or Android 14+ dismissible
     * non-FGS ongoing app notifications (such as upcoming alarms), while excluding media controls,
     * foreground services, low-importance ambient items, and system UI chrome.
     */
    fun shouldTrackNotification(
        packageName: String,
        isOngoing: Boolean,
        isForegroundService: Boolean,
        isClearable: Boolean,
        isNoClear: Boolean,
        hasMediaSession: Boolean,
        category: String?,
        template: String?,
        isLowImportance: Boolean,
        allowDismissibleOngoing: Boolean
    ): Boolean {
        if (isMediaNotification(hasMediaSession, category, template)) return false
        val normalizedCategory = category?.lowercase()
        if (normalizedCategory == "alarm") return true
        if (isForegroundService) return false
        if (!isOngoing && isClearable && !isNoClear) return true
        if (packageName in SYSTEM_NOISE_PACKAGES) return false
        if (normalizedCategory in SYSTEM_NOISE_CATEGORIES) return false
        if (normalizedCategory in USER_ACTIONABLE_ONGOING_CATEGORIES) return true
        if (isLowImportance) return false
        return allowDismissibleOngoing && isOngoing && !isNoClear
    }

    /**
     * Suppresses notifications the user already dismissed in the launcher unless a newer postTime
     * has arrived for the same key.
     */
    fun filterLocallyDismissed(
        items: List<RankedNotification>,
        dismissedKeyPostTimes: Map<String, Long>
    ): List<RankedNotification> {
        if (dismissedKeyPostTimes.isEmpty()) return items
        return items.filterNot { ranked ->
            val dismissedPostTime = dismissedKeyPostTimes[ranked.item.key] ?: return@filterNot false
            ranked.item.postTime <= dismissedPostTime
        }
    }

    /**
     * Drops locally dismissed keys once Android removes the notification or posts a newer update.
     */
    fun pruneDismissedKeys(
        dismissedKeyPostTimes: Map<String, Long>,
        liveActiveKeysWithPostTime: Map<String, Long>
    ): Map<String, Long> {
        if (dismissedKeyPostTimes.isEmpty()) return emptyMap()
        return dismissedKeyPostTimes.filter { (key, dismissedPostTime) ->
            val livePostTime = liveActiveKeysWithPostTime[key] ?: return@filter false
            livePostTime <= dismissedPostTime
        }
    }

    /**
     * Filters Android notification actions down to one-tap non-reply actions, preserving each
     * action's original index in Notification.actions for reliable execution.
     */
    fun filterOneTapActions(
        actions: List<RawNotificationAction>,
        maxCount: Int = 3
    ): List<NotificationActionItem> {
        if (actions.isEmpty() || maxCount <= 0) return emptyList()
        val seenTitles = HashSet<String>()
        val result = mutableListOf<NotificationActionItem>()
        for (raw in actions) {
            if (!raw.hasIntent || raw.hasRemoteInput || raw.isReplySemanticAction) continue
            val cleanTitle = raw.title?.trim() ?: continue
            if (cleanTitle.isEmpty()) continue
            if (!seenTitles.add(cleanTitle.lowercase())) continue
            result.add(NotificationActionItem(index = raw.originalIndex, title = cleanTitle))
            if (result.size >= maxCount) break
        }
        return result
    }

    /**
     * Places individual notifications before group summaries and orders each group newest-first.
     */
    fun sortPackageNotifications(items: List<RankedNotification>): List<AppNotificationItem> {
        return items
            .sortedWith(
                compareBy<RankedNotification> { it.isGroupSummary }
                    .thenByDescending { it.item.postTime }
            )
            .map { it.item }
    }

    /**
     * Removes [dismissedKeys] from [packageName]'s active notifications and drops the entry
     * altogether when no notifications remain.
     */
    fun removeDismissedKeys(
        current: Map<String, List<AppNotificationItem>>,
        packageName: String,
        dismissedKeys: Set<String>
    ): Map<String, List<AppNotificationItem>> {
        if (dismissedKeys.isEmpty() || !current.containsKey(packageName)) return current
        val remaining = current[packageName].orEmpty().filterNot { it.key in dismissedKeys }
        val updated = current.toMutableMap()
        if (remaining.isEmpty()) {
            updated.remove(packageName)
        } else {
            updated[packageName] = remaining
        }
        return updated
    }

    /**
     * Counts active notifications per package without double-counting synthetic group summaries
     * when individual child notifications are present.
     */
    fun countActiveNotifications(items: List<AppNotificationItem>): Int {
        if (items.isEmpty()) return 0
        val nonSummaryCount = items.count { !it.isGroupSummary }
        return if (nonSummaryCount > 0) nonSummaryCount else items.size
    }

    /**
     * Filters out synthetic group summaries when individual child notifications exist so popup
     * details do not repeat a redundant summary card.
     */
    fun visibleNotificationsForDisplay(items: List<AppNotificationItem>): List<AppNotificationItem> {
        if (items.any { !it.isGroupSummary }) {
            return items.filterNot { it.isGroupSummary }
        }
        return items
    }

    /**
     * Returns package names whose notifications are already rendered inline on the Home screen
     * (favorites, plus visible recently used apps) so the top notification section does not
     * display them a second time.
     */
    fun excludedPackagesForTopNotifications(
        favoritePackages: Collection<String>,
        recentPackages: Collection<String>,
        isRecentSectionVisible: Boolean,
        maxVisibleRecentApps: Int = 5
    ): Set<String> {
        val excluded = HashSet<String>(favoritePackages.size + maxVisibleRecentApps.coerceAtLeast(0))
        excluded.addAll(favoritePackages)
        if (isRecentSectionVisible && maxVisibleRecentApps > 0) {
            recentPackages.take(maxVisibleRecentApps).forEach { excluded.add(it) }
        }
        return excluded
    }
}
