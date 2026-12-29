package com.glowled.app.ui

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class NativeLockTapPolicyTest {
    private fun allowed(
        enabled: Boolean = true, uninterruptedTap: Boolean = true, preview: Boolean = false, activityHost: Boolean = true,
        accessibility: Boolean = false, locked: Boolean = true, interactive: Boolean = true,
        hasNotification: Boolean = true, peekOpen: Boolean = false,
        unlockingRead: Boolean = false, ended: Boolean = false,
    ) = NativeLockTapPolicy.shouldHandOff(
        enabled, uninterruptedTap, preview, activityHost, accessibility, locked, interactive,
        hasNotification, peekOpen, unlockingRead, ended,
    )

    @Test fun explicitTapCanReleaseALockedNotificationActivity() = assertTrue(allowed())

    @Test fun defaultPreviewAndAccessibilityKeepExistingGestures() {
        assertFalse(allowed(enabled = false))
        assertFalse(allowed(uninterruptedTap = false))
        assertFalse(allowed(preview = true))
        assertFalse(allowed(activityHost = false))
        assertFalse(allowed(accessibility = true))
    }

    @Test fun openPeekAndPendingReadAuthenticationNotInterrupted() {
        assertFalse(allowed(peekOpen = true))
        assertFalse(allowed(unlockingRead = true))
    }

    @Test fun neverHandsOffAnEndedUnlockedSleepingOrNotificationFreeSession() {
        assertFalse(allowed(ended = true))
        assertFalse(allowed(locked = false))
        assertFalse(allowed(interactive = false))
        assertFalse(allowed(hasNotification = false))
    }

    @Test fun onlyOneOfAll2048StatesIsEligible() {
        val eligible = (0 until 2048).count { mask ->
            fun flag(bit: Int) = (mask and (1 shl bit)) != 0
            NativeLockTapPolicy.shouldHandOff(
                flag(0), flag(1), flag(2), flag(3), flag(4), flag(5), flag(6),
                flag(7), flag(8), flag(9), flag(10),
            )
        }
        assertEquals(1, eligible)
    }
}
