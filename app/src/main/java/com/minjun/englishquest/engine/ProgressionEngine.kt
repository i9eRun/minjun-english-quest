package com.minjun.englishquest.engine

import com.minjun.englishquest.model.BadgeItem
import com.minjun.englishquest.model.DayProgress
import com.minjun.englishquest.model.HintLevel
import com.minjun.englishquest.model.PartnerStage
import com.minjun.englishquest.model.QuestStage
import com.minjun.englishquest.model.RewardSummary
import com.minjun.englishquest.model.SpeakingRole
import com.minjun.englishquest.model.UserProgressState
import java.time.LocalDate
import java.time.temporal.ChronoUnit

object ProgressionEngine {

    val allBadges: List<BadgeItem> = listOf(
        BadgeItem("first_talk", "첫 퀘스트 출격", "🎮", "처음으로 영어 게임 퀘스트를 시작했어요!"),
        BadgeItem("first_perfect", "첫 PERFECT 달성", "🏆", "1~4단계를 모두 깨고 첫 PERFECT를 받았어요!"),
        BadgeItem("role_swap_master", "A·B 역할 마스터", "🔄", "하루의 A와 B 역할을 모두 말해보았어요!"),
        BadgeItem("typing_pro", "스펠링 저격수", "⌨️", "3단계 단어 타이핑 시험을 20단어 이상 맞췄어요!"),
        BadgeItem("block_builder", "문장 블록 건축가", "🧩", "4단계 문장 조립을 12문장 이상 완성했어요!"),
        BadgeItem("streak_3", "3일 연속 콤보", "🔥", "3일 연속 빠지지 않고 출석했어요!"),
        BadgeItem("streak_7", "일주일 개근왕", "⚡", "7일 연속 영어 퀘스트를 해냈어요!"),
        BadgeItem("streak_14", "2주 레전드 스트릭", "🌟", "14일 연속 출석 달성!"),
        BadgeItem("week_1_clear", "1주차 로블록스 정복", "🧱", "Day 1~7을 모두 플레이했어요!"),
        BadgeItem("week_2_clear", "2주차 브롤 아레나 왕", "⭐", "Day 8~14를 모두 플레이했어요!"),
        BadgeItem("week_3_clear", "3주차 폴가이즈 왕관", "👑", "Day 15~21을 모두 플레이했어요!"),
        BadgeItem("week_4_clear", "4주차 드림 개발자", "🚀", "Day 22~28을 모두 플레이했어요!"),
        BadgeItem("perfect_10", "PERFECT 10회 달성", "💎", "10개 Day를 4단계 PERFECT로 클리어했어요!"),
        BadgeItem("halfway_15", "방학 절반 돌파", "🏅", "15일 이상 출석 도장을 모았어요!"),
        BadgeItem("vacation_champion", "30일 그랜드 챔피언", "🐉", "방학 30일 전 과정을 완주했어요!")
    )

    fun partnerStageForXp(xp: Int): PartnerStage =
        PartnerStage.entries.lastOrNull { xp >= it.minXp } ?: PartnerStage.EGG

    fun nextStageXp(xp: Int): Int? =
        PartnerStage.entries.firstOrNull { it.minXp > xp }?.minXp

    fun nextRecommendedDay(state: UserProgressState): Int {
        for (d in 1..30) {
            val progress = state.dayProgressMap[d]
            if (progress == null || !progress.isPerfect) return d
        }
        return 30
    }

