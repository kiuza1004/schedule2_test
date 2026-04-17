package com.example.scheduleapp.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.UUID

@Entity(tableName = "schedules")
data class ScheduleEntity(
    @PrimaryKey val id: String = UUID.randomUUID().toString(),
    val dateKey: String, // YYYY-MM-DD
    val memo: String,
    val alarmEnabled: Boolean = false,
    val alarmHour: Int = 9,
    val alarmMinute: Int = 0,
    val alarmBeforeMinutes: Int = 0,
    val alarmTone: String = "beep",
    val alarmVibrate: Boolean = false
)

@Entity(tableName = "anniversaries")
data class AnniversaryEntity(
    @PrimaryKey val id: String = UUID.randomUUID().toString(),
    val month: Int,
    val day: Int,
    val content: String
)
