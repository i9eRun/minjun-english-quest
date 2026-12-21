package com.minjun.englishquest.alarm

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.Build
import androidx.core.app.NotificationCompat
import com.minjun.englishquest.R
import com.minjun.englishquest.data.ProgressRepository
import java.time.LocalDate

class AlarmReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        val repo = ProgressRepository(context)
        val state = repo.state.value
        val settings = state.settings

        // 다음 날 알람을 항상 먼저 재예약
        if (settings.alarmEnabled) {
            AlarmScheduler.scheduleDailyAlarm(
                context = context,
                enabled = true,
                hour = settings.alarmHour,
                minute = settings.alarmMinute
            )
        }

        if (!settings.alarmEnabled) return

        // 오늘 이미 공부한 경우 건너뛰기 옵션 처리
        val today = LocalDate.now().toString()
        if (settings.skipAlarmIfStudiedToday && state.lastStudyDate == today) {
            return
        }

        showAlarmNotificationAndScreen(context)
    }

    private fun showAlarmNotificationAndScreen(context: Context) {
        val notificationManager =
            context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                CHANNEL_ID,
                "아침 영어공부 알람",
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = "매일 아침 민준이에게 영어공부 시간을 알려줘요"
                enableVibration(true)
            }
            notificationManager.createNotificationChannel(channel)
        }

        val fullScreenIntent = Intent(context, MorningAlarmActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
        }
        val fullScreenPendingIntent = PendingIntent.getActivity(
            context,
            9002,
            fullScreenIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val notification = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_launcher_foreground)
            .setContentTitle("민준아, 영어공부하자! 🐉")
            .setContentText("오늘의 영어 대화 미션이 기다리고 있어요!")
            .setPriority(NotificationCompat.PRIORITY_MAX)
            .setCategory(NotificationCompat.CATEGORY_ALARM)
            .setAutoCancel(true)
            .setContentIntent(fullScreenPendingIntent)
            .setFullScreenIntent(fullScreenPendingIntent, true)
            .build()

        notificationManager.notify(NOTIFICATION_ID, notification)

        try {
            context.startActivity(fullScreenIntent)
        } catch (_: Exception) {
            // Android 10+ 백그라운드 제한 시 FullScreenIntent 알림으로 표시됨
        }
    }

    companion object {
        const val ACTION_MORNING_STUDY_ALARM = "com.minjun.englishquest.ACTION_MORNING_STUDY_ALARM"
        const val CHANNEL_ID = "minjun_morning_alarm_channel"
        const val NOTIFICATION_ID = 9090
    }
}
