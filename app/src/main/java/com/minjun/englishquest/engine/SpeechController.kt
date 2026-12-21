package com.minjun.englishquest.engine

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import android.speech.tts.Voice
import com.minjun.englishquest.model.DeviceVoiceOption
import com.minjun.englishquest.model.VoiceAccent
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.Locale
import java.util.UUID

/**
 * 포켓몬 키즈폰에 내장된 Android TTS(다양한 억양/보이스/피치/속도) 및 SpeechRecognizer(영어 STT) 제어기.
 */
class SpeechController(private val context: Context) {

    private var tts: TextToSpeech? = null
    private var ttsReady = false
    private var speechRecognizer: SpeechRecognizer? = null
    private var pendingSpeakAction: (() -> Unit)? = null

    private val _englishVoices = MutableStateFlow<List<DeviceVoiceOption>>(emptyList())
    val englishVoices: StateFlow<List<DeviceVoiceOption>> = _englishVoices.asStateFlow()

    private val _koreanVoices = MutableStateFlow<List<DeviceVoiceOption>>(emptyList())
    val koreanVoices: StateFlow<List<DeviceVoiceOption>> = _koreanVoices.asStateFlow()

    init {
        tts = TextToSpeech(context.applicationContext) { status ->
            ttsReady = (status == TextToSpeech.SUCCESS)
            if (ttsReady) {
                tts?.language = Locale.US
                refreshAvailableVoices()
                pendingSpeakAction?.invoke()
                pendingSpeakAction = null
            }
        }
    }

    fun refreshAvailableVoices() {
        val engine = tts ?: return
        val allVoices = try {
            engine.voices.orEmpty()
        } catch (_: Exception) {
            emptySet()
        }

        val enList = allVoices
            .filter { it.locale?.language.equals("en", ignoreCase = true) }
            .sortedWith(
                compareBy<Voice> { it.isNetworkConnectionRequired }
                    .thenBy { it.locale?.country ?: "" }
                    .thenBy { it.name }
            )
            .take(24)

        val enCounters = mutableMapOf<String, Int>()
        _englishVoices.value = enList.map { voice ->
            val tag = voice.locale?.toLanguageTag() ?: "en-US"
            val countryLabel = when (voice.locale?.country?.uppercase()) {
                "US" -> "🇺🇸 미국"
                "GB" -> "🇬🇧 영국"
                "AU" -> "🇦🇺 호주"
                "CA" -> "🇨🇦 캐나다"
                "IN" -> "🇮🇳 인도"
                else -> "🌐 영어($tag)"
            }
            val idx = (enCounters[countryLabel] ?: 0) + 1
            enCounters[countryLabel] = idx
            val qualityTag = if (voice.isNetworkConnectionRequired) "고음질 온라인" else "오프라인"
            DeviceVoiceOption(
                name = voice.name,
                displayLabel = "$countryLabel 음성 $idx ($qualityTag)",
                localeTag = tag,
                isNetworkRequired = voice.isNetworkConnectionRequired
            )
        }

        val koList = allVoices
            .filter { it.locale?.language.equals("ko", ignoreCase = true) }
            .sortedWith(
                compareBy<Voice> { it.isNetworkConnectionRequired }
                    .thenBy { it.name }
            )
            .take(12)

        _koreanVoices.value = koList.mapIndexed { idx, voice ->
            val qualityTag = if (voice.isNetworkConnectionRequired) "고음질 온라인" else "오프라인"
            DeviceVoiceOption(
                name = voice.name,
                displayLabel = "🇰🇷 한국어 음성 ${idx + 1} ($qualityTag)",
                localeTag = voice.locale?.toLanguageTag() ?: "ko-KR",
                isNetworkRequired = voice.isNetworkConnectionRequired
            )
        }
    }

    fun speakEnglish(
        text: String,
        speechRate: Float = 0.90f,
        speechPitch: Float = 1.05f,
        accent: VoiceAccent = VoiceAccent.US,
        preferredVoiceName: String = "",
        onDone: (() -> Unit)? = null
    ) {
        val action = {
            tts?.let { engine ->
                applyEnglishVoice(engine, accent, preferredVoiceName)
                engine.setSpeechRate(speechRate.coerceIn(0.55f, 1.30f))
                engine.setPitch(speechPitch.coerceIn(0.65f, 1.45f))
                speakWithCallback(engine, text, onDone)
            }
            Unit
        }
        if (ttsReady) {
            action()
        } else {
            pendingSpeakAction = action
        }
    }

    fun speakKorean(
        text: String,
        speechRate: Float = 0.95f,
        speechPitch: Float = 1.08f,
        preferredVoiceName: String = "",
        onDone: (() -> Unit)? = null
    ) {
        val action = {
            tts?.let { engine ->
                applyKoreanVoice(engine, preferredVoiceName)
                engine.setSpeechRate(speechRate.coerceIn(0.65f, 1.25f))
                engine.setPitch(speechPitch.coerceIn(0.75f, 1.35f))
                speakWithCallback(engine, text, onDone)
            }
            Unit
        }
        if (ttsReady) {
            action()
        } else {
            pendingSpeakAction = action
        }
    }

