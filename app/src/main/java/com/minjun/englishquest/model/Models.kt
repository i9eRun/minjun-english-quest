package com.minjun.englishquest.model

import kotlinx.serialization.Serializable

@Serializable
data class DialogueLine(
    val speaker: String, // "A" or "B"
    val english: String,
    val korean: String,
    val pronunciationHint: String
)

@Serializable
data class LessonDay(
    val day: Int,
    val week: Int,
    val title: String,
    val subtitle: String,
    val badgeEmoji: String,
    val scene: String,
    val lines: List<DialogueLine>
)

@Serializable
data class VocabItem(
    val word: String,
    val meaning: String,
    val pronunciation: String
)

@Serializable
data class GrammarPoint(
    val pattern: String,
    val explanation: String,
    val exampleEn: String,
    val exampleKo: String
)

@Serializable
data class LessonStudyGuide(
    val day: Int,
    val keyWords: List<VocabItem>,
    val grammarPoints: List<GrammarPoint>,
    val studyTip: String
)

enum class SpeakingRole(val labelKo: String, val shortLabel: String) {
    APP_A_USER_B("앱이 A · 민준이가 B", "민준 = B"),
    USER_A_APP_B("민준이가 A · 앱이 B", "민준 = A");

    fun swapped(): SpeakingRole = when (this) {
        APP_A_USER_B -> USER_A_APP_B
        USER_A_APP_B -> APP_A_USER_B
    }
}

@Serializable
enum class HintLevel(val labelKo: String) {
    EASY("쉬움 (영어+뜻+발음)"),
    MEDIUM("보통 (영어+뜻)"),
    CHALLENGE("도전 (뜻만 보고 말하기)")
}

@Serializable
enum class VoiceAccent(
    val languageTag: String,
    val labelKo: String,
    val flag: String
) {
    US("en-US", "미국 영어", "🇺🇸"),
    UK("en-GB", "영국 영어", "🇬🇧"),
    AU("en-AU", "호주 영어", "🇦🇺"),
    CA("en-CA", "캐나다 영어", "🇨🇦")
}

@Serializable
enum class VoicePreset(
    val labelKo: String,
    val emoji: String,
    val speechRate: Float,
    val speechPitch: Float,
    val description: String
) {
    FRIENDLY_BUDDY("친근한 스피키", "🐉", 0.90f, 1.05f, "기본 추천! 자연스럽고 밝은 목소리"),
    KID_FRIEND("또래 친구", "👦", 0.96f, 1.24f, "경쾌하고 높은 톤의 친구 목소리"),
    TEACHER("차분한 선생님", "🧑‍🏫", 0.84f, 0.94f, "또박또박 정확하게 들려주는 목소리"),
    DEEP_HERO("멋진 히어로", "🤖", 0.88f, 0.78f, "낮고 듬직한 로봇·히어로 목소리"),
    SLOW_LEARNER("느리게 연습", "🐢", 0.70f, 1.00f, "처음 듣는 문장을 천천히 따라 말할 때")
}

data class DeviceVoiceOption(
    val name: String,
    val displayLabel: String,
    val localeTag: String,
    val isNetworkRequired: Boolean
)

@Serializable
data class DayProgress(
    val day: Int,
    val completedRoleB: Boolean = false,
    val completedRoleA: Boolean = false,
    val bestScore: Int = 0,
    val spokenSentencesCount: Int = 0,
    val completedDate: String? = null
) {
    val stars: Int
        get() = when {
            completedRoleA && completedRoleB && bestScore >= 85 -> 3
            completedRoleA && completedRoleB -> 2
            completedRoleA || completedRoleB -> 1
            else -> 0
        }

    val isFullyCompleted: Boolean
        get() = completedRoleA && completedRoleB
}

@Serializable
data class ParentCoupon(
    val milestoneDay: Int,
    val title: String,
    val claimed: Boolean = false
)

@Serializable
data class AppSettings(
    val alarmEnabled: Boolean = true,
    val alarmHour: Int = 9,
    val alarmMinute: Int = 0,
    val skipAlarmIfStudiedToday: Boolean = false,
    val speechRate: Float = 0.90f,
    val speechPitch: Float = 1.05f,
    val voiceAccent: VoiceAccent = VoiceAccent.US,
    val voicePreset: VoicePreset = VoicePreset.FRIENDLY_BUDDY,
    val englishVoiceName: String = "",
    val koreanVoiceName: String = "",
    val koreanAlarmPitch: Float = 1.08f,
    val koreanAlarmRate: Float = 0.95f,
    val hintLevel: HintLevel = HintLevel.EASY,
    val parentPin: String = "1234",
    val githubOwner: String = "",
    val githubRepo: String = ""
)

@Serializable
data class UserProgressState(
    val dayProgressMap: Map<Int, DayProgress> = emptyMap(),
    val totalXp: Int = 0,
    val currentStreak: Int = 0,
    val maxStreak: Int = 0,
    val lastStudyDate: String? = null,
    val totalSentencesSpoken: Int = 0,
    val unlockedBadges: Set<String> = emptySet(),
    val challengeModeClears: Int = 0,
    val coupons: List<ParentCoupon> = listOf(
        ParentCoupon(milestoneDay = 7, title = "1주차 완주! 좋아하는 간식 타임"),
        ParentCoupon(milestoneDay = 15, title = "절반 돌파! 자유 게임 30분 추가"),
        ParentCoupon(milestoneDay = 30, title = "30일 방학 완주! 스페셜 선물 쿠폰")
    ),
    val settings: AppSettings = AppSettings()
) {
    val attendedDaysCount: Int
        get() = dayProgressMap.values.count { it.completedRoleA || it.completedRoleB }

    val fullyClearedDaysCount: Int
        get() = dayProgressMap.values.count { it.isFullyCompleted }
}

enum class PartnerStage(
    val stageName: String,
    val emoji: String,
    val minXp: Int,
    val description: String
) {
    EGG("신비한 알", "🥚", 0, "영어를 말하면 알이 따뜻해져요!"),
    BABY_DRAGON("아기 드래곤 스피키", "🐣", 150, "알에서 깨어났어요! 민준이와 함께 배워요."),
    HERO_DRAGON("히어로 스피키", "🦖", 600, "씩씩하게 자랐어요! 영어 대화가 즐거워요."),
    MEGA_DRAGON("메가 드래곤 스피키", "🐉", 1400, "불꽃처럼 멋지게 진화했어요!"),
    LEGEND_MASTER("전설의 영어 마스터", "👑", 2400, "30일 모험 완주! 최고의 영어 챔피언!")
}

data class BadgeItem(
    val id: String,
    val title: String,
    val emoji: String,
    val description: String
)

data class WordMatchResult(
    val originalWord: String,
    val matched: Boolean
)

data class EvaluationResult(
    val score: Int,
    val passed: Boolean,
    val recognizedText: String,
    val wordResults: List<WordMatchResult>,
    val feedbackKo: String
)

data class RewardSummary(
    val day: Int,
    val roleCompleted: SpeakingRole,
    val earnedXp: Int,
    val starsAfter: Int,
    val newBadges: List<BadgeItem>,
    val evolvedTo: PartnerStage?,
    val unlockedCoupons: List<ParentCoupon>,
    val isDayFullyComplete: Boolean,
    val is30DayGraduated: Boolean
)
