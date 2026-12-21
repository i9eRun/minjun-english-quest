package com.minjun.englishquest.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.minjun.englishquest.BuildConfig
import com.minjun.englishquest.alarm.AlarmScheduler
import com.minjun.englishquest.data.CurriculumData
import com.minjun.englishquest.data.ProgressRepository
import com.minjun.englishquest.data.StudyGuideData
import com.minjun.englishquest.engine.GameSfx
import com.minjun.englishquest.engine.ProgressionEngine
import com.minjun.englishquest.engine.QuestQuizEngine
import com.minjun.englishquest.engine.SoundEffectPlayer
import com.minjun.englishquest.engine.SpeechController
import com.minjun.englishquest.engine.SpeechEvaluator
import com.minjun.englishquest.model.DeviceVoiceOption
import com.minjun.englishquest.model.EvaluationResult
import com.minjun.englishquest.model.HintLevel
import com.minjun.englishquest.model.LessonDay
import com.minjun.englishquest.model.LessonStudyGuide
import com.minjun.englishquest.model.QuestStage
import com.minjun.englishquest.model.RewardSummary
import com.minjun.englishquest.model.ScrambleQuestion
import com.minjun.englishquest.model.ScrambleWordToken
import com.minjun.englishquest.model.SpeakingRole
import com.minjun.englishquest.model.UserProgressState
import com.minjun.englishquest.model.VoiceAccent
import com.minjun.englishquest.model.VoicePreset
import com.minjun.englishquest.update.GitHubUpdater
import com.minjun.englishquest.update.UpdateInfo
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.io.File

data class QuestSessionState(
    val lesson: LessonDay = CurriculumData.getDay(1),
    val studyGuide: LessonStudyGuide = StudyGuideData.getGuide(1),
    val currentStage: QuestStage = QuestStage.STAGE_1_BRIEFING,
    // 게임 이펙트 & 콤보
    val comboCount: Int = 0,
    val burstTrigger: Int = 0,
    val burstText: String = "",
    val shakeTrigger: Int = 0,
    // Stage 2: A/B 말하기 배틀
    val speakingRole: SpeakingRole = SpeakingRole.APP_A_USER_B,
    val currentLineIndex: Int = 0,
    val isAppSpeaking: Boolean = false,
    val isListening: Boolean = false,
    val partialSpeechText: String = "",
    val lastEvaluation: EvaluationResult? = null,
    val speakingErrorMessage: String? = null,
    val speakingScores: List<Int> = emptyList(),
    val stage2RoundFinished: Boolean = false,
    // Stage 3: 한글 뜻 → 영어 단어 타이핑 시험
    val typingIndex: Int = 0,
    val typingInput: String = "",
    val typingHintLevel: Int = 0,
    val typingFeedback: String? = null,
    val typingWrongCount: Int = 0,
    val typingCorrectCount: Int = 0,
    // Stage 4: 문장 단어 뒤섞기 배열 조립
    val scrambleQuestions: List<ScrambleQuestion> = emptyList(),
    val scrambleIndex: Int = 0,
    val selectedScrambleTokens: List<ScrambleWordToken> = emptyList(),
    val scrambleFeedback: String? = null,
    val scrambleWrongCount: Int = 0,
    val scrambleCorrectCount: Int = 0
) {
    val currentLine get() = lesson.lines.getOrNull(currentLineIndex)
    val currentVocab get() = studyGuide.keyWords.getOrNull(typingIndex)
    val currentScramble get() = scrambleQuestions.getOrNull(scrambleIndex)

    fun isUsersTurn(lineSpeaker: String): Boolean = when (speakingRole) {
        SpeakingRole.APP_A_USER_B -> lineSpeaker == "B"
        SpeakingRole.USER_A_APP_B -> lineSpeaker == "A"
    }

    val isCurrentTurnUser: Boolean
        get() = currentLine?.let { isUsersTurn(it.speaker) } ?: false
}

