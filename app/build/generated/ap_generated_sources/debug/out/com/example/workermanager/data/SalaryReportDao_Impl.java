package com.example.workermanager.data;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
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
public final class SalaryReportDao_Impl implements SalaryReportDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<SalaryReport> __insertionAdapterOfSalaryReport;

  private final SharedSQLiteStatement __preparedStmtOfDeleteByWorker;

  private final SharedSQLiteStatement __preparedStmtOfDeleteById;

  public SalaryReportDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfSalaryReport = new EntityInsertionAdapter<SalaryReport>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `SalaryReport` (`id`,`workerId`,`month`,`year`,`daysPresent`,`daysAbsent`,`dailySalary`,`currency`,`createdAt`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final SalaryReport entity) {
        statement.bindLong(1, entity.id);
        statement.bindLong(2, entity.workerId);
        statement.bindLong(3, entity.month);
        statement.bindLong(4, entity.year);
        statement.bindLong(5, entity.daysPresent);
        statement.bindLong(6, entity.daysAbsent);
        statement.bindDouble(7, entity.dailySalary);
        if (entity.currency == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.currency);
        }
        statement.bindLong(9, entity.createdAt);
      }
    };
    this.__preparedStmtOfDeleteByWorker = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM SalaryReport WHERE workerId = ?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteById = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM SalaryReport WHERE id = ?";
        return _query;
      }
    };
  }

  @Override
  public long insert(final SalaryReport r) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      final long _result = __insertionAdapterOfSalaryReport.insertAndReturnId(r);
      __db.setTransactionSuccessful();
      return _result;
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void deleteByWorker(final int workerId) {
    __db.assertNotSuspendingTransaction();
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteByWorker.acquire();
    int _argIndex = 1;
    _stmt.bindLong(_argIndex, workerId);
    try {
      __db.beginTransaction();
      try {
        _stmt.executeUpdateDelete();
        __db.setTransactionSuccessful();
      } finally {
        __db.endTransaction();
      }
    } finally {
      __preparedStmtOfDeleteByWorker.release(_stmt);
    }
  }

  @Override
  public void deleteById(final int reportId) {
    __db.assertNotSuspendingTransaction();
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteById.acquire();
    int _argIndex = 1;
    _stmt.bindLong(_argIndex, reportId);
    try {
      __db.beginTransaction();
      try {
        _stmt.executeUpdateDelete();
        __db.setTransactionSuccessful();
      } finally {
        __db.endTransaction();
      }
    } finally {
      __preparedStmtOfDeleteById.release(_stmt);
    }
  }

  @Override
  public List<SalaryReport> getAll() {
    final String _sql = "SELECT * FROM SalaryReport ORDER BY createdAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfWorkerId = CursorUtil.getColumnIndexOrThrow(_cursor, "workerId");
      final int _cursorIndexOfMonth = CursorUtil.getColumnIndexOrThrow(_cursor, "month");
      final int _cursorIndexOfYear = CursorUtil.getColumnIndexOrThrow(_cursor, "year");
      final int _cursorIndexOfDaysPresent = CursorUtil.getColumnIndexOrThrow(_cursor, "daysPresent");
      final int _cursorIndexOfDaysAbsent = CursorUtil.getColumnIndexOrThrow(_cursor, "daysAbsent");
      final int _cursorIndexOfDailySalary = CursorUtil.getColumnIndexOrThrow(_cursor, "dailySalary");
      final int _cursorIndexOfCurrency = CursorUtil.getColumnIndexOrThrow(_cursor, "currency");
      final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
      final List<SalaryReport> _result = new ArrayList<SalaryReport>(_cursor.getCount());
      while (_cursor.moveToNext()) {
        final SalaryReport _item;
        final int _tmpWorkerId;
        _tmpWorkerId = _cursor.getInt(_cursorIndexOfWorkerId);
        final int _tmpMonth;
        _tmpMonth = _cursor.getInt(_cursorIndexOfMonth);
        final int _tmpYear;
        _tmpYear = _cursor.getInt(_cursorIndexOfYear);
        final int _tmpDaysPresent;
        _tmpDaysPresent = _cursor.getInt(_cursorIndexOfDaysPresent);
        final int _tmpDaysAbsent;
        _tmpDaysAbsent = _cursor.getInt(_cursorIndexOfDaysAbsent);
        final double _tmpDailySalary;
        _tmpDailySalary = _cursor.getDouble(_cursorIndexOfDailySalary);
        final String _tmpCurrency;
        if (_cursor.isNull(_cursorIndexOfCurrency)) {
          _tmpCurrency = null;
        } else {
          _tmpCurrency = _cursor.getString(_cursorIndexOfCurrency);
        }
        final long _tmpCreatedAt;
        _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
        _item = new SalaryReport(_tmpWorkerId,_tmpMonth,_tmpYear,_tmpDaysPresent,_tmpDaysAbsent,_tmpDailySalary,_tmpCurrency,_tmpCreatedAt);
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
  public List<SalaryReport> getByWorker(final int workerId) {
    final String _sql = "SELECT * FROM SalaryReport WHERE workerId = ? ORDER BY createdAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, workerId);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfWorkerId = CursorUtil.getColumnIndexOrThrow(_cursor, "workerId");
      final int _cursorIndexOfMonth = CursorUtil.getColumnIndexOrThrow(_cursor, "month");
      final int _cursorIndexOfYear = CursorUtil.getColumnIndexOrThrow(_cursor, "year");
      final int _cursorIndexOfDaysPresent = CursorUtil.getColumnIndexOrThrow(_cursor, "daysPresent");
      final int _cursorIndexOfDaysAbsent = CursorUtil.getColumnIndexOrThrow(_cursor, "daysAbsent");
      final int _cursorIndexOfDailySalary = CursorUtil.getColumnIndexOrThrow(_cursor, "dailySalary");
      final int _cursorIndexOfCurrency = CursorUtil.getColumnIndexOrThrow(_cursor, "currency");
      final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
      final List<SalaryReport> _result = new ArrayList<SalaryReport>(_cursor.getCount());
      while (_cursor.moveToNext()) {
        final SalaryReport _item;
        final int _tmpWorkerId;
        _tmpWorkerId = _cursor.getInt(_cursorIndexOfWorkerId);
        final int _tmpMonth;
        _tmpMonth = _cursor.getInt(_cursorIndexOfMonth);
        final int _tmpYear;
        _tmpYear = _cursor.getInt(_cursorIndexOfYear);
        final int _tmpDaysPresent;
        _tmpDaysPresent = _cursor.getInt(_cursorIndexOfDaysPresent);
        final int _tmpDaysAbsent;
        _tmpDaysAbsent = _cursor.getInt(_cursorIndexOfDaysAbsent);
        final double _tmpDailySalary;
        _tmpDailySalary = _cursor.getDouble(_cursorIndexOfDailySalary);
        final String _tmpCurrency;
        if (_cursor.isNull(_cursorIndexOfCurrency)) {
          _tmpCurrency = null;
        } else {
          _tmpCurrency = _cursor.getString(_cursorIndexOfCurrency);
        }
        final long _tmpCreatedAt;
        _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
        _item = new SalaryReport(_tmpWorkerId,_tmpMonth,_tmpYear,_tmpDaysPresent,_tmpDaysAbsent,_tmpDailySalary,_tmpCurrency,_tmpCreatedAt);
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
  public List<SalaryReport> getByMonthYear(final int month, final int year) {
    final String _sql = "SELECT * FROM SalaryReport WHERE month = ? AND year = ? ORDER BY createdAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, month);
    _argIndex = 2;
    _statement.bindLong(_argIndex, year);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfWorkerId = CursorUtil.getColumnIndexOrThrow(_cursor, "workerId");
      final int _cursorIndexOfMonth = CursorUtil.getColumnIndexOrThrow(_cursor, "month");
      final int _cursorIndexOfYear = CursorUtil.getColumnIndexOrThrow(_cursor, "year");
      final int _cursorIndexOfDaysPresent = CursorUtil.getColumnIndexOrThrow(_cursor, "daysPresent");
      final int _cursorIndexOfDaysAbsent = CursorUtil.getColumnIndexOrThrow(_cursor, "daysAbsent");
      final int _cursorIndexOfDailySalary = CursorUtil.getColumnIndexOrThrow(_cursor, "dailySalary");
      final int _cursorIndexOfCurrency = CursorUtil.getColumnIndexOrThrow(_cursor, "currency");
      final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
      final List<SalaryReport> _result = new ArrayList<SalaryReport>(_cursor.getCount());
      while (_cursor.moveToNext()) {
        final SalaryReport _item;
        final int _tmpWorkerId;
        _tmpWorkerId = _cursor.getInt(_cursorIndexOfWorkerId);
        final int _tmpMonth;
        _tmpMonth = _cursor.getInt(_cursorIndexOfMonth);
        final int _tmpYear;
        _tmpYear = _cursor.getInt(_cursorIndexOfYear);
        final int _tmpDaysPresent;
        _tmpDaysPresent = _cursor.getInt(_cursorIndexOfDaysPresent);
        final int _tmpDaysAbsent;
        _tmpDaysAbsent = _cursor.getInt(_cursorIndexOfDaysAbsent);
        final double _tmpDailySalary;
        _tmpDailySalary = _cursor.getDouble(_cursorIndexOfDailySalary);
        final String _tmpCurrency;
        if (_cursor.isNull(_cursorIndexOfCurrency)) {
          _tmpCurrency = null;
        } else {
          _tmpCurrency = _cursor.getString(_cursorIndexOfCurrency);
        }
        final long _tmpCreatedAt;
        _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
        _item = new SalaryReport(_tmpWorkerId,_tmpMonth,_tmpYear,_tmpDaysPresent,_tmpDaysAbsent,_tmpDailySalary,_tmpCurrency,_tmpCreatedAt);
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
  public int countReports(final int workerId, final int month, final int year) {
    final String _sql = "SELECT COUNT(*) FROM SalaryReport WHERE workerId = ? AND month = ? AND year = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 3);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, workerId);
    _argIndex = 2;
    _statement.bindLong(_argIndex, month);
    _argIndex = 3;
    _statement.bindLong(_argIndex, year);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _result;
      if (_cursor.moveToFirst()) {
        _result = _cursor.getInt(0);
      } else {
        _result = 0;
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public List<SalaryReport> getFilteredReports(final int workerId, final int month,
      final int year) {
    final String _sql = "SELECT * FROM SalaryReport WHERE (? = 0 OR workerId = ?) AND (? = 0 OR month = ?) AND year = ? ORDER BY createdAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 5);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, workerId);
    _argIndex = 2;
    _statement.bindLong(_argIndex, workerId);
    _argIndex = 3;
    _statement.bindLong(_argIndex, month);
    _argIndex = 4;
    _statement.bindLong(_argIndex, month);
    _argIndex = 5;
    _statement.bindLong(_argIndex, year);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfWorkerId = CursorUtil.getColumnIndexOrThrow(_cursor, "workerId");
      final int _cursorIndexOfMonth = CursorUtil.getColumnIndexOrThrow(_cursor, "month");
      final int _cursorIndexOfYear = CursorUtil.getColumnIndexOrThrow(_cursor, "year");
      final int _cursorIndexOfDaysPresent = CursorUtil.getColumnIndexOrThrow(_cursor, "daysPresent");
      final int _cursorIndexOfDaysAbsent = CursorUtil.getColumnIndexOrThrow(_cursor, "daysAbsent");
      final int _cursorIndexOfDailySalary = CursorUtil.getColumnIndexOrThrow(_cursor, "dailySalary");
      final int _cursorIndexOfCurrency = CursorUtil.getColumnIndexOrThrow(_cursor, "currency");
      final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
      final List<SalaryReport> _result = new ArrayList<SalaryReport>(_cursor.getCount());
      while (_cursor.moveToNext()) {
        final SalaryReport _item;
        final int _tmpWorkerId;
        _tmpWorkerId = _cursor.getInt(_cursorIndexOfWorkerId);
        final int _tmpMonth;
        _tmpMonth = _cursor.getInt(_cursorIndexOfMonth);
        final int _tmpYear;
        _tmpYear = _cursor.getInt(_cursorIndexOfYear);
        final int _tmpDaysPresent;
        _tmpDaysPresent = _cursor.getInt(_cursorIndexOfDaysPresent);
        final int _tmpDaysAbsent;
        _tmpDaysAbsent = _cursor.getInt(_cursorIndexOfDaysAbsent);
        final double _tmpDailySalary;
        _tmpDailySalary = _cursor.getDouble(_cursorIndexOfDailySalary);
        final String _tmpCurrency;
        if (_cursor.isNull(_cursorIndexOfCurrency)) {
          _tmpCurrency = null;
        } else {
          _tmpCurrency = _cursor.getString(_cursorIndexOfCurrency);
        }
        final long _tmpCreatedAt;
        _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
        _item = new SalaryReport(_tmpWorkerId,_tmpMonth,_tmpYear,_tmpDaysPresent,_tmpDaysAbsent,_tmpDailySalary,_tmpCurrency,_tmpCreatedAt);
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
