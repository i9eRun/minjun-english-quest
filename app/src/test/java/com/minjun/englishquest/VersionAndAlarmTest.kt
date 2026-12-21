package com.minjun.englishquest

import com.minjun.englishquest.alarm.AlarmScheduler
import com.minjun.englishquest.update.GitHubUpdater
import com.minjun.englishquest.update.VersionComparator
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.util.Calendar

class VersionAndAlarmTest {

    @Test
    fun semVerComparisonDetectsNewerVersions() {
        assertTrue(VersionComparator.isNewer("v1.0.1", "1.0.0"))
        assertTrue(VersionComparator.isNewer("v1.2.0", "1.1.9"))
        assertTrue(VersionComparator.isNewer("2.1.0", "2.0.0"))
        assertFalse(VersionComparator.isNewer("v1.0.0", "1.0.0"))
        assertFalse(VersionComparator.isNewer("v0.9.5", "1.0.0"))
    }

    @Test
    fun hubManifestParserDetectsNewVersionAndBuildsCorrectUrl() {
        val url = GitHubUpdater.buildHubManifestUrl("i9eRun", "app-releases", "minjun-english-quest")
        assertEquals(
            "https://raw.githubusercontent.com/i9eRun/app-releases/main/apps/minjun-english-quest/latest.json",
            url
        )

        val sampleJson = """
            {
              "appId": "minjun-english-quest",
              "appName": "민준이의 영어모험",
              "versionName": "2.2.0",
              "versionCode": 6,
              "releaseTag": "minjun-english-quest-v2.2.0",
              "apkDownloadUrl": "https://github.com/i9eRun/app-releases/releases/download/minjun-english-quest-v2.2.0/minjun-english-quest.apk",
              "releasePageUrl": "https://github.com/i9eRun/app-releases/releases/tag/minjun-english-quest-v2.2.0",
              "releaseNotes": "새 스테이지 추가",
              "apkSizeBytes": 2900000
            }
        """.trimIndent()

        val info = GitHubUpdater.parseHubManifest(sampleJson, "2.1.0", 4)
        assertNotNull(info)
        assertTrue(info!!.isUpdateAvailable)
        assertEquals("2.2.0", info.latestVersion)

        val sameInfo = GitHubUpdater.parseHubManifest(sampleJson, "2.2.0", 6)
        assertNotNull(sameInfo)
        assertFalse(sameInfo!!.isUpdateAvailable)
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