    private fun applyEnglishVoice(
        engine: TextToSpeech,
        accent: VoiceAccent,
        preferredVoiceName: String
    ) {
        val voices = try {
            engine.voices.orEmpty()
        } catch (_: Exception) {
            emptySet()
        }

        if (preferredVoiceName.isNotBlank()) {
            val exact = voices.firstOrNull { it.name == preferredVoiceName }
            if (exact != null) {
                engine.voice = exact
                return
            }
        }

        val targetLocale = Locale.forLanguageTag(accent.languageTag)
        val matchedVoice = voices
            .filter {
                it.locale?.language.equals("en", ignoreCase = true) &&
                    it.locale?.country.equals(targetLocale.country, ignoreCase = true)
            }
            .minByOrNull { if (it.isNetworkConnectionRequired) 1 else 0 }

        if (matchedVoice != null) {
            engine.voice = matchedVoice
        } else {
            val langResult = engine.setLanguage(targetLocale)
            if (langResult == TextToSpeech.LANG_MISSING_DATA ||
                langResult == TextToSpeech.LANG_NOT_SUPPORTED
            ) {
                engine.language = Locale.US
            }
        }
    }

    private fun applyKoreanVoice(engine: TextToSpeech, preferredVoiceName: String) {
        if (preferredVoiceName.isNotBlank()) {
            val exact = try {
                engine.voices.orEmpty().firstOrNull { it.name == preferredVoiceName }
            } catch (_: Exception) {
                null
            }
            if (exact != null) {
                engine.voice = exact
                return
            }
        }
        engine.language = Locale.KOREAN
    }

    private fun speakWithCallback(
        engine: TextToSpeech,
        text: String,
        onDone: (() -> Unit)?
    ) {
        val utteranceId = UUID.randomUUID().toString()
        engine.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
            override fun onStart(id: String?) {}
            override fun onDone(id: String?) {
                if (id == utteranceId) onDone?.invoke()
            }
            @Deprecated("Deprecated in Java")
            override fun onError(id: String?) {
                if (id == utteranceId) onDone?.invoke()
            }
        })
        engine.speak(text, TextToSpeech.QUEUE_FLUSH, null, utteranceId)
    }

    fun stopSpeaking() {
        tts?.stop()
    }

    fun isSpeechRecognitionAvailable(): Boolean =
        SpeechRecognizer.isRecognitionAvailable(context)

    fun startListeningEnglish(
        accent: VoiceAccent = VoiceAccent.US,
        onReady: () -> Unit,
        onPartial: (String) -> Unit,
        onResults: (List<String>) -> Unit,
        onError: (String) -> Unit
    ) {
        stopSpeaking()
        stopListening()

        if (!isSpeechRecognitionAvailable()) {
            onError("이 기기에서 음성 인식을 사용할 수 없어요. 구글 앱 음성 기능을 확인해 주세요.")
            return
        }

        val recognizer = SpeechRecognizer.createSpeechRecognizer(context)
        speechRecognizer = recognizer
        recognizer.setRecognitionListener(object : RecognitionListener {
            override fun onReadyForSpeech(params: Bundle?) = onReady()
            override fun onBeginningOfSpeech() {}
            override fun onRmsChanged(rmsdB: Float) {}
            override fun onBufferReceived(buffer: ByteArray?) {}
            override fun onEndOfSpeech() {}

            override fun onError(error: Int) {
                val message = when (error) {
                    SpeechRecognizer.ERROR_NO_MATCH -> "잘 못 알아들었어요. 조금 더 크게 말해볼까요?"
                    SpeechRecognizer.ERROR_SPEECH_TIMEOUT -> "말소리가 안 들렸어요. 마이크를 누르고 바로 말해 주세요!"
                    SpeechRecognizer.ERROR_AUDIO -> "마이크 오류가 발생했어요. 다시 시도해 주세요."
                    SpeechRecognizer.ERROR_INSUFFICIENT_PERMISSIONS -> "마이크 권한을 허용해 주세요!"
                    SpeechRecognizer.ERROR_NETWORK, SpeechRecognizer.ERROR_NETWORK_TIMEOUT ->
                        "인터넷 연결이 약해요. 와이파이를 확인하고 다시 말해 주세요!"
                    else -> "다시 한번 또박또박 말해볼까요?"
                }
                onError(message)
            }

            override fun onResults(results: Bundle?) {
                val matches = results?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION).orEmpty()
                onResults(matches)
            }

            override fun onPartialResults(partialResults: Bundle?) {
                val partial = partialResults
                    ?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                    ?.firstOrNull()
                if (!partial.isNullOrBlank()) onPartial(partial)
            }

            override fun onEvent(eventType: Int, params: Bundle?) {}
        })

        val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
            putExtra(RecognizerIntent.EXTRA_LANGUAGE, accent.languageTag)
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_PREFERENCE, accent.languageTag)
            putExtra(RecognizerIntent.EXTRA_ONLY_RETURN_LANGUAGE_PREFERENCE, true)
            putExtra(RecognizerIntent.EXTRA_PARTIAL_RESULTS, true)
            putExtra(RecognizerIntent.EXTRA_MAX_RESULTS, 5)
            putExtra(RecognizerIntent.EXTRA_SPEECH_INPUT_COMPLETE_SILENCE_LENGTH_MILLIS, 1600L)
            putExtra(RecognizerIntent.EXTRA_SPEECH_INPUT_POSSIBLY_COMPLETE_SILENCE_LENGTH_MILLIS, 1200L)
        }
        recognizer.startListening(intent)
    }

    fun stopListening() {
        try {
            speechRecognizer?.cancel()
            speechRecognizer?.destroy()
        } catch (_: Exception) {
        } finally {
            speechRecognizer = null
        }
    }

    fun release() {
        stopListening()
        tts?.stop()
        tts?.shutdown()
        tts = null
    }
}
