package com.minjun.englishquest.alarm

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.minjun.englishquest.data.ProgressRepository

class BootReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val action = intent.action ?: return
        if (action == Intent.ACTION_BOOT_COMPLETED ||
            action == Intent.ACTION_TIME_CHANGED ||
            action == Intent.ACTION_TIMEZONE_CHANGED
        ) {
            val settings = ProgressRepository(context).state.value.settings
            AlarmScheduler.scheduleDailyAlarm(
                context = context,
                enabled = settings.alarmEnabled,
                hour = settings.alarmHour,
                minute = settings.alarmMinute
            )
        }
    }
}
