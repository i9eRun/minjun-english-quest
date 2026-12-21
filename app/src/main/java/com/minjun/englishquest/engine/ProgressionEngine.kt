package com.minjun.englishquest.engine

import com.minjun.englishquest.model.BadgeItem
import com.minjun.englishquest.model.DayProgress
import com.minjun.englishquest.model.HintLevel
import com.minjun.englishquest.model.PartnerStage
import com.minjun.englishquest.model.RewardSummary
import com.minjun.englishquest.model.SpeakingRole
import com.minjun.englishquest.model.UserProgressState
import java.time.LocalDate
import java.time.temporal.ChronoUnit

object ProgressionEngine {

    val allBadges: List<BadgeItem> = listOf(
        BadgeItem("first_talk", "첫 영어 대화", "🗣️", "처음으로 영어 롤플레이를 완료했어요!"),
        BadgeItem("role_swap_master", "역할 바꾸기 달인", "🔄", "하루의 A와 B 역할을 모두 클리어했어요!"),
        BadgeItem("streak_3", "3일 연속 불꽃", "🔥", "3일 연속 빠지지 않고 출석했어요!"),
        BadgeItem("streak_7", "일주일 개근왕", "⚡", "7일 연속 영어 공부를 해냈어요!"),
        BadgeItem("streak_14", "2주 습관 마스터", "🌟", "14일 연속 출석 달성!"),
        BadgeItem("week_1_clear", "1주차 교실 정복", "🎒", "Day 1~7을 모두 완료했어요!"),
        BadgeItem("week_2_clear", "2주차 스포츠 스타", "⚽", "Day 8~14를 모두 완료했어요!"),
        BadgeItem("week_3_clear", "3주차 동네 탐험가", "🧭", "Day 15~21을 모두 완료했어요!"),
        BadgeItem("week_4_clear", "4주차 꿈의 파일럿", "🚀", "Day 22~28을 모두 완료했어요!"),
        BadgeItem("sentences_30", "30문장 말하기", "💬", "영어로 30문장 이상 소리 내어 말했어요!"),
        BadgeItem("sentences_100", "100문장 스피커", "🎙️", "영어로 100문장 이상 말했어요!"),
        BadgeItem("sentences_200", "200문장 슈퍼토커", "🦖", "영어로 200문장 이상 말했어요!"),
        BadgeItem("challenge_hero", "도전 모드 용사", "🛡️", "도전(뜻만 보고 말하기) 모드를 클리어했어요!"),
        BadgeItem("halfway_15", "방학 절반 돌파", "🏅", "15일 이상 출석 도장을 모았어요!"),
        BadgeItem("vacation_champion", "30일 영어 챔피언", "👑", "방학 30일 전 과정을 완주했어요!")
    )

    fun partnerStageForXp(xp: Int): PartnerStage =
        PartnerStage.entries.lastOrNull { xp >= it.minXp } ?: PartnerStage.EGG

    fun nextStageXp(xp: Int): Int? =
        PartnerStage.entries.firstOrNull { it.minXp > xp }?.minXp

    fun nextRecommendedDay(state: UserProgressState): Int {
        for (d in 1..30) {
            val progress = state.dayProgressMap[d]
            if (progress == null || !progress.isFullyCompleted) return d
        }
        return 30
    }

