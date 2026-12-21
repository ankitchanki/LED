package com.glowled.app.core

import kotlin.math.abs

internal object PeekSwipe {
    fun isHorizontal(dx: Float, dy: Float, threshold: Float): Boolean =
        abs(dx) >= threshold && abs(dx) > abs(dy) * 1.5f
}
