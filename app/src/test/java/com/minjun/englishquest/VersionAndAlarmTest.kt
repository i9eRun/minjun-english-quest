package com.minjun.englishquest

import com.minjun.englishquest.alarm.AlarmScheduler
import com.minjun.englishquest.update.VersionComparator
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.util.Calendar

class VersionAndAlarmTest {

    @Test
    fun semVerComparisonDetectsNewerVersions() {
        assertTrue(VersionComparator.isNewer("v1.0.1", "1.0.0"))
        assertTrue(VersionComparator.isNewer("v1.2.0", "1.1.9"))
        assertTrue(VersionComparator.isNewer("2.0.0", "1.9.9"))
        assertFalse(VersionComparator.isNewer("v1.0.0", "1.0.0"))
        assertFalse(VersionComparator.isNewer("v0.9.5", "1.0.0"))
    }

    @Test
    fun alarmSchedulerSchedulesFutureTime() {
        val morning8 = Calendar.getInstance().apply {
            set(2026, Calendar.DECEMBER, 21, 8, 0, 0)
            set(Calendar.MILLISECOND, 0)
        }.timeInMillis

        val triggerSameDay = AlarmScheduler.computeNextTriggerMillis(9, 0, morning8)
        assertTrue(triggerSameDay > morning8)
        val calSame = Calendar.getInstance().apply { timeInMillis = triggerSameDay }
        assertTrue(calSame.get(Calendar.DAY_OF_MONTH) == 21 && calSame.get(Calendar.HOUR_OF_DAY) == 9)

        val morning10 = Calendar.getInstance().apply {
            set(2026, Calendar.DECEMBER, 21, 10, 0, 0)
            set(Calendar.MILLISECOND, 0)
        }.timeInMillis

        val triggerNextDay = AlarmScheduler.computeNextTriggerMillis(9, 0, morning10)
        val calNext = Calendar.getInstance().apply { timeInMillis = triggerNextDay }
        assertTrue(calNext.get(Calendar.DAY_OF_MONTH) == 22 && calNext.get(Calendar.HOUR_OF_DAY) == 9)
    }
}
