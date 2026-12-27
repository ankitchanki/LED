package com.glowled.app.ui

import org.junit.Assert.*
import org.junit.Test

class DarkCurtainPolicyTest {
    private fun allowed(
        enabled: Boolean = true, preview: Boolean = false, accessibility: Boolean = false,
        hadNotification: Boolean = true, hasNotification: Boolean = false, hasContent: Boolean = false,
        appEnabled: Boolean = true, interactive: Boolean = true, locked: Boolean = true,
    ) = DarkCurtainPolicy.shouldEnter(enabled, preview, accessibility, hadNotification, hasNotification,
        hasContent, appEnabled, interactive, locked)

    @Test fun onlyOptedInFinalClearOnLockedAwakePanelQualifies() {
        assertTrue(allowed())
        assertFalse(allowed(enabled = false))
        assertFalse(allowed(preview = true))
        assertFalse(allowed(accessibility = true))
        assertFalse(allowed(hadNotification = false))
        assertFalse(allowed(hasNotification = true))
        assertFalse(allowed(hasContent = true))
        assertFalse(allowed(appEnabled = false))
        assertFalse(allowed(interactive = false))
        assertFalse(allowed(locked = false))
        assertEquals(20_000L, DarkCurtainPolicy.MAX_WAIT_MS)
    }
}
