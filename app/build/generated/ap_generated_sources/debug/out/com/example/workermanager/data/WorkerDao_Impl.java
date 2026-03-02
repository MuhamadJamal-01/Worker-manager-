package com.example.workermanager.data;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class WorkerDao_Impl implements WorkerDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<Worker> __insertionAdapterOfWorker;

  private final EntityDeletionOrUpdateAdapter<Worker> __deletionAdapterOfWorker;

  private final EntityDeletionOrUpdateAdapter<Worker> __updateAdapterOfWorker;

  public WorkerDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfWorker = new EntityInsertionAdapter<Worker>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `Worker` (`id`,`name`,`phone`,`dailySalary`,`jobType`) VALUES (nullif(?, 0),?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement, final Worker entity) {
        statement.bindLong(1, entity.id);
        if (entity.name == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.name);
        }
        if (entity.phone == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.phone);
        }
        statement.bindDouble(4, entity.dailySalary);
        if (entity.jobType == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.jobType);
        }
      }
    };
    this.__deletionAdapterOfWorker = new EntityDeletionOrUpdateAdapter<Worker>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `Worker` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement, final Worker entity) {
        statement.bindLong(1, entity.id);
      }
    };
    this.__updateAdapterOfWorker = new EntityDeletionOrUpdateAdapter<Worker>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `Worker` SET `id` = ?,`name` = ?,`phone` = ?,`dailySalary` = ?,`jobType` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement, final Worker entity) {
        statement.bindLong(1, entity.id);
        if (entity.name == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.name);
        }
        if (entity.phone == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.phone);
        }
        statement.bindDouble(4, entity.dailySalary);
        if (entity.jobType == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.jobType);
        }
        statement.bindLong(6, entity.id);
      }
    };
  }

  @Override
  public long insert(final Worker w) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      final long _result = __insertionAdapterOfWorker.insertAndReturnId(w);
      __db.setTransactionSuccessful();
      return _result;
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void delete(final Worker w) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __deletionAdapterOfWorker.handle(w);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void update(final Worker w) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __updateAdapterOfWorker.handle(w);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public List<Worker> getAll() {
    final String _sql = "SELECT * FROM Worker ORDER BY name";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
      final int _cursorIndexOfPhone = CursorUtil.getColumnIndexOrThrow(_cursor, "phone");
      final int _cursorIndexOfDailySalary = CursorUtil.getColumnIndexOrThrow(_cursor, "dailySalary");
      final int _cursorIndexOfJobType = CursorUtil.getColumnIndexOrThrow(_cursor, "jobType");
      final List<Worker> _result = new ArrayList<Worker>(_cursor.getCount());
      while (_cursor.moveToNext()) {
        final Worker _item;
        final String _tmpName;
        if (_cursor.isNull(_cursorIndexOfName)) {
          _tmpName = null;
        } else {
          _tmpName = _cursor.getString(_cursorIndexOfName);
        }
        final String _tmpPhone;
        if (_cursor.isNull(_cursorIndexOfPhone)) {
          _tmpPhone = null;
        } else {
          _tmpPhone = _cursor.getString(_cursorIndexOfPhone);
        }
        final double _tmpDailySalary;
        _tmpDailySalary = _cursor.getDouble(_cursorIndexOfDailySalary);
        final String _tmpJobType;
        if (_cursor.isNull(_cursorIndexOfJobType)) {
          _tmpJobType = null;
        } else {
          _tmpJobType = _cursor.getString(_cursorIndexOfJobType);
        }
        _item = new Worker(_tmpName,_tmpPhone,_tmpDailySalary,_tmpJobType);
        _item.id = _cursor.getInt(_cursorIndexOfId);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public Worker getById(final int id) {
    final String _sql = "SELECT * FROM Worker WHERE id = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
      final int _cursorIndexOfPhone = CursorUtil.getColumnIndexOrThrow(_cursor, "phone");
      final int _cursorIndexOfDailySalary = CursorUtil.getColumnIndexOrThrow(_cursor, "dailySalary");
      final int _cursorIndexOfJobType = CursorUtil.getColumnIndexOrThrow(_cursor, "jobType");
      final Worker _result;
      if (_cursor.moveToFirst()) {
        final String _tmpName;
        if (_cursor.isNull(_cursorIndexOfName)) {
          _tmpName = null;
        } else {
          _tmpName = _cursor.getString(_cursorIndexOfName);
        }
        final String _tmpPhone;
        if (_cursor.isNull(_cursorIndexOfPhone)) {
          _tmpPhone = null;
        } else {
          _tmpPhone = _cursor.getString(_cursorIndexOfPhone);
        }
        final double _tmpDailySalary;
        _tmpDailySalary = _cursor.getDouble(_cursorIndexOfDailySalary);
        final String _tmpJobType;
        if (_cursor.isNull(_cursorIndexOfJobType)) {
          _tmpJobType = null;
        } else {
          _tmpJobType = _cursor.getString(_cursorIndexOfJobType);
        }
        _result = new Worker(_tmpName,_tmpPhone,_tmpDailySalary,_tmpJobType);
        _result.id = _cursor.getInt(_cursorIndexOfId);
      } else {
        _result = null;
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public List<Worker> search(final String q) {
    final String _sql = "SELECT * FROM Worker WHERE name LIKE '%' || ? || '%' ORDER BY name";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (q == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, q);
    }
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
      final int _cursorIndexOfPhone = CursorUtil.getColumnIndexOrThrow(_cursor, "phone");
      final int _cursorIndexOfDailySalary = CursorUtil.getColumnIndexOrThrow(_cursor, "dailySalary");
      final int _cursorIndexOfJobType = CursorUtil.getColumnIndexOrThrow(_cursor, "jobType");
      final List<Worker> _result = new ArrayList<Worker>(_cursor.getCount());
      while (_cursor.moveToNext()) {
        final Worker _item;
        final String _tmpName;
        if (_cursor.isNull(_cursorIndexOfName)) {
          _tmpName = null;
        } else {
          _tmpName = _cursor.getString(_cursorIndexOfName);
        }
        final String _tmpPhone;
        if (_cursor.isNull(_cursorIndexOfPhone)) {
          _tmpPhone = null;
        } else {
          _tmpPhone = _cursor.getString(_cursorIndexOfPhone);
        }
        final double _tmpDailySalary;
        _tmpDailySalary = _cursor.getDouble(_cursorIndexOfDailySalary);
        final String _tmpJobType;
        if (_cursor.isNull(_cursorIndexOfJobType)) {
          _tmpJobType = null;
        } else {
          _tmpJobType = _cursor.getString(_cursorIndexOfJobType);
        }
        _item = new Worker(_tmpName,_tmpPhone,_tmpDailySalary,_tmpJobType);
        _item.id = _cursor.getInt(_cursorIndexOfId);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
