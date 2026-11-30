@file:OptIn(kotlin.time.ExperimentalTime::class)

package com.cofopt.cashregister.cmp.utils

import kotlin.time.Clock
import kotlin.time.Instant
import kotlinx.datetime.TimeZone
import kotlinx.datetime.atStartOfDayIn
import kotlinx.datetime.toLocalDateTime

fun nowMillis(): Long = Clock.System.now().toEpochMilliseconds()

fun startOfTodayMillis(now: Long, zone: TimeZone = TimeZone.currentSystemDefault()): Long {
    val date = Instant.fromEpochMilliseconds(now).toLocalDateTime(zone).date
    return date.atStartOfDayIn(zone).toEpochMilliseconds()
}

fun formatOrderTime(millis: Long, zone: TimeZone = TimeZone.currentSystemDefault()): String {
    val local = Instant.fromEpochMilliseconds(millis).toLocalDateTime(zone)
    val hour = local.hour.toString().padStart(2, '0')
    val minute = local.minute.toString().padStart(2, '0')
    return "${local.date} $hour:$minute"
}
