package com.example.scheduleapp.receiver

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.example.scheduleapp.data.AppDatabase
import com.example.scheduleapp.util.AlarmScheduler
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class BootReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == Intent.ACTION_BOOT_COMPLETED) {
            val db = AppDatabase.getDatabase(context)
            CoroutineScope(Dispatchers.IO).launch {
                val alarms = db.scheduleDao().getAllAlarms().first()
                alarms.forEach {
                    AlarmScheduler.scheduleAlarm(context, it)
                }
            }
        }
    }
}
