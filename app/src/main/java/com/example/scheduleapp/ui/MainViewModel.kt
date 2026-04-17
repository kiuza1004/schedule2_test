package com.example.scheduleapp.ui

import android.app.Application
import androidx.lifecycle.*
import com.example.scheduleapp.data.AnniversaryEntity
import com.example.scheduleapp.data.AppDatabase
import com.example.scheduleapp.data.ScheduleEntity
import com.example.scheduleapp.util.AlarmScheduler
import com.example.scheduleapp.util.DateUtils
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.util.*

class MainViewModel(application: Application) : AndroidViewModel(application) {
    private val db = AppDatabase.getDatabase(application)
    private val scheduleDao = db.scheduleDao()
    private val anniversaryDao = db.anniversaryDao()

    // UI state
    private val _viewYear = MutableStateFlow(Calendar.getInstance().get(Calendar.YEAR))
    val viewYear = _viewYear.asStateFlow()

    private val _viewMonth = MutableStateFlow(Calendar.getInstance().get(Calendar.MONTH) + 1)
    val viewMonth = _viewMonth.asStateFlow()

    private val _selectedKey = MutableStateFlow(DateUtils.toDateKey(Date()))
    val selectedKey = _selectedKey.asStateFlow()

    // Data streams
    val schedulesForSelectedDate = _selectedKey.flatMapLatest { key ->
        scheduleDao.getSchedulesForDate(key)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val anniversariesForSelectedDate = _selectedKey.flatMapLatest { key ->
        val date = DateUtils.parseDateKey(key) ?: return@flatMapLatest flowOf(emptyList())
        val cal = Calendar.getInstance().apply { time = date }
        anniversaryDao.getAnniversariesForDate(cal.get(Calendar.MONTH) + 1, cal.get(Calendar.DAY_OF_MONTH))
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun navigateMonth(delta: Int) {
        var nm = _viewMonth.value + delta
        var ny = _viewYear.value
        if (nm < 1) {
            nm = 12
            ny -= 1
        } else if (nm > 12) {
            nm = 1
            ny += 1
        }
        _viewMonth.value = nm
        _viewYear.value = ny
    }

    fun selectDate(key: String) {
        _selectedKey.value = key
    }

    fun saveSchedule(schedule: ScheduleEntity) {
        viewModelScope.launch {
            scheduleDao.insertSchedule(schedule)
            AlarmScheduler.scheduleAlarm(getApplication(), schedule)
        }
    }

    fun deleteSchedule(schedule: ScheduleEntity) {
        viewModelScope.launch {
            scheduleDao.deleteSchedule(schedule)
            AlarmScheduler.cancelAlarm(getApplication(), schedule.id)
        }
    }

    fun saveAnniversary(anniversary: AnniversaryEntity) {
        viewModelScope.launch {
            anniversaryDao.insertAnniversary(anniversary)
        }
    }

    fun deleteAnniversary(anniversary: AnniversaryEntity) {
        viewModelScope.launch {
            anniversaryDao.deleteAnniversary(anniversary)
        }
    }
}
