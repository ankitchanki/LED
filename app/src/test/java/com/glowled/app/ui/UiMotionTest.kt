package com.glowled.app.ui

import org.junit.Assert.*
import org.junit.Test

class UiMotionTest {
    @Test fun paletteChangeMatchesActualRenderedTheme() {
        assertTrue(UiMotion.changesPalette("light", true, true))
        assertTrue(UiMotion.changesPalette("dark", false, false))
        assertTrue(UiMotion.changesPalette("system", false, true))
        assertFalse(UiMotion.changesPalette("system", true, true))
        assertFalse(UiMotion.changesPalette("light", false, true))
    }

    @Test fun swipeFadesSlightlyAndReversesWithFinger() {
        assertEquals(1f, UiMotion.alphaAtSwipe(0f), 0.001f)
        assertEquals(UiMotion.alphaAtSwipe(0.5f), UiMotion.alphaAtSwipe(-0.5f), 0.001f)
        assertTrue(UiMotion.alphaAtSwipe(0.5f) > UiMotion.alphaAtSwipe(1f))
        assertEquals(0.88f, UiMotion.alphaAtSwipe(5f), 0.001f)
    }

    @Test fun badgeLaneGrowsForLargeText() {
        assertEquals(48, UiMotion.setupTabHeightDp(1f))
        assertEquals(48, UiMotion.setupTabHeightDp(0.85f))
        assertTrue(UiMotion.setupTabHeightDp(1.5f) > 48)
        assertEquals(76, UiMotion.setupTabHeightDp(2f))
    }

    @Test fun tutorialNavigationStaysInBounds() {
        assertEquals(0, UiMotion.nextStep(0, -1, 8))
        assertEquals(1, UiMotion.nextStep(0, 1, 8))
        assertEquals(6, UiMotion.nextStep(7, -1, 8))
        assertEquals(7, UiMotion.nextStep(7, 1, 8))
        assertEquals(0, UiMotion.nextStep(0, 1, 0))
    }
}
