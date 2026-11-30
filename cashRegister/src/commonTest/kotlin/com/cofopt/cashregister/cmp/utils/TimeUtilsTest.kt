@file:OptIn(kotlin.time.ExperimentalTime::class)

package com.cofopt.cashregister.cmp.utils

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.time.Instant
import kotlinx.datetime.UtcOffset
import kotlinx.datetime.asTimeZone

class TimeUtilsTest {
    @Test
    fun reportsUseTheStoreDateAcrossUtcMidnight() {
        val zone = UtcOffset(hours = 8).asTimeZone()
        val orderTime = Instant.parse("2026-11-29T16:05:00Z").toEpochMilliseconds()
        val midnight = Instant.parse("2026-11-29T16:00:00Z").toEpochMilliseconds()

        assertEquals("2026-11-30 00:05", formatOrderTime(orderTime, zone))
        assertEquals(midnight, startOfTodayMillis(orderTime, zone))
        assertEquals(midnight, startOfTodayMillis(midnight, zone))
        assertEquals("2026-11-29 23:59", formatOrderTime(midnight - 1, zone))
    }
}
