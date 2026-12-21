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
    val gameTag: String = "로블록스",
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

enum class QuestStage(val number: Int, val shortTitle: String, val emoji: String) {
    STAGE_1_BRIEFING(1, "단어·문법", "📖"),
    STAGE_2_SPEAKING(2, "A·B 말하기", "🎙️"),
    STAGE_3_TYPING(3, "단어 시험", "⌨️"),
    STAGE_4_SCRAMBLE(4, "문장 조립", "🧩");

    fun next(): QuestStage? = when (this) {
        STAGE_1_BRIEFING -> STAGE_2_SPEAKING
        STAGE_2_SPEAKING -> STAGE_3_TYPING
        STAGE_3_TYPING -> STAGE_4_SCRAMBLE
        STAGE_4_SCRAMBLE -> null
    }
}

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
    KID_FRIEND("게임 친구", "🎮", 0.96f, 1.24f, "경쾌하고 신나는 또래 친구 목소리"),
    TEACHER("차분한 코치", "🧑‍🏫", 0.84f, 0.94f, "또박또박 정확하게 들려주는 목소리"),
    DEEP_HERO("브롤 히어로", "🤖", 0.88f, 0.78f, "낮고 듬직한 로봇·히어로 목소리"),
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
    val stage1Done: Boolean = false,
    val completedRoleB: Boolean = false,
    val completedRoleA: Boolean = false,
    val stage3TypingDone: Boolean = false,
    val stage4ScrambleDone: Boolean = false,
    val bestScore: Int = 0,
    val spokenSentencesCount: Int = 0,
    val completedDate: String? = null
) {
    val stage2Done: Boolean
        get() = completedRoleA || completedRoleB

    val completedStageCount: Int
        get() = listOf(stage1Done, stage2Done, stage3TypingDone, stage4ScrambleDone).count { it }

    val isPerfect: Boolean
        get() = stage1Done && stage2Done && stage3TypingDone && stage4ScrambleDone

    val stars: Int
        get() = when {
            isPerfect -> 3
            completedStageCount >= 2 -> 2
            completedStageCount >= 1 -> 1
            else -> 0
        }

    val isFullyCompleted: Boolean
        get() = isPerfect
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
    val sfxEnabled: Boolean = true,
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
    val totalCoins: Int = 0,
    val currentStreak: Int = 0,
    val maxStreak: Int = 0,
    val lastStudyDate: String? = null,
    val totalSentencesSpoken: Int = 0,
    val totalWordsTyped: Int = 0,
    val totalSentencesAssembled: Int = 0,
    val unlockedBadges: Set<String> = emptySet(),
    val challengeModeClears: Int = 0,
    val coupons: List<ParentCoupon> = listOf(
        ParentCoupon(milestoneDay = 7, title = "1주차 완주! 좋아하는 간식 타임"),
        ParentCoupon(milestoneDay = 15, title = "절반 돌파! 로블록스/브롤 30분 추가"),
        ParentCoupon(milestoneDay = 30, title = "30일 방학 완주! 스페셜 선물 쿠폰")
    ),
    val settings: AppSettings = AppSettings()
) {
    val attendedDaysCount: Int
        get() = dayProgressMap.values.count { it.completedStageCount >= 1 }

    val perfectDaysCount: Int
        get() = dayProgressMap.values.count { it.isPerfect }

    val playerLevel: Int
        get() = (totalXp / 150) + 1
}

enum class PartnerStage(
    val stageName: String,
    val emoji: String,
    val minXp: Int,
    val description: String
) {
    EGG("신비한 게임 알", "🥚", 0, "퀘스트를 깨면 알에서 전설 파트너가 깨어나요!"),
    BABY_DRAGON("루키 드래곤 스피키", "🐣", 200, "알에서 부화! 브롤·로블록스 영어 모험 출발!"),
    HERO_DRAGON("슈퍼 히어로 스피키", "🦖", 800, "파워 업! 4단계 퀘스트를 거침없이 격파!"),
    MEGA_DRAGON("메가 레전드 스피키", "🐉", 1800, "전설 스킨 해금! 불꽃 콤보 마스터!"),
    LEGEND_MASTER("그랜드 영어 챔피언", "👑", 3200, "30일 올 클리어! 최고의 게임 영어 챔피언!")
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

data class ScrambleWordToken(
    val id: Int,
    val text: String
)

data class ScrambleQuestion(
    val originalEnglish: String,
    val korean: String,
    val correctWords: List<String>,
    val shuffledTokens: List<ScrambleWordToken>
)

data class RewardSummary(
    val day: Int,
    val stageCompleted: QuestStage,
    val isPerfectClear: Boolean,
    val earnedXp: Int,
    val earnedCoins: Int,
    val starsAfter: Int,
    val newBadges: List<BadgeItem>,
    val evolvedTo: PartnerStage?,
    val unlockedCoupons: List<ParentCoupon>,
    val is30DayGraduated: Boolean
)
