package com.example.scheduleapp.util

import android.icu.util.Calendar
import android.icu.util.ChineseCalendar
import java.util.Date

object LunarCalendarHelper {
    /**
     * Converts a solar date to a lunar day label (e.g., "1.15").
     */
    fun getLunarDayLabel(solarDate: Date): String {
        val chineseCalendar = ChineseCalendar(solarDate)
        val month = chineseCalendar.get(ChineseCalendar.MONTH) + 1
        val day = chineseCalendar.get(ChineseCalendar.DAY_OF_MONTH)
        return "$month.$day"
    }
}
