package com.glowled.app.view

import org.junit.Assert.*
import org.junit.Test

class LedViewportTest {
    @Test fun topEdgeRemainsInCanvasWithStatusBarInset() {
        val bounds = LedViewport.edgeBounds(1080, 2400, 1080, 2330, 0, 70, 3f)!!
        assertEquals(3f, bounds.top, 0.01f)
        assertEquals(2327f, bounds.bottom, 0.01f)
        assertEquals(3f, bounds.left, 0.01f)
        assertEquals(1077f, bounds.right, 0.01f)
    }

    @Test fun fullDisplayPreservesAllFourEdges() {
        assertEquals(
            LedViewport.Bounds(3f, 3f, 1077f, 2397f),
            LedViewport.edgeBounds(1080, 2400, 1080, 2400, 0, 0, 3f),
        )
    }

    @Test fun movedWindowUsesPhysicalVisibleIntersection() {
        val bounds = LedViewport.edgeBounds(1080, 2400, 1080, 2400, -12, -70, 4f)!!
        assertEquals(16f, bounds.left, 0.01f)
        assertEquals(74f, bounds.top, 0.01f)
        assertEquals(1076f, bounds.right, 0.01f)
        assertEquals(2396f, bounds.bottom, 0.01f)
    }

    @Test fun cameraCoordinatesRebaseWhenWindowMoves() {
        assertEquals(48f, LedViewport.localCoordinate(48f, 0), 0.01f)
        assertEquals(18f, LedViewport.localCoordinate(48f, 30), 0.01f)
        assertEquals(48f, LedViewport.localCoordinate(48f, 0), 0.01f)
        assertTrue(LedViewport.usableGeometry(540f, 48f, 20f, 20f))
        assertFalse(LedViewport.usableGeometry(0f, 0f, 0f, 0f))
        assertFalse(LedViewport.usableGeometry(Float.NaN, 48f, 20f, 20f))
        assertNull(LedViewport.edgeBounds(0, 0, 1080, 2400, 0, 0, 3f))
    }
}
