package com.minjun.englishquest

import com.minjun.englishquest.engine.ProgressionEngine
import com.minjun.englishquest.model.HintLevel
import com.minjun.englishquest.model.PartnerStage
import com.minjun.englishquest.model.SpeakingRole
import com.minjun.englishquest.model.UserProgressState
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ProgressionEngineTest {

    @Test
    fun completingBothAAndBRolesMarksDayFullyCompleteAndUnlocksBadges() {
        val initial = UserProgressState()

        val (afterB, summaryB) = ProgressionEngine.recordRoleCompletion(
            currentState = initial,
            day = 1,
            role = SpeakingRole.APP_A_USER_B,
            averageScore = 92,
            sentencesSpoken = 3,
            hintLevel = HintLevel.EASY,
            todayIso = "2026-12-21"
        )
        assertEquals(1, afterB.attendedDaysCount)
        assertEquals(1, afterB.currentStreak)
        assertTrue("first_talk" in afterB.unlockedBadges)
        assertTrue(!summaryB.isDayFullyComplete)

        val (afterA, summaryA) = ProgressionEngine.recordRoleCompletion(
            currentState = afterB,
            day = 1,
            role = SpeakingRole.USER_A_APP_B,
            averageScore = 90,
            sentencesSpoken = 3,
            hintLevel = HintLevel.CHALLENGE,
            todayIso = "2026-12-21"
        )
        assertTrue(summaryA.isDayFullyComplete)
        assertEquals(3, summaryA.starsAfter)
        assertTrue("role_swap_master" in afterA.unlockedBadges)
        assertTrue("challenge_hero" in afterA.unlockedBadges)
        // 60XP (B) + 115XP (A: 50+30+25+10) = 175XP -> evolves from EGG to BABY_DRAGON (150XP)
        assertNotNull(summaryA.evolvedTo)
        assertEquals(PartnerStage.BABY_DRAGON, summaryA.evolvedTo)
    }

    @Test
    fun streakIncrementsAcrossConsecutiveDaysAndResetsAfterGap() {
        assertEquals(1, ProgressionEngine.calculateNewStreak(null, 0, "2026-12-21"))
        assertEquals(1, ProgressionEngine.calculateNewStreak("2026-12-21", 1, "2026-12-21"))
        assertEquals(2, ProgressionEngine.calculateNewStreak("2026-12-21", 1, "2026-12-22"))
        assertEquals(1, ProgressionEngine.calculateNewStreak("2026-12-21", 5, "2026-12-24"))
    }
}
