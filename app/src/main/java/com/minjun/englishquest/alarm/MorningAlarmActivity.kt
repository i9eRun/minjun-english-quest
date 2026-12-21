package com.minjun.englishquest.alarm

import android.content.Intent
import android.media.MediaPlayer
import android.os.Build
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.WindowManager
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.minjun.englishquest.MainActivity
import com.minjun.englishquest.R
import com.minjun.englishquest.data.ProgressRepository
import com.minjun.englishquest.engine.SpeechController

class MorningAlarmActivity : ComponentActivity() {

    private var mediaPlayer: MediaPlayer? = null
    private var speechController: SpeechController? = null
    private val handler = Handler(Looper.getMainLooper())
    private var repeatCount = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O_MR1) {
            setShowWhenLocked(true)
            setTurnScreenOn(true)
        } else {
            @Suppress("DEPRECATION")
            window.addFlags(
                WindowManager.LayoutParams.FLAG_SHOW_WHEN_LOCKED or
                    WindowManager.LayoutParams.FLAG_TURN_SCREEN_ON or
                    WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON
            )
        }

        speechController = SpeechController(this)
        playChimeAndVoice()

        setContent {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            listOf(Color(0xFF1565C0), Color(0xFF42A5F5), Color(0xFFFFF8E1))
                        )
                    )
                    .safeDrawingPadding()
                    .padding(24.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(text = "☀️🐉", fontSize = 72.sp)
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = "민준아,\n영어공부하자!",
                        fontSize = 36.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color.White,
                        textAlign = TextAlign.Center,
                        lineHeight = 44.sp
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "오늘의 대화 미션을 클리어하고\n스피키에게 경험치를 주자!",
                        fontSize = 18.sp,
                        color = Color.White.copy(alpha = 0.92f),
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(36.dp))
                    Button(
                        onClick = {
                            stopAudio()
                            startActivity(
                                Intent(this@MorningAlarmActivity, MainActivity::class.java).apply {
                                    flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
                                }
                            )
                            finish()
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(62.dp),
                        shape = RoundedCornerShape(20.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFB300))
                    ) {
                        Text(
                            text = "지금 영어공부 시작하기! 🚀",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF1A237E)
                        )
                    }
                    Spacer(modifier = Modifier.height(14.dp))
                    OutlinedButton(
                        onClick = {
                            stopAudio()
                            finish()
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Text(
                            text = "알람 끄기",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = Color(0xFF1565C0)
                        )
                    }
                }
            }
        }
    }

    private fun playChimeAndVoice() {
        try {
            mediaPlayer = MediaPlayer.create(this, R.raw.alarm_chime)?.apply {
                setOnCompletionListener {
                    speakWakeUpPhrase()
                }
                start()
            } ?: run {
                speakWakeUpPhrase()
                null
            }
        } catch (_: Exception) {
            speakWakeUpPhrase()
        }
    }

    private fun speakWakeUpPhrase() {
        if (repeatCount >= 3) return
        repeatCount++
        val settings = ProgressRepository(this).state.value.settings
        speechController?.speakKorean(
            text = "민준아, 영어공부하자!",
            speechRate = settings.koreanAlarmRate,
            speechPitch = settings.koreanAlarmPitch,
            preferredVoiceName = settings.koreanVoiceName
        ) {
            if (repeatCount < 3) {
                handler.postDelayed({ speakWakeUpPhrase() }, 2500L)
            }
        }
    }

    private fun stopAudio() {
        handler.removeCallbacksAndMessages(null)
        try {
            mediaPlayer?.stop()
            mediaPlayer?.release()
        } catch (_: Exception) {
        }
        mediaPlayer = null
        speechController?.stopSpeaking()
    }

    override fun onDestroy() {
        stopAudio()
        speechController?.release()
        super.onDestroy()
    }
}
