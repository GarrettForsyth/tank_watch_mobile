/*******************************************************************************
 * Filename: ReportingStatus.kt
 * Project: Tank Watch (Mobile)
 * Author: Garrett Forsyth
 * Date: December 9th 2026
 * Description: Decides whether a sensor has stopped reporting.
 *
 * OFFLINE_THRESHOLD mirrors the server's default
 * (REPORTING_OFFLINE_THRESHOLD_MINUTES in the consumer). If the server's
 * value changes, change this too, or the card and the push will disagree.
 ******************************************************************************/
package com.garrettforsyth.tankwatch.ui.util

import kotlin.time.Clock
import kotlin.time.Duration
import kotlin.time.Duration.Companion.minutes
import kotlin.time.Instant

object ReportingStatus {
    val OFFLINE_THRESHOLD: Duration = 10.minutes

    /** True when the latest reading is older than the threshold, or there is none. */
    fun isOffline(lastReadingTime: Instant?, now: Instant = Clock.System.now()): Boolean {
        if (lastReadingTime == null) return true
        return now - lastReadingTime > OFFLINE_THRESHOLD
    }
}
