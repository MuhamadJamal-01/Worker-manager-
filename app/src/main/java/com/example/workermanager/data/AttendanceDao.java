package com.example.workermanager.data;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

/**
 * Data Access Object (DAO) for the Attendance entity.
 * This interface defines the database interactions for the Attendance table.
 */
@Dao
public interface AttendanceDao {

    /**
     * Inserts a new attendance record into the database.
     * @param a The attendance record to insert.
     */
    @Insert
    void insert(Attendance a);

    /**
     * Deletes all attendance records for a specific date.
     * @param date The date for which to delete records, in "yyyy-MM-dd" format.
     */
    @Query("DELETE FROM Attendance WHERE date = :date")
    void deleteByDate(String date);

    /**
     * Selects all attendance records for a specific date.
     * @param date The date to query, in "yyyy-MM-dd" format.
     * @return A list of attendance records for the given date.
     */
    @Query("SELECT * FROM Attendance WHERE date = :date")
    List<Attendance> getByDate(String date);

    /**
     * Counts the number of days a worker was present within a given date range.
     * @param workerId The ID of the worker.
     * @param start The start date of the range (inclusive).
     * @param end The end date of the range (inclusive).
     * @return The number of days the worker was present.
     */
    @Query("SELECT COUNT(*) FROM Attendance WHERE workerId = :workerId AND present = 1 AND date >= :start AND date <= :end")
    int countPresent(int workerId, String start, String end);

    /**
     * Counts the number of days a worker was absent within a given date range.
     * @param workerId The ID of the worker.
     * @param start The start date of the range (inclusive).
     * @param end The end date of the range (inclusive).
     * @return The number of days the worker was absent.
     */
    @Query("SELECT COUNT(*) FROM Attendance WHERE workerId = :workerId AND present = 0 AND date >= :start AND date <= :end")
    int countAbsent(int workerId, String start, String end);
}
