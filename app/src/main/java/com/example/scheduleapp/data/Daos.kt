package com.example.scheduleapp.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface ScheduleDao {
    @Query("SELECT * FROM schedules WHERE dateKey = :dateKey")
    fun getSchedulesForDate(dateKey: String): Flow<List<ScheduleEntity>>

    @Query("SELECT * FROM schedules WHERE dateKey BETWEEN :fromKey AND :toKey AND memo LIKE '%' || :keyword || '%'")
    fun searchSchedules(fromKey: String, toKey: String, keyword: String): Flow<List<ScheduleEntity>>

    @Query("SELECT * FROM schedules WHERE alarmEnabled = 1")
    fun getAllAlarms(): Flow<List<ScheduleEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSchedule(schedule: ScheduleEntity)

    @Delete
    suspend fun deleteSchedule(schedule: ScheduleEntity)

    @Query("SELECT * FROM schedules WHERE id = :id")
    suspend fun getScheduleById(id: String): ScheduleEntity?
}

@Dao
interface AnniversaryDao {
    @Query("SELECT * FROM anniversaries WHERE month = :month AND day = :day")
    fun getAnniversariesForDate(month: Int, day: Int): Flow<List<AnniversaryEntity>>

    @Query("SELECT * FROM anniversaries ORDER BY month ASC, day ASC")
    fun getAllAnniversaries(): Flow<List<AnniversaryEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAnniversary(anniversary: AnniversaryEntity)

    @Delete
    suspend fun deleteAnniversary(anniversary: AnniversaryEntity)
}
