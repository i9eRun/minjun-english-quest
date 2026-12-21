package com.minjun.englishquest

import com.minjun.englishquest.engine.ProgressionEngine
import com.minjun.englishquest.model.HintLevel
import com.minjun.englishquest.model.PartnerStage
import com.minjun.englishquest.model.QuestStage
import com.minjun.englishquest.model.SpeakingRole
import com.minjun.englishquest.model.UserProgressState
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ProgressionEngineTest {

    @Test
    fun completingAll4StagesAwardsPerfectClearAndPartnerEvolution() {
        var state = UserProgressState()

        val (s1, r1) = ProgressionEngine.recordStageCompletion(
            currentState = state, day = 1, stage = QuestStage.STAGE_1_BRIEFING, todayIso = "2026-12-21"
        )
        assertFalse(r1.isPerfectClear)
        assertTrue(s1.dayProgressMap[1]!!.stage1Done)
        state = s1

        val (s2, r2) = ProgressionEngine.recordStageCompletion(
            currentState = state, day = 1, stage = QuestStage.STAGE_2_SPEAKING,
            speakingRole = SpeakingRole.APP_A_USER_B, score = 90, sentencesSpoken = 3,
            hintLevel = HintLevel.EASY, todayIso = "2026-12-21"
        )
        assertFalse(r2.isPerfectClear)
        assertTrue(s2.dayProgressMap[1]!!.stage2Done)
        state = s2

        val (s3, r3) = ProgressionEngine.recordStageCompletion(
            currentState = state, day = 1, stage = QuestStage.STAGE_3_TYPING,
            score = 100, wordsTyped = 5, todayIso = "2026-12-21"
        )
        assertFalse(r3.isPerfectClear)
        assertTrue(s3.dayProgressMap[1]!!.stage3TypingDone)
        state = s3

        val (s4, r4) = ProgressionEngine.recordStageCompletion(
            currentState = state, day = 1, stage = QuestStage.STAGE_4_SCRAMBLE,
            score = 100, sentencesAssembled = 4, todayIso = "2026-12-21"
        )
        assertTrue(r4.isPerfectClear)
        assertEquals(3, r4.starsAfter)
        assertEquals(1, s4.perfectDaysCount)
        assertTrue("first_perfect" in s4.unlockedBadges)
        assertTrue(s4.totalCoins >= 150)
        // Total XP = 25 + 45 + 50 + 60 + 80(PERFECT bonus) = 260 >= 200 (BABY_DRAGON)
        assertNotNull(r4.evolvedTo)
        assertEquals(PartnerStage.BABY_DRAGON, r4.evolvedTo)
    }

    @Test
    fun streakIncrementsAcrossConsecutiveDaysAndResetsAfterGap() {
        assertEquals(1, ProgressionEngine.calculateNewStreak(null, 0, "2026-12-21"))
        assertEquals(1, ProgressionEngine.calculateNewStreak("2026-12-21", 1, "2026-12-21"))
        assertEquals(2, ProgressionEngine.calculateNewStreak("2026-12-21", 1, "2026-12-22"))
        assertEquals(1, ProgressionEngine.calculateNewStreak("2026-12-21", 5, "2026-12-24"))
    }
}
