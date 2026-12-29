package com.glowled.app.ui

/** Pure eligibility rule for the optional no-Accessibility black handoff. */
internal object DarkCurtainPolicy {
    const val MAX_WAIT_MS = 20_000L

    fun shouldEnter(
        enabled: Boolean,
        preview: Boolean,
        canTurnScreenOff: Boolean,
        hadNotification: Boolean,
        hasNotification: Boolean,
        hasContent: Boolean,
        appEnabled: Boolean,
        interactive: Boolean,
        locked: Boolean,
    ): Boolean = enabled && !preview && !canTurnScreenOff && hadNotification &&
        !hasNotification && !hasContent && appEnabled && interactive && locked
}
