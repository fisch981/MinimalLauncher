package de.fisch981.minimallauncher

import de.fisch981.minimallauncher.data.model.SearchLimitPolicy
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class SearchLimitPolicyTest {

    private val now = 1_700_000_000_000L
    private val window = SearchLimitPolicy.WINDOW_MS

    @Test
    fun pruneTimestamps_dropsExpiredAndFutureEntries() {
        val list = listOf(
            now - window,           // expired (exactly 24h ago)
            now - window - 10_000L, // expired
            now - window + 1L,      // valid (1ms inside 24h)
            now - 5_000L,           // valid
            now,                    // valid
            now + 60_000L           // future (ignored)
        )
        val pruned = SearchLimitPolicy.pruneTimestamps(list, now)
        assertEquals(listOf(now - window + 1L, now - 5_000L, now), pruned)
    }

    @Test
    fun isSearchBlocked_andNextAvailableMs_workAcrossSlidingWindow() {
        val t1 = now - 20L * 60L * 60L * 1000L
        val t2 = now - 5L * 60L * 60L * 1000L
        val timestamps = listOf(t1, t2)

        assertFalse(SearchLimitPolicy.isSearchBlocked(false, 2, timestamps, now))
        assertTrue(SearchLimitPolicy.isSearchBlocked(true, 2, timestamps, now))
        assertEquals(0, SearchLimitPolicy.remainingCount(true, 2, timestamps, now))

        // Oldest timestamp (t1) expires in 4 hours
        val expectedWait = 4L * 60L * 60L * 1000L
        assertEquals(expectedWait, SearchLimitPolicy.nextSearchAvailableInMs(true, 2, timestamps, now))

        // Lowering limit to 1 while 2 are used -> still blocked, wait matches 2nd newest (t2)
        assertEquals(
            19L * 60L * 60L * 1000L,
            SearchLimitPolicy.nextSearchAvailableInMs(true, 1, timestamps, now)
        )
    }

    @Test
    fun disableAndIncrease_areLockedFor24Hours_whileDecreaseIsAlwaysAllowed() {
        val lockUntil = SearchLimitPolicy.nextLockAfterToggle(newEnabled = true, nowMs = now)
        assertEquals(now + window, lockUntil)

        // Immediately after enabling: cannot disable or increase, CAN decrease
        assertFalse(SearchLimitPolicy.canDisable(true, lockUntil, now + 1_000L))
        assertFalse(SearchLimitPolicy.canChangeLimit(true, 10, 11, lockUntil, now + 1_000L))
        assertTrue(SearchLimitPolicy.canChangeLimit(true, 10, 9, lockUntil, now + 1_000L))
        assertTrue(SearchLimitPolicy.canChangeLimit(true, 10, 1, lockUntil, now + 1_000L))

        // Decreasing keeps the existing lock timestamp
        val lockAfterDecrease = SearchLimitPolicy.nextLockAfterLimitChange(
            enabled = true,
            currentLimit = 10,
            newLimit = 5,
            currentLockedUntilMs = lockUntil,
            nowMs = now + 60_000L
        )
        assertEquals(lockUntil, lockAfterDecrease)

        // 1ms before 24h -> still locked
        assertFalse(SearchLimitPolicy.canDisable(true, lockUntil, lockUntil - 1L))
        assertFalse(SearchLimitPolicy.canChangeLimit(true, 5, 6, lockUntil, lockUntil - 1L))

        // At 24h -> both disable and increase are allowed again
        assertTrue(SearchLimitPolicy.canDisable(true, lockUntil, lockUntil))
        assertTrue(SearchLimitPolicy.canChangeLimit(true, 5, 6, lockUntil, lockUntil))

        // Increasing starts a fresh 24h cooldown
        val newLock = SearchLimitPolicy.nextLockAfterLimitChange(
            enabled = true,
            currentLimit = 5,
            newLimit = 8,
            currentLockedUntilMs = lockUntil,
            nowMs = lockUntil
        )
        assertEquals(lockUntil + window, newLock)
    }
}
