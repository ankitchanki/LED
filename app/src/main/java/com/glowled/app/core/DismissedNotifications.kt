package com.glowled.app.core

/** Tracks recent dismiss requests; only Android-confirmed removals suppress old callbacks. */
internal class DismissedNotifications {
    private data class Record(val postedAt: Long, val expiresAt: Long, val confirmed: Boolean = false)
    private val records = LinkedHashMap<String, Record>()

    fun request(key: String, postedAt: Long, now: Long) {
        prune(now)
        records[key] = Record(postedAt, now + RETAIN_MS)
    }

    fun confirmRemoved(key: String, postedAt: Long, now: Long) {
        prune(now)
        val record = records[key] ?: return
        if (record.postedAt == postedAt) records[key] = record.copy(confirmed = true)
    }

    /** A missing key in a successful Android snapshot is confirmation; a present key is not. */
    fun confirmAbsent(active: Set<String>, now: Long, checked: Set<String>? = null) {
        prune(now)
        records.entries.forEach { entry ->
            if (entry.key !in active && (checked == null || entry.key in checked)) {
                entry.setValue(entry.value.copy(confirmed = true))
            }
        }
    }

    fun isConfirmedStale(key: String, postedAt: Long, now: Long): Boolean {
        prune(now)
        val record = records[key] ?: return false
        return record.confirmed && postedAt <= record.postedAt
    }

    private fun prune(now: Long) {
        records.entries.removeAll { it.value.expiresAt <= now }
    }

    companion object {
        private const val RETAIN_MS = 30_000L
    }
}
