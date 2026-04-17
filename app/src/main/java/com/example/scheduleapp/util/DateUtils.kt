package com.example.scheduleapp.util

import java.text.SimpleDateFormat
import java.util.*

object DateUtils {
    private val keyFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())

    fun toDateKey(date: Date): String = keyFormat.format(date)

    fun parseDateKey(key: String): Date? {
        return try {
            keyFormat.parse(key)
        } catch (e: Exception) {
            null
        }
    }

    fun startOfToday(): Date {
        val cal = Calendar.getInstance()
        cal.set(Calendar.HOUR_OF_DAY, 0)
        cal.set(Calendar.MINUTE, 0)
        cal.set(Calendar.SECOND, 0)
        cal.set(Calendar.MILLISECOND, 0)
        return cal.time
    }

    fun addDays(date: Date, days: Int): Date {
        val cal = Calendar.getInstance()
        cal.time = date
        cal.add(Calendar.DATE, days)
        return cal.time
    }

    fun getDaysInMonth(year: Int, monthIndex0: Int): Int {
        val cal = Calendar.getInstance()
        cal.set(year, monthIndex0, 1)
        return cal.getActualMaximum(Calendar.DAY_OF_MONTH)
    }

    fun getStartWeekday(year: Int, monthIndex0: Int): Int {
        val cal = Calendar.getInstance()
        cal.set(year, monthIndex0, 1)
        return cal.get(Calendar.DAY_OF_WEEK) - 1 // 0 = Sunday
    }
}
