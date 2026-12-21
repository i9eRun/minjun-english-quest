package com.minjun.englishquest.engine

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import java.util.Locale
import java.util.UUID

/**
 * 포켓몬 키즈폰에 기본 내장된 Android TTS(영어/한국어) 및 SpeechRecognizer(영어 STT) 제어기.
 */
class SpeechController(private val context: Context) {

    private var tts: TextToSpeech? = null
    private var ttsReady = false
    private var speechRecognizer: SpeechRecognizer? = null
    private var pendingSpeakAction: (() -> Unit)? = null

    init {
        tts = TextToSpeech(context.applicationContext) { status ->
            ttsReady = (status == TextToSpeech.SUCCESS)
            if (ttsReady) {
                tts?.language = Locale.US
                pendingSpeakAction?.invoke()
                pendingSpeakAction = null
            }
        }
    }

    fun speakEnglish(
        text: String,
        speechRate: Float = 0.9f,
        onDone: (() -> Unit)? = null
    ) {
        val action = {
            tts?.let { engine ->
                engine.language = Locale.US
                engine.setSpeechRate(speechRate.coerceIn(0.55f, 1.25f))
                engine.setPitch(1.05f)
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
        onDone: (() -> Unit)? = null
    ) {
        val action = {
            tts?.let { engine ->
                engine.language = Locale.KOREAN
                engine.setSpeechRate(0.95f)
                engine.setPitch(1.08f)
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
            Unit
        }
        if (ttsReady) {
            action()
        } else {
            pendingSpeakAction = action
        }
    }

    fun stopSpeaking() {
        tts?.stop()
    }

    fun isSpeechRecognitionAvailable(): Boolean =
        SpeechRecognizer.isRecognitionAvailable(context)

    fun startListeningEnglish(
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
            putExtra(RecognizerIntent.EXTRA_LANGUAGE, "en-US")
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_PREFERENCE, "en-US")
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
