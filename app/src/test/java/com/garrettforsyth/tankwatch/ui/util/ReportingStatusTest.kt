/*******************************************************************************
 * Filename: ReportingStatusTest.kt
 * Project: Tank Watch (Mobile)
 * Author: Garrett Forsyth
 * Date: December 9th 2026
 * Description: Tests for deciding whether a sensor has stopped reporting.
 ******************************************************************************/
package com.garrettforsyth.tankwatch.ui.util

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.time.Duration.Companion.minutes
import kotlin.time.Duration.Companion.seconds
import kotlin.time.Instant

class ReportingStatusTest {
    private val now = Instant.parse("2026-12-09T12:00:00Z")

    @Test
    fun recentReadingIsOnline() {
        assertFalse(ReportingStatus.isOffline(now - 1.minutes, now))
    }

    @Test
    fun readingExactlyAtThresholdIsOnline() {
        assertFalse(ReportingStatus.isOffline(now - ReportingStatus.OFFLINE_THRESHOLD, now))
    }

    @Test
    fun readingOlderThanThresholdIsOffline() {
        assertTrue(ReportingStatus.isOffline(now - ReportingStatus.OFFLINE_THRESHOLD - 1.seconds, now))
    }

    @Test
    fun noReadingIsOffline() {
        assertTrue(ReportingStatus.isOffline(null, now))
    }
}
