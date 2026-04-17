package com.example.scheduleapp.receiver

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.media.AudioAttributes
import android.media.RingtoneManager
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager
import com.example.scheduleapp.util.NotificationHelper

class AlarmReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val scheduleId = intent.getStringExtra("EXTRA_SCHEDULE_ID") ?: return
        val memo = intent.getStringExtra("EXTRA_MEMO") ?: "Schedule Alarm"
        val tone = intent.getStringExtra("EXTRA_TONE") ?: "beep"
        val vibrate = intent.getBooleanExtra("EXTRA_VIBRATE", false)

        // Show notification
        NotificationHelper.showNotification(
            context,
            scheduleId,
            "일정 알림",
            memo
        )

        // Play alarm sound (using default notification/alarm sound for simplicity)
        try {
            val alarmUri = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_ALARM)
                ?: RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION)
            val ringtone = RingtoneManager.getRingtone(context, alarmUri)
            ringtone.play()
            // Stopper logic: usually alarms need a dedicated activity to stop them, 
            // but here we just play once or for a short duration.
        } catch (e: Exception) {
            e.printStackTrace()
        }

        // Vibrate
        if (vibrate) {
            val vibrator = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                val vibratorManager = context.getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as VibratorManager
                vibratorManager.defaultVibrator
            } else {
                @Suppress("DEPRECATION")
                context.getSystemService(Context.VIBRATOR_SERVICE) as Vibrator
            }

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                vibrator.vibrate(VibrationEffect.createOneShot(2000, VibrationEffect.DEFAULT_AMPLITUDE))
            } else {
                @Suppress("DEPRECATION")
                vibrator.vibrate(2000)
            }
        }
    }
}
