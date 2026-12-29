package com.glowled.app.core

import org.junit.After
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

class NotificationFallbackTest {
    @Before fun reset() = NotificationStore.clear()
    @After fun cleanup() = NotificationStore.clear()

    private fun entry(key: String, time: Long = 1, clearable: Boolean = true) =
        NotificationStore.Entry(key, "app", 0, time, clearable = clearable)

    @Test fun reconciliationDropsOnlyCheckedKeysMissingFromAndroid() {
        listOf("cleared", "live", "test-direct").forEach { NotificationStore.put(entry(it)) }
        assertTrue(NotificationStore.removeInactive(setOf("cleared", "live"), setOf("live")))
        assertNull(NotificationStore.get("cleared"))
        assertNotNull(NotificationStore.get("live"))
        assertNotNull(NotificationStore.get("test-direct"))
        assertFalse(NotificationStore.removeInactive(setOf("live"), setOf("live")))
    }

    @Test fun replacedNotificationUpdatesItsTimestampAndClearability() {
        NotificationStore.put(entry("key"))
        assertTrue(NotificationStore.replaceAll(listOf(entry("key", 2, false))))
        assertEquals(2L, NotificationStore.get("key")?.time)
        assertFalse(NotificationStore.get("key")!!.clearable)
        assertFalse(NotificationStore.replaceAll(listOf(entry("key", 2, false))))
    }

    @Test fun dismissOnlySuppressesConfirmedOldGenerations() {
        val gate = DismissedNotifications()
        gate.request("key", 42L, 100L)
        assertFalse(gate.isConfirmedStale("key", 42L, 110L))
        gate.confirmAbsent(setOf("key"), 120L)
        assertFalse(gate.isConfirmedStale("key", 42L, 130L))
        gate.confirmAbsent(emptySet(), 140L, checked = setOf("other"))
        assertFalse(gate.isConfirmedStale("key", 42L, 150L))
        gate.confirmAbsent(emptySet(), 160L)
        assertTrue(gate.isConfirmedStale("key", 42L, 170L))
        assertFalse(gate.isConfirmedStale("key", 43L, 180L))
        assertFalse(gate.isConfirmedStale("key", 42L, 30_101L))
    }

    @Test fun lateRemovalDoesNotConfirmNewerDismissRequest() {
        val gate = DismissedNotifications()
        gate.request("key", 42L, 100L)
        gate.confirmRemoved("key", 41L, 110L)
        assertFalse(gate.isConfirmedStale("key", 42L, 120L))
        gate.confirmRemoved("key", 42L, 130L)
        assertTrue(gate.isConfirmedStale("key", 42L, 140L))
    }

    @Test fun swipeRequiresClearHorizontalMovementInEitherDirection() {
        assertTrue(PeekSwipe.isHorizontal(60f, 6f, 48f))
        assertTrue(PeekSwipe.isHorizontal(-60f, -6f, 48f))
        assertFalse(PeekSwipe.isHorizontal(45f, 4f, 48f))
        assertFalse(PeekSwipe.isHorizontal(80f, 65f, 48f))
        assertFalse(PeekSwipe.isHorizontal(5f, 75f, 48f))
    }
}
