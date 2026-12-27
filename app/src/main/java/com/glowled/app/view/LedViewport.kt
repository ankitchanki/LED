package com.glowled.app.view

import kotlin.math.max
import kotlin.math.min

/** Coordinate math shared by the camera preview and edge perimeter, independent of Android. */
internal object LedViewport {
    data class Bounds(val left: Float, val top: Float, val right: Float, val bottom: Float)

    fun localCoordinate(screenCoordinate: Float, windowOrigin: Int): Float =
        screenCoordinate - windowOrigin

    fun usableGeometry(cx: Float, cy: Float, width: Float, height: Float): Boolean =
        cx.isFinite() && cy.isFinite() && width.isFinite() && height.isFinite() &&
            cx >= 0f && cy >= 0f && width > 0f && height > 0f

    /** Clip the screen rectangle to what this Window actually draws, then inset its
     * stroke. A status-bar exclusion therefore never puts the top segment off-canvas. */
    fun edgeBounds(
        screenWidth: Int, screenHeight: Int, viewWidth: Int, viewHeight: Int,
        originX: Int, originY: Int, strokeInset: Float,
    ): Bounds? {
        if (screenWidth <= 0 || screenHeight <= 0 || viewWidth <= 0 || viewHeight <= 0 ||
            !strokeInset.isFinite() || strokeInset < 0f) return null
        val left = max(0f, -originX.toFloat()) + strokeInset
        val top = max(0f, -originY.toFloat()) + strokeInset
        val right = min(viewWidth.toFloat(), screenWidth.toFloat() - originX) - strokeInset
        val bottom = min(viewHeight.toFloat(), screenHeight.toFloat() - originY) - strokeInset
        if (right <= left || bottom <= top) return null
        return Bounds(left, top, right, bottom)
    }
}