    fun recordStageCompletion(
        currentState: UserProgressState,
        day: Int,
        stage: QuestStage,
        speakingRole: SpeakingRole? = null,
        score: Int = 100,
        sentencesSpoken: Int = 0,
        wordsTyped: Int = 0,
        sentencesAssembled: Int = 0,
        hintLevel: HintLevel = HintLevel.EASY,
        todayIso: String = LocalDate.now().toString()
    ): Pair<UserProgressState, RewardSummary> {
        val prevStage = partnerStageForXp(currentState.totalXp)
        val prevDay = currentState.dayProgressMap[day] ?: DayProgress(day = day)
        val wasPerfectBefore = prevDay.isPerfect

        val updatedDay = when (stage) {
            QuestStage.STAGE_1_BRIEFING -> prevDay.copy(
                stage1Done = true,
                completedDate = todayIso
            )
            QuestStage.STAGE_2_SPEAKING -> prevDay.copy(
                completedRoleB = prevDay.completedRoleB || speakingRole == SpeakingRole.APP_A_USER_B,
                completedRoleA = prevDay.completedRoleA || speakingRole == SpeakingRole.USER_A_APP_B,
                bestScore = maxOf(prevDay.bestScore, score),
                spokenSentencesCount = prevDay.spokenSentencesCount + sentencesSpoken,
                completedDate = todayIso
            )
            QuestStage.STAGE_3_TYPING -> prevDay.copy(
                stage3TypingDone = true,
                bestScore = maxOf(prevDay.bestScore, score),
                completedDate = todayIso
            )
            QuestStage.STAGE_4_SCRAMBLE -> prevDay.copy(
                stage4ScrambleDone = true,
                bestScore = maxOf(prevDay.bestScore, score),
                completedDate = todayIso
            )
        }

        val nowPerfect = updatedDay.isPerfect
        val firstPerfectAchieved = !wasPerfectBefore && nowPerfect

        var earnedXp = when (stage) {
            QuestStage.STAGE_1_BRIEFING -> if (prevDay.stage1Done) 10 else 25
            QuestStage.STAGE_2_SPEAKING -> 45 + if (hintLevel == HintLevel.CHALLENGE) 20 else 0
            QuestStage.STAGE_3_TYPING -> if (prevDay.stage3TypingDone) 20 else 50
            QuestStage.STAGE_4_SCRAMBLE -> if (prevDay.stage4ScrambleDone) 25 else 60
        }
        var earnedCoins = when (stage) {
            QuestStage.STAGE_1_BRIEFING -> 10
            QuestStage.STAGE_2_SPEAKING -> 25
            QuestStage.STAGE_3_TYPING -> 30
            QuestStage.STAGE_4_SCRAMBLE -> 35
        }

        if (firstPerfectAchieved) {
            earnedXp += 80
            earnedCoins += 50
        }

        val newStreak = calculateNewStreak(currentState.lastStudyDate, currentState.currentStreak, todayIso)
        val newMaxStreak = maxOf(currentState.maxStreak, newStreak)

        val updatedMap = currentState.dayProgressMap.toMutableMap().apply {
            put(day, updatedDay)
        }

        val tempState = currentState.copy(
            dayProgressMap = updatedMap,
            totalXp = currentState.totalXp + earnedXp,
            totalCoins = currentState.totalCoins + earnedCoins,
            currentStreak = newStreak,
            maxStreak = newMaxStreak,
            lastStudyDate = todayIso,
            totalSentencesSpoken = currentState.totalSentencesSpoken + sentencesSpoken,
            totalWordsTyped = currentState.totalWordsTyped + wordsTyped,
            totalSentencesAssembled = currentState.totalSentencesAssembled + sentencesAssembled,
            challengeModeClears = currentState.challengeModeClears +
                if (stage == QuestStage.STAGE_2_SPEAKING && hintLevel == HintLevel.CHALLENGE) 1 else 0
        )

        val newlyUnlockedBadgeIds = evaluateBadges(tempState) - currentState.unlockedBadges
        val newlyUnlockedBadges = allBadges.filter { it.id in newlyUnlockedBadgeIds }

        val finalState = tempState.copy(
            unlockedBadges = currentState.unlockedBadges + newlyUnlockedBadgeIds
        )

        val newPartnerStage = partnerStageForXp(finalState.totalXp)
        val evolvedTo = if (newPartnerStage != prevStage) newPartnerStage else null

        val prevAttended = currentState.attendedDaysCount
        val newAttended = finalState.attendedDaysCount
        val unlockedCoupons = finalState.coupons.filter { coupon ->
            !coupon.claimed && prevAttended < coupon.milestoneDay && newAttended >= coupon.milestoneDay
        }

        val summary = RewardSummary(
            day = day,
            stageCompleted = stage,
            isPerfectClear = nowPerfect,
            earnedXp = earnedXp,
            earnedCoins = earnedCoins,
            starsAfter = updatedDay.stars,
            newBadges = newlyUnlockedBadges,
            evolvedTo = evolvedTo,
            unlockedCoupons = unlockedCoupons,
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
        if (state.perfectDaysCount >= 1) result += "first_perfect"
        if (state.dayProgressMap.values.any { it.completedRoleA && it.completedRoleB }) {
            result += "role_swap_master"
        }
        if (state.totalWordsTyped >= 20) result += "typing_pro"
        if (state.totalSentencesAssembled >= 12) result += "block_builder"
        if (state.maxStreak >= 3) result += "streak_3"
        if (state.maxStreak >= 7) result += "streak_7"
        if (state.maxStreak >= 14) result += "streak_14"
        if ((1..7).all { (state.dayProgressMap[it]?.completedStageCount ?: 0) >= 1 }) result += "week_1_clear"
        if ((8..14).all { (state.dayProgressMap[it]?.completedStageCount ?: 0) >= 1 }) result += "week_2_clear"
        if ((15..21).all { (state.dayProgressMap[it]?.completedStageCount ?: 0) >= 1 }) result += "week_3_clear"
        if ((22..28).all { (state.dayProgressMap[it]?.completedStageCount ?: 0) >= 1 }) result += "week_4_clear"
        if (state.perfectDaysCount >= 10) result += "perfect_10"
        if (attended >= 15) result += "halfway_15"
        if (attended >= 30) result += "vacation_champion"

        return result
    }
}
