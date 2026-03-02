package com.example.workermanager.data;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

/**
 * Data Access Object (DAO) for the SalaryReport entity.
 * This interface defines the database interactions for the SalaryReport table.
 */
@Dao
public interface SalaryReportDao {
    /**
     * Inserts a new salary report into the database.
     * @param r The salary report to insert.
     * @return The row ID of the newly inserted report.
     */
    @Insert long insert(SalaryReport r);

    /**
     * Selects all salary reports from the database, ordered by creation date (newest first).
     * @return A list of all salary reports.
     */
    @Query("SELECT * FROM SalaryReport ORDER BY createdAt DESC")
    List<SalaryReport> getAll();

    /**
     * Selects all salary reports for a specific worker, ordered by creation date (newest first).
     * @param workerId The ID of the worker.
     * @return A list of salary reports for the specified worker.
     */
    @Query("SELECT * FROM SalaryReport WHERE workerId = :workerId ORDER BY createdAt DESC")
    List<SalaryReport> getByWorker(int workerId);

    /**
     * Selects all salary reports for a specific month and year, ordered by creation date (newest first).
     * @param month The month to query.
     * @param year The year to query.
     * @return A list of salary reports for the specified month and year.
     */
    @Query("SELECT * FROM SalaryReport WHERE month = :month AND year = :year ORDER BY createdAt DESC")
    List<SalaryReport> getByMonthYear(int month, int year);

    /**
     * Deletes all salary reports for a specific worker.
     * @param workerId The ID of the worker whose reports should be deleted.
     */
    @Query("DELETE FROM SalaryReport WHERE workerId = :workerId")
    void deleteByWorker(int workerId);

    /**
     * Deletes a single salary report by its ID.
     * @param reportId The ID of the report to delete.
     */
    @Query("DELETE FROM SalaryReport WHERE id = :reportId")
    void deleteById(int reportId);

    /**
     * Counts the number of existing salary reports for a specific worker for a given month and year.
     * This can be used to prevent creating duplicate reports.
     * @param workerId The ID of the worker.
     * @param month The month.
     * @param year The year.
     * @return The number of reports that match the criteria.
     */
    @Query("SELECT COUNT(*) FROM SalaryReport WHERE workerId = :workerId AND month = :month AND year = :year")
    int countReports(int workerId, int month, int year);

    /**
     * Selects salary reports based on a set of filters.
     * This is a flexible query used by the ReportsActivity screen.
     * If workerId is 0, it matches all workers.
     * If month is 0, it matches all months.
     * @param workerId The ID of the worker to filter by, or 0 for all workers.
     * @param month The month to filter by, or 0 for all months.
     * @param year The year to filter by.
     * @return A list of salary reports that match the filters.
     */
    @Query("SELECT * FROM SalaryReport WHERE " +
           "(:workerId = 0 OR workerId = :workerId) AND " +
           "(:month = 0 OR month = :month) AND " +
           "year = :year " +
           "ORDER BY createdAt DESC")
    List<SalaryReport> getFilteredReports(int workerId, int month, int year);
}
