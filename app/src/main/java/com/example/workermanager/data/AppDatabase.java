package com.example.workermanager.data;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

/**
 * The main database class for the application.
 * This class is annotated with @Database and lists all the entities (tables) that belong to this database.
 * It provides abstract methods to get the Data Access Objects (DAOs) for each entity.
 * It follows a singleton pattern to ensure that only one instance of the database exists at a time.
 */
@Database(entities = {Worker.class, Attendance.class, SalaryReport.class}, version = 3)
public abstract class AppDatabase extends RoomDatabase {

    // The volatile keyword ensures that multiple threads handle the INSTANCE variable correctly.

    private static volatile AppDatabase INSTANCE;

    /**
     * Abstract method to get the Data Access Object for the Worker entity.
     * @return The WorkerDao.
     */
    public abstract WorkerDao workerDao();

    /**
     * Abstract method to get the Data Access Object for the Attendance entity.
     * @return The AttendanceDao.
     */
    public abstract AttendanceDao attendanceDao();

    /**
     * Abstract method to get the Data Access Object for the SalaryReport entity.
     * @return The SalaryReportDao.
     */
    public abstract SalaryReportDao salaryReportDao();

    /**
     * Gets the singleton instance of the AppDatabase.
     * If the instance doesn't exist, it creates a new one.
     * This method is thread-safe.
     * @param c The context.
     * @return The singleton instance of the AppDatabase.
     */
    public static AppDatabase get(Context c) {
        // Double-checked locking to ensure thread safety.
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                if (INSTANCE == null) {
                    // Create the database instance using Room's database builder.
                    INSTANCE = Room.databaseBuilder(c.getApplicationContext(),
                                    AppDatabase.class, "worker_manager.db")
                            // If a migration is not found, it will recreate the database instead of crashing.
                            .fallbackToDestructiveMigration()
                            // This allows Room to run database queries on the main thread.
                            // Note: This is generally not recommended for production apps as it can block the UI.
                            .allowMainThreadQueries()
                            .build();
                }
            }
        }
        return INSTANCE;
    }
}
