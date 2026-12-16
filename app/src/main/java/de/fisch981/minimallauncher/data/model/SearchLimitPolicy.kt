package de.fisch981.minimallauncher.data.model

data class SearchLimitState(
    val enabled: Boolean = false,
    val limit: Int = SearchLimitPolicy.DEFAULT_LIMIT,
    val lockedUntilMs: Long = 0L,
    val recentTimestampsMs: List<Long> = emptyList()
)

data class SearchLimitCommitResult(
    val enabled: Boolean,
    val limit: Int,
    val lockedUntilMs: Long
)

object SearchLimitPolicy {

    const val WINDOW_MS = 24L * 60L * 60L * 1000L
    const val MIN_LIMIT = 1
    const val MAX_LIMIT = 50
    const val DEFAULT_LIMIT = 10

    fun clampLimit(limit: Int): Int = limit.coerceIn(MIN_LIMIT, MAX_LIMIT)

    fun pruneTimestamps(timestampsMs: List<Long>, nowMs: Long): List<Long> {
        val cutoff = nowMs - WINDOW_MS
        return timestampsMs
            .asSequence()
            .filter { it in (cutoff + 1L)..nowMs }
            .sorted()
            .toList()
    }

    fun usedCount(timestampsMs: List<Long>, nowMs: Long): Int =
        pruneTimestamps(timestampsMs, nowMs).size

    fun remainingCount(
        enabled: Boolean,
        limit: Int,
        timestampsMs: List<Long>,
        nowMs: Long
    ): Int {
        if (!enabled) return Int.MAX_VALUE
        val clamped = clampLimit(limit)
        return (clamped - usedCount(timestampsMs, nowMs)).coerceAtLeast(0)
    }

    fun isSearchBlocked(
        enabled: Boolean,
        limit: Int,
        timestampsMs: List<Long>,
        nowMs: Long
    ): Boolean {
        if (!enabled) return false
        return usedCount(timestampsMs, nowMs) >= clampLimit(limit)
    }

    fun nextSearchAvailableInMs(
        enabled: Boolean,
        limit: Int,
        timestampsMs: List<Long>,
        nowMs: Long
    ): Long {
        if (!enabled) return 0L
        val clamped = clampLimit(limit)
        val pruned = pruneTimestamps(timestampsMs, nowMs)
        if (pruned.size < clamped) return 0L
        val releaseIdx = pruned.size - clamped
        return ((pruned[releaseIdx] + WINDOW_MS) - nowMs).coerceAtLeast(0L)
    }

    fun isRelaxLocked(enabled: Boolean, lockedUntilMs: Long, nowMs: Long): Boolean =
        enabled && lockedUntilMs > nowMs

    fun lockRemainingMs(enabled: Boolean, lockedUntilMs: Long, nowMs: Long): Long =
        if (isRelaxLocked(enabled, lockedUntilMs, nowMs)) {
            (lockedUntilMs - nowMs).coerceAtLeast(0L)
        } else {
            0L
        }

    fun canDisable(enabled: Boolean, lockedUntilMs: Long, nowMs: Long): Boolean =
        !enabled || nowMs >= lockedUntilMs

    fun canChangeLimit(
        enabled: Boolean,
        currentLimit: Int,
        newLimit: Int,
        lockedUntilMs: Long,
        nowMs: Long
    ): Boolean {
        val clamped = clampLimit(newLimit)
        if (!enabled) return true
        if (clamped <= clampLimit(currentLimit)) return true
        return nowMs >= lockedUntilMs
    }

    fun nextLockAfterToggle(newEnabled: Boolean, nowMs: Long): Long =
        if (newEnabled) nowMs + WINDOW_MS else 0L

    fun nextLockAfterLimitChange(
        enabled: Boolean,
        currentLimit: Int,
        newLimit: Int,
        currentLockedUntilMs: Long,
        nowMs: Long
    ): Long {
        if (!enabled) return 0L
        val clampedNew = clampLimit(newLimit)
        val clampedOld = clampLimit(currentLimit)
        return if (clampedNew > clampedOld) {
            nowMs + WINDOW_MS
        } else {
            currentLockedUntilMs
        }
    }

    fun commitSession(
        initialEnabled: Boolean,
        initialLimit: Int,
        initialLockedUntilMs: Long,
        draftEnabled: Boolean,
        draftLimit: Int,
        nowMs: Long
    ): SearchLimitCommitResult {
        val oldLimit = clampLimit(initialLimit)
        val newLimit = clampLimit(draftLimit)
        val wasLocked = isRelaxLocked(initialEnabled, initialLockedUntilMs, nowMs)

        val finalEnabled = if (wasLocked && !draftEnabled) true else draftEnabled
        val finalLimit = if (wasLocked && newLimit > oldLimit) oldLimit else newLimit

        val finalLockedUntilMs = when {
            !finalEnabled -> 0L
            !initialEnabled && finalEnabled -> nowMs + WINDOW_MS
            finalLimit > oldLimit -> nowMs + WINDOW_MS
            else -> initialLockedUntilMs
        }

        return SearchLimitCommitResult(
            enabled = finalEnabled,
            limit = finalLimit,
            lockedUntilMs = finalLockedUntilMs
        )
    }
}
