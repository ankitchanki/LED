package com.glowled.app.ui

import android.animation.ValueAnimator
import androidx.viewpager2.widget.ViewPager2
import kotlin.math.abs

/** Small, gesture-driven transitions; no timer or extra movement while content is at rest. */
internal object UiMotion {
    fun changesPalette(choice: String, renderedDark: Boolean, systemDark: Boolean): Boolean {
        val targetDark = when (choice) {
            "light" -> false
            "system" -> systemDark
            else -> true
        }
        return targetDark != renderedDark
    }

    fun alphaAtSwipe(position: Float): Float =
        1f - abs(position).coerceIn(0f, 1f) * 0.12f

    /** Leave a separate lane above the label; grow for accessibility font sizes. */
    fun setupTabHeightDp(fontScale: Float): Int =
        48 + (28f * (fontScale - 1f).coerceAtLeast(0f)).toInt()

    fun nextStep(current: Int, delta: Int, count: Int): Int =
        if (count <= 0) 0 else (current + delta).coerceIn(0, count - 1)
}

/**
 * ViewPager2 supplies the actual finger-tracking translation; the slight fade depends on
 * the current drag offset, so it reverses correctly and never delays a cancelled gesture.
 */
internal fun ViewPager2.installSwipeMotion() {
    if (ValueAnimator.areAnimatorsEnabled()) {
        setPageTransformer { page, position ->
            page.alpha = if (ValueAnimator.areAnimatorsEnabled()) UiMotion.alphaAtSwipe(position) else 1f
        }
    } else setPageTransformer(null)
}
