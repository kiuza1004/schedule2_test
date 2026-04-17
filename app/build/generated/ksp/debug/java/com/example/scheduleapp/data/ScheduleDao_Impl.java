package com.example.scheduleapp.data;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class ScheduleDao_Impl implements ScheduleDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<ScheduleEntity> __insertionAdapterOfScheduleEntity;

  private final EntityDeletionOrUpdateAdapter<ScheduleEntity> __deletionAdapterOfScheduleEntity;

  public ScheduleDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfScheduleEntity = new EntityInsertionAdapter<ScheduleEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `schedules` (`id`,`dateKey`,`memo`,`alarmEnabled`,`alarmHour`,`alarmMinute`,`alarmBeforeMinutes`,`alarmTone`,`alarmVibrate`) VALUES (?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final ScheduleEntity entity) {
        statement.bindString(1, entity.getId());
        statement.bindString(2, entity.getDateKey());
        statement.bindString(3, entity.getMemo());
        final int _tmp = entity.getAlarmEnabled() ? 1 : 0;
        statement.bindLong(4, _tmp);
        statement.bindLong(5, entity.getAlarmHour());
        statement.bindLong(6, entity.getAlarmMinute());
        statement.bindLong(7, entity.getAlarmBeforeMinutes());
        statement.bindString(8, entity.getAlarmTone());
        final int _tmp_1 = entity.getAlarmVibrate() ? 1 : 0;
        statement.bindLong(9, _tmp_1);
      }
    };
    this.__deletionAdapterOfScheduleEntity = new EntityDeletionOrUpdateAdapter<ScheduleEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `schedules` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final ScheduleEntity entity) {
        statement.bindString(1, entity.getId());
      }
    };
  }

  @Override
  public Object insertSchedule(final ScheduleEntity schedule,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfScheduleEntity.insert(schedule);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteSchedule(final ScheduleEntity schedule,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfScheduleEntity.handle(schedule);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<ScheduleEntity>> getSchedulesForDate(final String dateKey) {
    final String _sql = "SELECT * FROM schedules WHERE dateKey = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, dateKey);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"schedules"}, new Callable<List<ScheduleEntity>>() {
      @Override
      @NonNull
      public List<ScheduleEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfDateKey = CursorUtil.getColumnIndexOrThrow(_cursor, "dateKey");
          final int _cursorIndexOfMemo = CursorUtil.getColumnIndexOrThrow(_cursor, "memo");
          final int _cursorIndexOfAlarmEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "alarmEnabled");
          final int _cursorIndexOfAlarmHour = CursorUtil.getColumnIndexOrThrow(_cursor, "alarmHour");
          final int _cursorIndexOfAlarmMinute = CursorUtil.getColumnIndexOrThrow(_cursor, "alarmMinute");
          final int _cursorIndexOfAlarmBeforeMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "alarmBeforeMinutes");
          final int _cursorIndexOfAlarmTone = CursorUtil.getColumnIndexOrThrow(_cursor, "alarmTone");
          final int _cursorIndexOfAlarmVibrate = CursorUtil.getColumnIndexOrThrow(_cursor, "alarmVibrate");
          final List<ScheduleEntity> _result = new ArrayList<ScheduleEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ScheduleEntity _item;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpDateKey;
            _tmpDateKey = _cursor.getString(_cursorIndexOfDateKey);
            final String _tmpMemo;
            _tmpMemo = _cursor.getString(_cursorIndexOfMemo);
            final boolean _tmpAlarmEnabled;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfAlarmEnabled);
            _tmpAlarmEnabled = _tmp != 0;
            final int _tmpAlarmHour;
            _tmpAlarmHour = _cursor.getInt(_cursorIndexOfAlarmHour);
            final int _tmpAlarmMinute;
            _tmpAlarmMinute = _cursor.getInt(_cursorIndexOfAlarmMinute);
            final int _tmpAlarmBeforeMinutes;
            _tmpAlarmBeforeMinutes = _cursor.getInt(_cursorIndexOfAlarmBeforeMinutes);
            final String _tmpAlarmTone;
            _tmpAlarmTone = _cursor.getString(_cursorIndexOfAlarmTone);
            final boolean _tmpAlarmVibrate;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfAlarmVibrate);
            _tmpAlarmVibrate = _tmp_1 != 0;
            _item = new ScheduleEntity(_tmpId,_tmpDateKey,_tmpMemo,_tmpAlarmEnabled,_tmpAlarmHour,_tmpAlarmMinute,_tmpAlarmBeforeMinutes,_tmpAlarmTone,_tmpAlarmVibrate);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<List<ScheduleEntity>> searchSchedules(final String fromKey, final String toKey,
      final String keyword) {
    final String _sql = "SELECT * FROM schedules WHERE dateKey BETWEEN ? AND ? AND memo LIKE '%' || ? || '%'";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 3);
    int _argIndex = 1;
    _statement.bindString(_argIndex, fromKey);
    _argIndex = 2;
    _statement.bindString(_argIndex, toKey);
    _argIndex = 3;
    _statement.bindString(_argIndex, keyword);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"schedules"}, new Callable<List<ScheduleEntity>>() {
      @Override
      @NonNull
      public List<ScheduleEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfDateKey = CursorUtil.getColumnIndexOrThrow(_cursor, "dateKey");
          final int _cursorIndexOfMemo = CursorUtil.getColumnIndexOrThrow(_cursor, "memo");
          final int _cursorIndexOfAlarmEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "alarmEnabled");
          final int _cursorIndexOfAlarmHour = CursorUtil.getColumnIndexOrThrow(_cursor, "alarmHour");
          final int _cursorIndexOfAlarmMinute = CursorUtil.getColumnIndexOrThrow(_cursor, "alarmMinute");
          final int _cursorIndexOfAlarmBeforeMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "alarmBeforeMinutes");
          final int _cursorIndexOfAlarmTone = CursorUtil.getColumnIndexOrThrow(_cursor, "alarmTone");
          final int _cursorIndexOfAlarmVibrate = CursorUtil.getColumnIndexOrThrow(_cursor, "alarmVibrate");
          final List<ScheduleEntity> _result = new ArrayList<ScheduleEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ScheduleEntity _item;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpDateKey;
            _tmpDateKey = _cursor.getString(_cursorIndexOfDateKey);
            final String _tmpMemo;
            _tmpMemo = _cursor.getString(_cursorIndexOfMemo);
            final boolean _tmpAlarmEnabled;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfAlarmEnabled);
            _tmpAlarmEnabled = _tmp != 0;
            final int _tmpAlarmHour;
            _tmpAlarmHour = _cursor.getInt(_cursorIndexOfAlarmHour);
            final int _tmpAlarmMinute;
            _tmpAlarmMinute = _cursor.getInt(_cursorIndexOfAlarmMinute);
            final int _tmpAlarmBeforeMinutes;
            _tmpAlarmBeforeMinutes = _cursor.getInt(_cursorIndexOfAlarmBeforeMinutes);
            final String _tmpAlarmTone;
            _tmpAlarmTone = _cursor.getString(_cursorIndexOfAlarmTone);
            final boolean _tmpAlarmVibrate;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfAlarmVibrate);
            _tmpAlarmVibrate = _tmp_1 != 0;
            _item = new ScheduleEntity(_tmpId,_tmpDateKey,_tmpMemo,_tmpAlarmEnabled,_tmpAlarmHour,_tmpAlarmMinute,_tmpAlarmBeforeMinutes,_tmpAlarmTone,_tmpAlarmVibrate);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<List<ScheduleEntity>> searchAllSchedules(final String keyword) {
    final String _sql = "SELECT * FROM schedules WHERE memo LIKE '%' || ? || '%' ORDER BY dateKey DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, keyword);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"schedules"}, new Callable<List<ScheduleEntity>>() {
      @Override
      @NonNull
      public List<ScheduleEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfDateKey = CursorUtil.getColumnIndexOrThrow(_cursor, "dateKey");
          final int _cursorIndexOfMemo = CursorUtil.getColumnIndexOrThrow(_cursor, "memo");
          final int _cursorIndexOfAlarmEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "alarmEnabled");
          final int _cursorIndexOfAlarmHour = CursorUtil.getColumnIndexOrThrow(_cursor, "alarmHour");
          final int _cursorIndexOfAlarmMinute = CursorUtil.getColumnIndexOrThrow(_cursor, "alarmMinute");
          final int _cursorIndexOfAlarmBeforeMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "alarmBeforeMinutes");
          final int _cursorIndexOfAlarmTone = CursorUtil.getColumnIndexOrThrow(_cursor, "alarmTone");
          final int _cursorIndexOfAlarmVibrate = CursorUtil.getColumnIndexOrThrow(_cursor, "alarmVibrate");
          final List<ScheduleEntity> _result = new ArrayList<ScheduleEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ScheduleEntity _item;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpDateKey;
            _tmpDateKey = _cursor.getString(_cursorIndexOfDateKey);
            final String _tmpMemo;
            _tmpMemo = _cursor.getString(_cursorIndexOfMemo);
            final boolean _tmpAlarmEnabled;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfAlarmEnabled);
            _tmpAlarmEnabled = _tmp != 0;
            final int _tmpAlarmHour;
            _tmpAlarmHour = _cursor.getInt(_cursorIndexOfAlarmHour);
            final int _tmpAlarmMinute;
            _tmpAlarmMinute = _cursor.getInt(_cursorIndexOfAlarmMinute);
            final int _tmpAlarmBeforeMinutes;
            _tmpAlarmBeforeMinutes = _cursor.getInt(_cursorIndexOfAlarmBeforeMinutes);
            final String _tmpAlarmTone;
            _tmpAlarmTone = _cursor.getString(_cursorIndexOfAlarmTone);
            final boolean _tmpAlarmVibrate;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfAlarmVibrate);
            _tmpAlarmVibrate = _tmp_1 != 0;
            _item = new ScheduleEntity(_tmpId,_tmpDateKey,_tmpMemo,_tmpAlarmEnabled,_tmpAlarmHour,_tmpAlarmMinute,_tmpAlarmBeforeMinutes,_tmpAlarmTone,_tmpAlarmVibrate);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<List<ScheduleEntity>> getAllAlarms() {
    final String _sql = "SELECT * FROM schedules WHERE alarmEnabled = 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"schedules"}, new Callable<List<ScheduleEntity>>() {
      @Override
      @NonNull
      public List<ScheduleEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfDateKey = CursorUtil.getColumnIndexOrThrow(_cursor, "dateKey");
          final int _cursorIndexOfMemo = CursorUtil.getColumnIndexOrThrow(_cursor, "memo");
          final int _cursorIndexOfAlarmEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "alarmEnabled");
          final int _cursorIndexOfAlarmHour = CursorUtil.getColumnIndexOrThrow(_cursor, "alarmHour");
          final int _cursorIndexOfAlarmMinute = CursorUtil.getColumnIndexOrThrow(_cursor, "alarmMinute");
          final int _cursorIndexOfAlarmBeforeMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "alarmBeforeMinutes");
          final int _cursorIndexOfAlarmTone = CursorUtil.getColumnIndexOrThrow(_cursor, "alarmTone");
          final int _cursorIndexOfAlarmVibrate = CursorUtil.getColumnIndexOrThrow(_cursor, "alarmVibrate");
          final List<ScheduleEntity> _result = new ArrayList<ScheduleEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ScheduleEntity _item;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpDateKey;
            _tmpDateKey = _cursor.getString(_cursorIndexOfDateKey);
            final String _tmpMemo;
            _tmpMemo = _cursor.getString(_cursorIndexOfMemo);
            final boolean _tmpAlarmEnabled;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfAlarmEnabled);
            _tmpAlarmEnabled = _tmp != 0;
            final int _tmpAlarmHour;
            _tmpAlarmHour = _cursor.getInt(_cursorIndexOfAlarmHour);
            final int _tmpAlarmMinute;
            _tmpAlarmMinute = _cursor.getInt(_cursorIndexOfAlarmMinute);
            final int _tmpAlarmBeforeMinutes;
            _tmpAlarmBeforeMinutes = _cursor.getInt(_cursorIndexOfAlarmBeforeMinutes);
            final String _tmpAlarmTone;
            _tmpAlarmTone = _cursor.getString(_cursorIndexOfAlarmTone);
            final boolean _tmpAlarmVibrate;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfAlarmVibrate);
            _tmpAlarmVibrate = _tmp_1 != 0;
            _item = new ScheduleEntity(_tmpId,_tmpDateKey,_tmpMemo,_tmpAlarmEnabled,_tmpAlarmHour,_tmpAlarmMinute,_tmpAlarmBeforeMinutes,_tmpAlarmTone,_tmpAlarmVibrate);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Object getScheduleById(final String id,
      final Continuation<? super ScheduleEntity> $completion) {
    final String _sql = "SELECT * FROM schedules WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, id);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<ScheduleEntity>() {
      @Override
      @Nullable
      public ScheduleEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfDateKey = CursorUtil.getColumnIndexOrThrow(_cursor, "dateKey");
          final int _cursorIndexOfMemo = CursorUtil.getColumnIndexOrThrow(_cursor, "memo");
          final int _cursorIndexOfAlarmEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "alarmEnabled");
          final int _cursorIndexOfAlarmHour = CursorUtil.getColumnIndexOrThrow(_cursor, "alarmHour");
          final int _cursorIndexOfAlarmMinute = CursorUtil.getColumnIndexOrThrow(_cursor, "alarmMinute");
          final int _cursorIndexOfAlarmBeforeMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "alarmBeforeMinutes");
          final int _cursorIndexOfAlarmTone = CursorUtil.getColumnIndexOrThrow(_cursor, "alarmTone");
          final int _cursorIndexOfAlarmVibrate = CursorUtil.getColumnIndexOrThrow(_cursor, "alarmVibrate");
          final ScheduleEntity _result;
          if (_cursor.moveToFirst()) {
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpDateKey;
            _tmpDateKey = _cursor.getString(_cursorIndexOfDateKey);
            final String _tmpMemo;
            _tmpMemo = _cursor.getString(_cursorIndexOfMemo);
            final boolean _tmpAlarmEnabled;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfAlarmEnabled);
            _tmpAlarmEnabled = _tmp != 0;
            final int _tmpAlarmHour;
            _tmpAlarmHour = _cursor.getInt(_cursorIndexOfAlarmHour);
            final int _tmpAlarmMinute;
            _tmpAlarmMinute = _cursor.getInt(_cursorIndexOfAlarmMinute);
            final int _tmpAlarmBeforeMinutes;
            _tmpAlarmBeforeMinutes = _cursor.getInt(_cursorIndexOfAlarmBeforeMinutes);
            final String _tmpAlarmTone;
            _tmpAlarmTone = _cursor.getString(_cursorIndexOfAlarmTone);
            final boolean _tmpAlarmVibrate;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfAlarmVibrate);
            _tmpAlarmVibrate = _tmp_1 != 0;
            _result = new ScheduleEntity(_tmpId,_tmpDateKey,_tmpMemo,_tmpAlarmEnabled,_tmpAlarmHour,_tmpAlarmMinute,_tmpAlarmBeforeMinutes,_tmpAlarmTone,_tmpAlarmVibrate);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
