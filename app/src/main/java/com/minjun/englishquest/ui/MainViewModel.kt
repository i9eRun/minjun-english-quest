package com.minjun.englishquest.ui

import android.app.Application
import android.media.MediaPlayer
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.minjun.englishquest.BuildConfig
import com.minjun.englishquest.R
import com.minjun.englishquest.alarm.AlarmScheduler
import com.minjun.englishquest.data.CurriculumData
import com.minjun.englishquest.data.ProgressRepository
import com.minjun.englishquest.engine.ProgressionEngine
import com.minjun.englishquest.engine.SpeechController
import com.minjun.englishquest.engine.SpeechEvaluator
import com.minjun.englishquest.model.DeviceVoiceOption
import com.minjun.englishquest.model.EvaluationResult
import com.minjun.englishquest.model.HintLevel
import com.minjun.englishquest.model.LessonDay
import com.minjun.englishquest.model.RewardSummary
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

data class RoleplaySessionState(
    val lesson: LessonDay = CurriculumData.getDay(1),
    val role: SpeakingRole = SpeakingRole.APP_A_USER_B,
    val currentLineIndex: Int = 0,
    val isAppSpeaking: Boolean = false,
    val isListening: Boolean = false,
    val partialSpeechText: String = "",
    val lastEvaluation: EvaluationResult? = null,
    val errorMessage: String? = null,
    val retriesOnCurrentLine: Int = 0,
    val completedScores: List<Int> = emptyList(),
    val isFinished: Boolean = false
) {
    val currentLine get() = lesson.lines.getOrNull(currentLineIndex)

    fun isUsersTurn(lineSpeaker: String): Boolean = when (role) {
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
    val updater = GitHubUpdater(application)

    val progressState: StateFlow<UserProgressState> = repository.state
    val availableEnglishVoices: StateFlow<List<DeviceVoiceOption>> = speechController.englishVoices
    val availableKoreanVoices: StateFlow<List<DeviceVoiceOption>> = speechController.koreanVoices

    private val _session = MutableStateFlow(RoleplaySessionState())
    val session: StateFlow<RoleplaySessionState> = _session.asStateFlow()

    private val _pendingReward = MutableStateFlow<RewardSummary?>(null)
    val pendingReward: StateFlow<RewardSummary?> = _pendingReward.asStateFlow()

    private val _updateState = MutableStateFlow<UpdateUiState>(UpdateUiState.Idle)
    val updateState: StateFlow<UpdateUiState> = _updateState.asStateFlow()

    private var fanfarePlayer: MediaPlayer? = null

    init {
        val settings = progressState.value.settings
        AlarmScheduler.scheduleDailyAlarm(
            context = application,
            enabled = settings.alarmEnabled,
            hour = settings.alarmHour,
            minute = settings.alarmMinute
        )
    }

    fun startLesson(dayNumber: Int, role: SpeakingRole = SpeakingRole.APP_A_USER_B) {
        speechController.stopListening()
        speechController.stopSpeaking()
        val lesson = CurriculumData.getDay(dayNumber)
        _pendingReward.value = null
        _session.value = RoleplaySessionState(
            lesson = lesson,
            role = role,
            currentLineIndex = 0
        )
        processCurrentTurnIfApp()
    }

    fun swapRole() {
        val current = _session.value
        startLesson(current.lesson.day, current.role.swapped())
    }

    // ==================== 음성 다양화 설정 ====================

    fun applyVoicePreset(preset: VoicePreset) {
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
        val next = all[(currentIdx + 1) % all.size]
        applyVoicePreset(next)
    }

    fun setVoiceAccent(accent: VoiceAccent) {
        repository.updateSettings {
            it.copy(
                voiceAccent = accent,
                englishVoiceName = "" // 억양을 바꾸면 해당 억양 최적 음성 자동 선택
            )
        }
    }

    fun setSpeechRate(rate: Float) {
        repository.updateSettings { it.copy(speechRate = rate.coerceIn(0.60f, 1.25f)) }
    }

    fun setSpeechPitch(pitch: Float) {
        repository.updateSettings { it.copy(speechPitch = pitch.coerceIn(0.70f, 1.35f)) }
    }

    fun setEnglishVoiceName(voiceName: String) {
        repository.updateSettings { it.copy(englishVoiceName = voiceName) }
    }

    fun setKoreanVoiceName(voiceName: String) {
        repository.updateSettings { it.copy(koreanVoiceName = voiceName) }
    }

    fun setKoreanAlarmTone(rate: Float, pitch: Float) {
        repository.updateSettings {
            it.copy(
                koreanAlarmRate = rate.coerceIn(0.70f, 1.20f),
                koreanAlarmPitch = pitch.coerceIn(0.80f, 1.30f)
            )
        }
    }

    fun refreshDeviceVoices() {
        speechController.refreshAvailableVoices()
    }

    fun previewEnglishVoice(sampleText: String = "Hello, Minjun! Let's speak English together!") {
        speakLine(sampleText)
    }

    fun cycleHintLevel() {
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

    fun startUserSpeaking() {
        val current = _session.value
        val line = current.currentLine ?: return
        if (!current.isUsersTurn(line.speaker) || current.isFinished) return

        _session.value = current.copy(
            isListening = true,
            partialSpeechText = "",
            errorMessage = null,
            lastEvaluation = null
        )

        speechController.startListeningEnglish(
            accent = progressState.value.settings.voiceAccent,
            onReady = {
                _session.value = _session.value.copy(isListening = true, errorMessage = null)
            },
            onPartial = { partial ->
                _session.value = _session.value.copy(partialSpeechText = partial)
            },
            onResults = { candidates ->
                val active = _session.value
                val targetLine = active.currentLine ?: return@startListeningEnglish
                val evaluation = SpeechEvaluator.evaluate(targetLine.english, candidates)

                if (evaluation.passed) {
                    val updatedScores = active.completedScores + evaluation.score
                    _session.value = active.copy(
                        isListening = false,
                        lastEvaluation = evaluation,
                        errorMessage = null,
                        retriesOnCurrentLine = 0,
                        completedScores = updatedScores
                    )
                    viewModelScope.launch {
                        delay(950L)
                        advanceToNextTurn()
                    }
                } else {
                    _session.value = active.copy(
                        isListening = false,
                        lastEvaluation = evaluation,
                        retriesOnCurrentLine = active.retriesOnCurrentLine + 1
                    )
                }
            },
            onError = { errorMsg ->
                _session.value = _session.value.copy(
                    isListening = false,
                    errorMessage = errorMsg,
                    retriesOnCurrentLine = _session.value.retriesOnCurrentLine + 1
                )
            }
        )
    }

    fun stopUserSpeaking() {
        speechController.stopListening()
        _session.value = _session.value.copy(isListening = false)
    }

    fun passCurrentTurnWithPractice() {
        val active = _session.value
        val line = active.currentLine ?: return
        val updatedScores = active.completedScores + 75
        _session.value = active.copy(
            isListening = false,
            errorMessage = null,
            retriesOnCurrentLine = 0,
            completedScores = updatedScores,
            lastEvaluation = SpeechEvaluator.evaluateSingle(line.english, line.english).copy(
                score = 75,
                feedbackKo = "열심히 따라 말했어요! 다음 문장으로 넘어가요 💪"
            )
        )
        viewModelScope.launch {
            delay(650L)
            advanceToNextTurn()
        }
    }

    private fun processCurrentTurnIfApp() {
        val active = _session.value
        val line = active.currentLine ?: return
        if (active.isUsersTurn(line.speaker)) return

        val settings = progressState.value.settings
        _session.value = active.copy(isAppSpeaking = true, errorMessage = null, lastEvaluation = null)
        speechController.speakEnglish(
            text = line.english,
            speechRate = settings.speechRate,
            speechPitch = settings.speechPitch,
            accent = settings.voiceAccent,
            preferredVoiceName = settings.englishVoiceName
        ) {
            viewModelScope.launch {
                _session.value = _session.value.copy(isAppSpeaking = false)
                delay(400L)
                advanceToNextTurn()
            }
        }
    }

    private fun advanceToNextTurn() {
        val active = _session.value
        val nextIndex = active.currentLineIndex + 1
        if (nextIndex >= active.lesson.lines.size) {
            completeLessonRound(active)
        } else {
            _session.value = active.copy(
                currentLineIndex = nextIndex,
                partialSpeechText = "",
                lastEvaluation = null,
                errorMessage = null,
                retriesOnCurrentLine = 0
            )
            processCurrentTurnIfApp()
        }
    }

    private fun completeLessonRound(active: RoleplaySessionState) {
        val avgScore = if (active.completedScores.isNotEmpty()) {
            active.completedScores.average().toInt()
        } else {
            85
        }
        val spokenCount = active.completedScores.size.coerceAtLeast(1)
        val hintLevel = progressState.value.settings.hintLevel

        var summaryResult: RewardSummary? = null
        repository.update { current ->
            val (nextState, summary) = ProgressionEngine.recordRoleCompletion(
                currentState = current,
                day = active.lesson.day,
                role = active.role,
                averageScore = avgScore,
                sentencesSpoken = spokenCount,
                hintLevel = hintLevel
            )
            summaryResult = summary
            nextState
        }

        _session.value = active.copy(isFinished = true, isListening = false, isAppSpeaking = false)
        _pendingReward.value = summaryResult
        playFanfareSound()
    }

    fun dismissRewardDialog() {
        _pendingReward.value = null
    }

    private fun playFanfareSound() {
        try {
            fanfarePlayer?.release()
            fanfarePlayer = MediaPlayer.create(getApplication(), R.raw.fanfare)?.apply {
                setOnCompletionListener { mp -> mp.release() }
                start()
            }
        } catch (_: Exception) {
        }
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
        val speakKo = {
            speechController.speakKorean(
                text = "민준아, 영어공부하자!",
                speechRate = settings.koreanAlarmRate,
                speechPitch = settings.koreanAlarmPitch,
                preferredVoiceName = settings.koreanVoiceName
            )
        }
        try {
            val mp = MediaPlayer.create(getApplication(), R.raw.alarm_chime)
            if (mp != null) {
                mp.setOnCompletionListener {
                    it.release()
                    speakKo()
                }
                mp.start()
            } else {
                speakKo()
            }
        } catch (_: Exception) {
            speakKo()
        }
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
        if (!silent) {
            _updateState.value = UpdateUiState.Checking
        }
        viewModelScope.launch {
            val result = updater.checkLatestRelease(
                owner = settings.githubOwner,
                repo = settings.githubRepo,
                currentVersionName = BuildConfig.VERSION_NAME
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
        fanfarePlayer?.release()
        super.onCleared()
    }
}