sealed interface UpdateUiState {
    data object Idle : UpdateUiState
    data object Checking : UpdateUiState
    data class UpToDate(val currentVersion: String) : UpdateUiState
    data class Available(val info: UpdateInfo) : UpdateUiState
    data class Downloading(val info: UpdateInfo, val progress: Float) : UpdateUiState
    data class ReadyToInstall(val info: UpdateInfo, val apkFile: File) : UpdateUiState
    data class Error(val message: String) : UpdateUiState
}

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = ProgressRepository(application)
    val speechController = SpeechController(application)
    val sfxPlayer = SoundEffectPlayer(application)
    val updater = GitHubUpdater(application)

    val progressState: StateFlow<UserProgressState> = repository.state
    val availableEnglishVoices: StateFlow<List<DeviceVoiceOption>> = speechController.englishVoices
    val availableKoreanVoices: StateFlow<List<DeviceVoiceOption>> = speechController.koreanVoices

    private val _quest = MutableStateFlow(QuestSessionState())
    val quest: StateFlow<QuestSessionState> = _quest.asStateFlow()

    private val _pendingReward = MutableStateFlow<RewardSummary?>(null)
    val pendingReward: StateFlow<RewardSummary?> = _pendingReward.asStateFlow()

    private val _updateState = MutableStateFlow<UpdateUiState>(UpdateUiState.Idle)
    val updateState: StateFlow<UpdateUiState> = _updateState.asStateFlow()

    init {
        val settings = progressState.value.settings
        sfxPlayer.enabled = settings.sfxEnabled
        AlarmScheduler.scheduleDailyAlarm(
            context = application,
            enabled = settings.alarmEnabled,
            hour = settings.alarmHour,
            minute = settings.alarmMinute
        )
    }

    fun playSfx(sfx: GameSfx) {
        sfxPlayer.play(sfx)
    }

    fun setSfxEnabled(enabled: Boolean) {
        sfxPlayer.enabled = enabled
        repository.updateSettings { it.copy(sfxEnabled = enabled) }
        if (enabled) sfxPlayer.play(GameSfx.COIN)
    }

    // ==================== 4단계 퀘스트 시작 & 스테이지 전환 ====================

    fun startQuest(
        dayNumber: Int,
        initialStage: QuestStage = QuestStage.STAGE_1_BRIEFING,
        role: SpeakingRole = SpeakingRole.APP_A_USER_B
    ) {
        speechController.stopListening()
        speechController.stopSpeaking()
        sfxPlayer.play(GameSfx.CLICK)

        val lesson = CurriculumData.getDay(dayNumber)
        val guide = StudyGuideData.getGuide(dayNumber)
        val scrambles = QuestQuizEngine.buildScrambleQuestions(lesson.lines)

        _pendingReward.value = null
        _quest.value = QuestSessionState(
            lesson = lesson,
            studyGuide = guide,
            currentStage = initialStage,
            speakingRole = role,
            scrambleQuestions = scrambles
        )
        if (initialStage == QuestStage.STAGE_2_SPEAKING) {
            processCurrentTurnIfApp()
        }
    }

    fun jumpToStage(stage: QuestStage) {
        speechController.stopListening()
        speechController.stopSpeaking()
        sfxPlayer.play(GameSfx.CLICK)

        val current = _quest.value
        val next = when (stage) {
            QuestStage.STAGE_1_BRIEFING -> current.copy(currentStage = stage)
            QuestStage.STAGE_2_SPEAKING -> current.copy(
                currentStage = stage,
                currentLineIndex = 0,
                isAppSpeaking = false,
                isListening = false,
                partialSpeechText = "",
                lastEvaluation = null,
                speakingErrorMessage = null,
                speakingScores = emptyList(),
                stage2RoundFinished = false
            )
            QuestStage.STAGE_3_TYPING -> current.copy(
                currentStage = stage,
                typingIndex = 0,
                typingInput = "",
                typingHintLevel = 0,
                typingFeedback = null,
                typingWrongCount = 0,
                typingCorrectCount = 0
            )
            QuestStage.STAGE_4_SCRAMBLE -> current.copy(
                currentStage = stage,
                scrambleQuestions = QuestQuizEngine.buildScrambleQuestions(current.lesson.lines),
                scrambleIndex = 0,
                selectedScrambleTokens = emptyList(),
                scrambleFeedback = null,
                scrambleWrongCount = 0,
                scrambleCorrectCount = 0
            )
        }
        _quest.value = next
        if (stage == QuestStage.STAGE_2_SPEAKING) {
            processCurrentTurnIfApp()
        }
    }

    // ==================== 1단계: 전체 다이얼로그·단어·문법 브리핑 완료 ====================

    fun completeStage1AndAdvance() {
        val active = _quest.value
        val reward = commitStageReward(
            day = active.lesson.day,
            stage = QuestStage.STAGE_1_BRIEFING
        )
        sfxPlayer.play(GameSfx.STAGE_CLEAR)
        triggerBurst("1단계 클리어! +${reward.earnedXp} XP ⚔️")
        jumpToStage(QuestStage.STAGE_2_SPEAKING)
    }

    // ==================== 2단계: A ↔ B 역할 나누어 발음하기 (+ 다음으로 넘어가기) ====================

    fun swapSpeakingRole() {
        val current = _quest.value
        sfxPlayer.play(GameSfx.CLICK)
        speechController.stopListening()
        speechController.stopSpeaking()
        _quest.value = current.copy(
            currentStage = QuestStage.STAGE_2_SPEAKING,
            speakingRole = current.speakingRole.swapped(),
            currentLineIndex = 0,
            isAppSpeaking = false,
            isListening = false,
            partialSpeechText = "",
            lastEvaluation = null,
            speakingErrorMessage = null,
            speakingScores = emptyList(),
            stage2RoundFinished = false
        )
        processCurrentTurnIfApp()
    }

    fun startUserSpeaking() {
        val current = _quest.value
        val line = current.currentLine ?: return
        if (!current.isUsersTurn(line.speaker) || current.stage2RoundFinished) return

        sfxPlayer.play(GameSfx.CLICK)
        _quest.value = current.copy(
            isListening = true,
            partialSpeechText = "",
            speakingErrorMessage = null,
            lastEvaluation = null
        )

        speechController.startListeningEnglish(
            accent = progressState.value.settings.voiceAccent,
            onReady = {
                _quest.value = _quest.value.copy(isListening = true, speakingErrorMessage = null)
            },
            onPartial = { partial ->
                _quest.value = _quest.value.copy(partialSpeechText = partial)
            },
            onResults = { candidates ->
                val active = _quest.value
                val targetLine = active.currentLine ?: return@startListeningEnglish
                val evaluation = SpeechEvaluator.evaluate(targetLine.english, candidates)

                if (evaluation.passed) {
                    val newCombo = active.comboCount + 1
                    sfxPlayer.play(if (newCombo >= 2) GameSfx.COMBO else GameSfx.CORRECT)
                    _quest.value = active.copy(
                        isListening = false,
                        lastEvaluation = evaluation,
                        speakingErrorMessage = null,
                        comboCount = newCombo,
                        speakingScores = active.speakingScores + evaluation.score,
                        burstTrigger = active.burstTrigger + 1,
                        burstText = if (newCombo >= 2) "🔥 ${newCombo} COMBO! +${evaluation.score}점!" else "NICE! ⭐ +${evaluation.score}점!"
                    )
                    viewModelScope.launch {
                        delay(850L)
                        advanceSpeakingTurn()
                    }
                } else {
                    sfxPlayer.play(GameSfx.WRONG)
                    _quest.value = active.copy(
                        isListening = false,
                        lastEvaluation = evaluation,
                        comboCount = 0,
                        shakeTrigger = active.shakeTrigger + 1
                    )
                }
            },
            onError = { errorMsg ->
                sfxPlayer.play(GameSfx.WRONG)
                _quest.value = _quest.value.copy(
                    isListening = false,
                    speakingErrorMessage = errorMsg,
                    shakeTrigger = _quest.value.shakeTrigger + 1
                )
            }
        )
    }

    fun stopUserSpeaking() {
        speechController.stopListening()
        _quest.value = _quest.value.copy(isListening = false)
    }

    /**
     * 마이크가 잘 인식되지 않을 때 언제든 바로 다음 문장으로 넘어갈 수 있는 버튼 액션!
     */
    fun skipOrNextSpeakingTurn() {
        speechController.stopListening()
        speechController.stopSpeaking()
        val active = _quest.value
        val line = active.currentLine ?: return
        sfxPlayer.play(GameSfx.COIN)
        _quest.value = active.copy(
            isListening = false,
            isAppSpeaking = false,
            speakingErrorMessage = null,
            speakingScores = active.speakingScores + 80,
            lastEvaluation = SpeechEvaluator.evaluateSingle(line.english, line.english).copy(
                score = 80,
                feedbackKo = "좋아요! 다음 문장으로 이동할게요 ⏭️"
            )
        )
        viewModelScope.launch {
            delay(350L)
            advanceSpeakingTurn()
        }
    }

    private fun processCurrentTurnIfApp() {
        val active = _quest.value
        val line = active.currentLine ?: return
        if (active.isUsersTurn(line.speaker)) return

        val settings = progressState.value.settings
        _quest.value = active.copy(isAppSpeaking = true, speakingErrorMessage = null, lastEvaluation = null)
        speechController.speakEnglish(
            text = line.english,
            speechRate = settings.speechRate,
            speechPitch = settings.speechPitch,
            accent = settings.voiceAccent,
            preferredVoiceName = settings.englishVoiceName
        ) {
            viewModelScope.launch {
                _quest.value = _quest.value.copy(isAppSpeaking = false)
                delay(380L)
                advanceSpeakingTurn()
            }
        }
    }

    private fun advanceSpeakingTurn() {
        val active = _quest.value
        val nextIndex = active.currentLineIndex + 1
        if (nextIndex >= active.lesson.lines.size) {
            val avg = if (active.speakingScores.isNotEmpty()) active.speakingScores.average().toInt() else 85
            val spoken = active.speakingScores.size.coerceAtLeast(1)
            val reward = commitStageReward(
                day = active.lesson.day,
                stage = QuestStage.STAGE_2_SPEAKING,
                speakingRole = active.speakingRole,
                score = avg,
                sentencesSpoken = spoken
            )
            _quest.value = active.copy(
                stage2RoundFinished = true,
                isListening = false,
                isAppSpeaking = false
            )
            if (reward.isPerfectClear) {
                showVictoryReward(reward)
            } else {
                sfxPlayer.play(GameSfx.STAGE_CLEAR)
                triggerBurst("2단계 클리어! +${reward.earnedXp} XP 🎙️")
            }
        } else {
            _quest.value = active.copy(
                currentLineIndex = nextIndex,
                partialSpeechText = "",
                lastEvaluation = null,
                speakingErrorMessage = null
            )
            processCurrentTurnIfApp()
        }
    }

    // ==================== 3단계: 한글 뜻 보고 영어 단어 타이핑 시험 ====================

    fun updateTypingInput(value: String) {
        _quest.value = _quest.value.copy(typingInput = value, typingFeedback = null)
    }

    fun requestTypingHint() {
        sfxPlayer.play(GameSfx.CLICK)
        val active = _quest.value
        _quest.value = active.copy(typingHintLevel = (active.typingHintLevel + 1).coerceAtMost(2))
    }

    fun submitTypingAnswer() {
        val active = _quest.value
        val vocab = active.currentVocab ?: return

        if (QuestQuizEngine.isTypingCorrect(vocab.word, active.typingInput)) {
            val newCombo = active.comboCount + 1
            sfxPlayer.play(if (newCombo >= 2) GameSfx.COMBO else GameSfx.CORRECT)
            sfxPlayer.play(GameSfx.COIN, volume = 0.7f)
            speakLine(vocab.word)

            val newCorrect = active.typingCorrectCount + 1
            _quest.value = active.copy(
                comboCount = newCombo,
                typingCorrectCount = newCorrect,
                typingFeedback = "정답! '${vocab.word}' 멋져요! 🎯",
                burstTrigger = active.burstTrigger + 1,
                burstText = if (newCombo >= 2) "🔥 ${newCombo} COMBO! +10 🪙" else "정답! +10 🪙"
            )
            viewModelScope.launch {
                delay(750L)
                advanceTypingWord()
            }
        } else {
            sfxPlayer.play(GameSfx.WRONG)
            _quest.value = active.copy(
                comboCount = 0,
                typingWrongCount = active.typingWrongCount + 1,
                typingFeedback = "아쉬워요! 힌트 버튼이나 발음 듣기를 눌러 다시 도전해 봐요 💪",
                shakeTrigger = active.shakeTrigger + 1
            )
        }
    }

    fun revealAndSkipTypingWord() {
        val active = _quest.value
        val vocab = active.currentVocab ?: return
        sfxPlayer.play(GameSfx.CLICK)
        speakLine(vocab.word)
        _quest.value = active.copy(
            typingInput = vocab.word,
            typingFeedback = "정답은 '${vocab.word}' (${vocab.pronunciation})! 기억해 두고 다음으로 가요!"
        )
        viewModelScope.launch {
            delay(1100L)
            advanceTypingWord()
        }
    }

    private fun advanceTypingWord() {
        val active = _quest.value
        val nextIdx = active.typingIndex + 1
        if (nextIdx >= active.studyGuide.keyWords.size) {
            val total = active.studyGuide.keyWords.size.coerceAtLeast(1)
            val score = ((active.typingCorrectCount.toFloat() / total) * 100).toInt().coerceIn(70, 100)
            val reward = commitStageReward(
                day = active.lesson.day,
                stage = QuestStage.STAGE_3_TYPING,
                score = score,
                wordsTyped = active.typingCorrectCount.coerceAtLeast(1)
            )
            if (reward.isPerfectClear) {
                showVictoryReward(reward)
            } else {
                sfxPlayer.play(GameSfx.STAGE_CLEAR)
                triggerBurst("3단계 단어 시험 클리어! +${reward.earnedXp} XP ⌨️")
                jumpToStage(QuestStage.STAGE_4_SCRAMBLE)
            }
        } else {
            _quest.value = active.copy(
                typingIndex = nextIdx,
                typingInput = "",
                typingHintLevel = 0,
                typingFeedback = null,
                typingWrongCount = 0
            )
        }
    }

    // ==================== 4단계: 뒤섞인 단어 블록 문장 조립 미션 ====================

    fun tapScramblePoolToken(token: ScrambleWordToken) {
        val active = _quest.value
        if (active.selectedScrambleTokens.any { it.id == token.id }) return
        sfxPlayer.play(GameSfx.CLICK)
        _quest.value = active.copy(
            selectedScrambleTokens = active.selectedScrambleTokens + token,
            scrambleFeedback = null
        )
    }

    fun tapSelectedScrambleToken(token: ScrambleWordToken) {
        val active = _quest.value
        sfxPlayer.play(GameSfx.CLICK)
        _quest.value = active.copy(
            selectedScrambleTokens = active.selectedScrambleTokens.filterNot { it.id == token.id },
            scrambleFeedback = null
        )
    }

    fun clearSelectedScrambleTokens() {
        sfxPlayer.play(GameSfx.CLICK)
        _quest.value = _quest.value.copy(
            selectedScrambleTokens = emptyList(),
            scrambleFeedback = null
        )
    }

    fun submitScrambleAnswer() {
        val active = _quest.value
        val question = active.currentScramble ?: return

        if (QuestQuizEngine.isScrambleOrderCorrect(question.correctWords, active.selectedScrambleTokens)) {
            val newCombo = active.comboCount + 1
            sfxPlayer.play(if (newCombo >= 2) GameSfx.COMBO else GameSfx.CORRECT)
            sfxPlayer.play(GameSfx.COIN, volume = 0.7f)
            speakLine(question.originalEnglish)

            _quest.value = active.copy(
                comboCount = newCombo,
                scrambleCorrectCount = active.scrambleCorrectCount + 1,
                scrambleFeedback = "완벽한 문장 조립! 🎉 ${question.originalEnglish}",
                burstTrigger = active.burstTrigger + 1,
                burstText = if (newCombo >= 2) "🔥 ${newCombo} COMBO! 완벽 조립!" else "PERFECT BLOCK! 🧩"
            )
            viewModelScope.launch {
                delay(1000L)
                advanceScrambleQuestion()
            }
        } else {
            sfxPlayer.play(GameSfx.WRONG)
            _quest.value = active.copy(
                comboCount = 0,
                scrambleWrongCount = active.scrambleWrongCount + 1,
                scrambleFeedback = "순서가 살짝 달라요! 🔊 듣기 버튼을 눌러 순서를 확인해 볼까요?",
                shakeTrigger = active.shakeTrigger + 1
            )
        }
    }

    fun revealAndSkipScrambleQuestion() {
        val active = _quest.value
        val question = active.currentScramble ?: return
        sfxPlayer.play(GameSfx.CLICK)
        speakLine(question.originalEnglish)
        _quest.value = active.copy(
            scrambleFeedback = "정답 문장: ${question.originalEnglish}"
        )
        viewModelScope.launch {
            delay(1200L)
            advanceScrambleQuestion()
        }
    }

    private fun advanceScrambleQuestion() {
        val active = _quest.value
        val nextIdx = active.scrambleIndex + 1
        if (nextIdx >= active.scrambleQuestions.size) {
            val total = active.scrambleQuestions.size.coerceAtLeast(1)
            val score = ((active.scrambleCorrectCount.toFloat() / total) * 100).toInt().coerceIn(75, 100)
            val reward = commitStageReward(
                day = active.lesson.day,
                stage = QuestStage.STAGE_4_SCRAMBLE,
                score = score,
                sentencesAssembled = active.scrambleCorrectCount.coerceAtLeast(1)
            )
            showVictoryReward(reward)
        } else {
            _quest.value = active.copy(
                scrambleIndex = nextIdx,
                selectedScrambleTokens = emptyList(),
                scrambleFeedback = null,
                scrambleWrongCount = 0
            )
        }
    }

    private fun commitStageReward(
        day: Int,
        stage: QuestStage,
        speakingRole: SpeakingRole? = null,
        score: Int = 100,
        sentencesSpoken: Int = 0,
        wordsTyped: Int = 0,
        sentencesAssembled: Int = 0
    ): RewardSummary {
        var result: RewardSummary? = null
        val hintLevel = progressState.value.settings.hintLevel
        repository.update { current ->
            val (nextState, summary) = ProgressionEngine.recordStageCompletion(
                currentState = current,
                day = day,
                stage = stage,
                speakingRole = speakingRole,
                score = score,
                sentencesSpoken = sentencesSpoken,
                wordsTyped = wordsTyped,
                sentencesAssembled = sentencesAssembled,
                hintLevel = hintLevel
            )
            result = summary
            nextState
        }
        return result!!
    }

    private fun showVictoryReward(summary: RewardSummary) {
        _pendingReward.value = summary
        if (summary.evolvedTo != null) {
            sfxPlayer.play(GameSfx.LEVEL_UP)
        }
        sfxPlayer.play(if (summary.isPerfectClear) GameSfx.PERFECT else GameSfx.STAGE_CLEAR)
    }

    private fun triggerBurst(text: String) {
        val active = _quest.value
        _quest.value = active.copy(
            burstTrigger = active.burstTrigger + 1,
            burstText = text
        )
    }

    fun dismissRewardDialog() {
        sfxPlayer.play(GameSfx.CLICK)
        _pendingReward.value = null
    }

    // ==================== 음성 다양화 설정 ====================

    fun applyVoicePreset(preset: VoicePreset) {
        sfxPlayer.play(GameSfx.CLICK)
        repository.updateSettings {
            it.copy(
                voicePreset = preset,
                speechRate = preset.speechRate,
                speechPitch = preset.speechPitch
            )
        }
    }

    fun cycleVoicePreset() {
        val all = VoicePreset.entries
        val currentIdx = all.indexOf(progressState.value.settings.voicePreset)
        applyVoicePreset(all[(currentIdx + 1) % all.size])
    }

    fun setVoiceAccent(accent: VoiceAccent) {
        sfxPlayer.play(GameSfx.CLICK)
        repository.updateSettings {
            it.copy(voiceAccent = accent, englishVoiceName = "")
        }
    }

    fun setSpeechRate(rate: Float) {
        repository.updateSettings { it.copy(speechRate = rate.coerceIn(0.60f, 1.25f)) }
    }

    fun setSpeechPitch(pitch: Float) {
        repository.updateSettings { it.copy(speechPitch = pitch.coerceIn(0.70f, 1.35f)) }
    }

    fun setEnglishVoiceName(voiceName: String) {
        sfxPlayer.play(GameSfx.CLICK)
        repository.updateSettings { it.copy(englishVoiceName = voiceName) }
    }

    fun setKoreanVoiceName(voiceName: String) {
        sfxPlayer.play(GameSfx.CLICK)
        repository.updateSettings { it.copy(koreanVoiceName = voiceName) }
    }

    fun setKoreanAlarmTone(rate: Float, pitch: Float) {
        sfxPlayer.play(GameSfx.CLICK)
        repository.updateSettings {
            it.copy(
                koreanAlarmRate = rate.coerceIn(0.70f, 1.20f),
                koreanAlarmPitch = pitch.coerceIn(0.80f, 1.30f)
            )
        }
    }

    fun refreshDeviceVoices() {
        sfxPlayer.play(GameSfx.CLICK)
        speechController.refreshAvailableVoices()
    }

    fun previewEnglishVoice(sampleText: String = "Hello, Minjun! Are you ready for Roblox and Brawl Stars?") {
        speakLine(sampleText)
    }

    fun cycleHintLevel() {
        sfxPlayer.play(GameSfx.CLICK)
        repository.updateSettings { settings ->
            val next = when (settings.hintLevel) {
                HintLevel.EASY -> HintLevel.MEDIUM
                HintLevel.MEDIUM -> HintLevel.CHALLENGE
                HintLevel.CHALLENGE -> HintLevel.EASY
            }
            settings.copy(hintLevel = next)
        }
    }

    fun speakLine(englishText: String) {
        val settings = progressState.value.settings
        speechController.stopListening()
        speechController.speakEnglish(
            text = englishText,
            speechRate = settings.speechRate,
            speechPitch = settings.speechPitch,
            accent = settings.voiceAccent,
            preferredVoiceName = settings.englishVoiceName
        )
    }

    // ==================== 알람 & 설정 ====================

    fun updateAlarmSettings(
        enabled: Boolean = progressState.value.settings.alarmEnabled,
        hour: Int = progressState.value.settings.alarmHour,
        minute: Int = progressState.value.settings.alarmMinute,
        skipIfStudiedToday: Boolean = progressState.value.settings.skipAlarmIfStudiedToday
    ) {
        val h = hour.coerceIn(0, 23)
        val m = minute.coerceIn(0, 59)
        repository.updateSettings {
            it.copy(
                alarmEnabled = enabled,
                alarmHour = h,
                alarmMinute = m,
                skipAlarmIfStudiedToday = skipIfStudiedToday
            )
        }
        AlarmScheduler.scheduleDailyAlarm(getApplication(), enabled, h, m)
    }

    fun previewAlarmVoice() {
        val settings = progressState.value.settings
        sfxPlayer.play(GameSfx.STAGE_CLEAR)
        speechController.speakKorean(
            text = "민준아, 영어공부하자!",
            speechRate = settings.koreanAlarmRate,
            speechPitch = settings.koreanAlarmPitch,
            preferredVoiceName = settings.koreanVoiceName
        )
    }

    fun updateGitHubRepo(owner: String, repo: String) {
        repository.updateSettings {
            it.copy(githubOwner = owner.trim(), githubRepo = repo.trim())
        }
    }

    fun updateParentCoupon(milestoneDay: Int, newTitle: String) {
        repository.update { state ->
            val updated = state.coupons.map {
                if (it.milestoneDay == milestoneDay) it.copy(title = newTitle.trim()) else it
            }
            state.copy(coupons = updated)
        }
    }

    fun markCouponClaimed(milestoneDay: Int) {
        sfxPlayer.play(GameSfx.COIN)
        repository.update { state ->
            val updated = state.coupons.map {
                if (it.milestoneDay == milestoneDay) it.copy(claimed = true) else it
            }
            state.copy(coupons = updated)
        }
    }

    // ==================== GitHub 자동 업데이트 ====================

    fun checkForUpdates(silent: Boolean = false) {
        val settings = progressState.value.settings
        if (!silent) _updateState.value = UpdateUiState.Checking
        viewModelScope.launch {
            val result = updater.checkLatestRelease(
                owner = settings.githubOwner,
                repo = settings.githubRepo,
                appId = BuildConfig.UPDATE_APP_ID,
                currentVersionName = BuildConfig.VERSION_NAME,
                currentVersionCode = BuildConfig.VERSION_CODE
            )
            result.fold(
                onSuccess = { info ->
                    _updateState.value = if (info.isUpdateAvailable) {
                        UpdateUiState.Available(info)
                    } else if (!silent) {
                        UpdateUiState.UpToDate(BuildConfig.VERSION_NAME)
                    } else {
                        UpdateUiState.Idle
                    }
                },
                onFailure = { error ->
                    if (!silent) {
                        _updateState.value = UpdateUiState.Error(error.message ?: "업데이트 확인 실패")
                    }
                }
            )
        }
    }

    fun downloadAndPrepareUpdate(info: UpdateInfo) {
        _updateState.value = UpdateUiState.Downloading(info, 0f)
        viewModelScope.launch {
            val result = updater.downloadApk(info.apkDownloadUrl) { progress ->
                _updateState.value = UpdateUiState.Downloading(info, progress)
            }
            result.fold(
                onSuccess = { file ->
                    _updateState.value = UpdateUiState.ReadyToInstall(info, file)
                },
                onFailure = { err ->
                    _updateState.value = UpdateUiState.Error(err.message ?: "다운로드 실패")
                }
            )
        }
    }

    override fun onCleared() {
        speechController.release()
        sfxPlayer.release()
        super.onCleared()
    }
}
