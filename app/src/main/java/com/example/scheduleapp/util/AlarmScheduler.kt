package com.example.scheduleapp.util

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import android.provider.Settings
import android.util.Log
import com.example.scheduleapp.data.ScheduleEntity
import com.example.scheduleapp.receiver.AlarmReceiver
import java.util.*

object AlarmScheduler {
    fun scheduleAlarm(context: Context, schedule: ScheduleEntity) {
        if (!schedule.alarmEnabled) {
            cancelAlarm(context, schedule.id)
            return
        }

        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager

        // Check for permission on Android 12+
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            if (!alarmManager.canScheduleExactAlarms()) {
                // If we can't schedule exact alarms, we should prompt the user, 
                // but for now we'll just fall back or log it.
                Log.w("AlarmScheduler", "Exact alarms not allowed")
                return
            }
        }

        val date = DateUtils.parseDateKey(schedule.dateKey) ?: return
        val calendar = Calendar.getInstance()
        calendar.time = date
        calendar.set(Calendar.HOUR_OF_DAY, schedule.alarmHour)
        calendar.set(Calendar.MINUTE, schedule.alarmMinute)
        calendar.set(Calendar.SECOND, 0)
        calendar.set(Calendar.MILLISECOND, 0)

        // Apply "before" minutes
        calendar.add(Calendar.MINUTE, -schedule.alarmBeforeMinutes)

        val triggerAtMs = calendar.timeInMillis
        if (triggerAtMs <= System.currentTimeMillis()) {
            // Already passed
            return
        }

        val intent = Intent(context, AlarmReceiver::class.java).apply {
            putExtra("EXTRA_SCHEDULE_ID", schedule.id)
            putExtra("EXTRA_MEMO", schedule.memo)
            putExtra("EXTRA_TONE", schedule.alarmTone)
            putExtra("EXTRA_VIBRATE", schedule.alarmVibrate)
        }

        val pendingIntent = PendingIntent.getBroadcast(
            context,
            schedule.id.hashCode(),
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            alarmManager.setExactAndAllowWhileIdle(
                AlarmManager.RTC_WAKEUP,
                triggerAtMs,
                pendingIntent
            )
        } else {
            alarmManager.setExact(
                AlarmManager.RTC_WAKEUP,
                triggerAtMs,
                pendingIntent
            )
        }
    }

    fun cancelAlarm(context: Context, scheduleId: String) {
        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
        val intent = Intent(context, AlarmReceiver::class.java)
        val pendingIntent = PendingIntent.getBroadcast(
            context,
            scheduleId.hashCode(),
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        alarmManager.cancel(pendingIntent)
    }
}
