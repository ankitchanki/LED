package com.glowled.app.ui

/**
 * Eligibility for an explicit tap on the background of the opaque notification activity.
 * The host relinquishes its own window only; Android/ColorOS controls the lock screen
 * and all biometric authentication. No synthetic fingerprint input or keyguard dismissal.
 */
internal object NativeLockTapPolicy {
    fun shouldHandOff(
        enabled: Boolean,
        uninterruptedTap: Boolean,
        preview: Boolean,
        activityHost: Boolean,
        canTurnScreenOff: Boolean,
        locked: Boolean,
        interactive: Boolean,
        hasNotification: Boolean,
        peekOpen: Boolean,
        unlockingRead: Boolean,
        ended: Boolean,
    ): Boolean = enabled && uninterruptedTap && !preview && activityHost && !canTurnScreenOff &&
        locked && interactive && hasNotification && !peekOpen && !unlockingRead && !ended
}