    fun recordRoleCompletion(
        currentState: UserProgressState,
        day: Int,
        role: SpeakingRole,
        averageScore: Int,
        sentencesSpoken: Int,
        hintLevel: HintLevel,
        todayIso: String = LocalDate.now().toString()
    ): Pair<UserProgressState, RewardSummary> {
        val prevStage = partnerStageForXp(currentState.totalXp)
        val prevDay = currentState.dayProgressMap[day] ?: DayProgress(day = day)

        val wasAlreadyCompletedThisRole = when (role) {
            SpeakingRole.APP_A_USER_B -> prevDay.completedRoleB
            SpeakingRole.USER_A_APP_B -> prevDay.completedRoleA
        }

        val updatedDay = prevDay.copy(
            completedRoleB = prevDay.completedRoleB || role == SpeakingRole.APP_A_USER_B,
            completedRoleA = prevDay.completedRoleA || role == SpeakingRole.USER_A_APP_B,
            bestScore = maxOf(prevDay.bestScore, averageScore),
            spokenSentencesCount = prevDay.spokenSentencesCount + sentencesSpoken,
            completedDate = todayIso
        )

        // XP 계산: 첫 클리어 50XP, 반복 복습 20XP, A/B 모두 클리어 보너스 +30XP, 도전 모드 +25XP
        var earnedXp = if (wasAlreadyCompletedThisRole) 20 else 50
        if (!prevDay.isFullyCompleted && updatedDay.isFullyCompleted) {
            earnedXp += 30
        }
        if (hintLevel == HintLevel.CHALLENGE) {
            earnedXp += 25
        }
        if (averageScore >= 90) {
            earnedXp += 10
        }

        val newStreak = calculateNewStreak(currentState.lastStudyDate, currentState.currentStreak, todayIso)
        val newMaxStreak = maxOf(currentState.maxStreak, newStreak)

        val updatedMap = currentState.dayProgressMap.toMutableMap().apply {
            put(day, updatedDay)
        }

        val newTotalXp = currentState.totalXp + earnedXp
        val newTotalSentences = currentState.totalSentencesSpoken + sentencesSpoken
        val newChallengeClears = currentState.challengeModeClears + if (hintLevel == HintLevel.CHALLENGE) 1 else 0

        val tempState = currentState.copy(
            dayProgressMap = updatedMap,
            totalXp = newTotalXp,
            currentStreak = newStreak,
            maxStreak = newMaxStreak,
            lastStudyDate = todayIso,
            totalSentencesSpoken = newTotalSentences,
            challengeModeClears = newChallengeClears
        )

        val newlyUnlockedBadgeIds = evaluateBadges(tempState) - currentState.unlockedBadges
        val newlyUnlockedBadges = allBadges.filter { it.id in newlyUnlockedBadgeIds }

        val finalState = tempState.copy(
            unlockedBadges = currentState.unlockedBadges + newlyUnlockedBadgeIds
        )

        val newStage = partnerStageForXp(finalState.totalXp)
        val evolvedTo = if (newStage != prevStage) newStage else null

        val prevAttended = currentState.attendedDaysCount
        val newAttended = finalState.attendedDaysCount
        val unlockedCoupons = finalState.coupons.filter { coupon ->
            !coupon.claimed && prevAttended < coupon.milestoneDay && newAttended >= coupon.milestoneDay
        }

        val summary = RewardSummary(
            day = day,
            roleCompleted = role,
            earnedXp = earnedXp,
            starsAfter = updatedDay.stars,
            newBadges = newlyUnlockedBadges,
            evolvedTo = evolvedTo,
            unlockedCoupons = unlockedCoupons,
            isDayFullyComplete = updatedDay.isFullyCompleted,
            is30DayGraduated = finalState.attendedDaysCount >= 30 && prevAttended < 30
        )

        return finalState to summary
    }

    fun calculateNewStreak(lastStudyDate: String?, currentStreak: Int, todayIso: String): Int {
        if (lastStudyDate == null) return 1
        return try {
            val last = LocalDate.parse(lastStudyDate)
            val today = LocalDate.parse(todayIso)
            val diff = ChronoUnit.DAYS.between(last, today)
            when {
                diff <= 0L -> maxOf(1, currentStreak)
                diff == 1L -> currentStreak + 1
                else -> 1
            }
        } catch (_: Exception) {
            maxOf(1, currentStreak)
        }
    }

    private fun evaluateBadges(state: UserProgressState): Set<String> {
        val result = mutableSetOf<String>()
        val attended = state.attendedDaysCount

        if (attended >= 1) result += "first_talk"
        if (state.dayProgressMap.values.any { it.isFullyCompleted }) result += "role_swap_master"
        if (state.maxStreak >= 3) result += "streak_3"
        if (state.maxStreak >= 7) result += "streak_7"
        if (state.maxStreak >= 14) result += "streak_14"
        if ((1..7).all { (state.dayProgressMap[it]?.stars ?: 0) >= 1 }) result += "week_1_clear"
        if ((8..14).all { (state.dayProgressMap[it]?.stars ?: 0) >= 1 }) result += "week_2_clear"
        if ((15..21).all { (state.dayProgressMap[it]?.stars ?: 0) >= 1 }) result += "week_3_clear"
        if ((22..28).all { (state.dayProgressMap[it]?.stars ?: 0) >= 1 }) result += "week_4_clear"
        if (state.totalSentencesSpoken >= 30) result += "sentences_30"
        if (state.totalSentencesSpoken >= 100) result += "sentences_100"
        if (state.totalSentencesSpoken >= 200) result += "sentences_200"
        if (state.challengeModeClears >= 1) result += "challenge_hero"
        if (attended >= 15) result += "halfway_15"
        if (attended >= 30) result += "vacation_champion"

        return result
    }
}
