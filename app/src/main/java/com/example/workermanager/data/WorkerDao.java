package com.example.workermanager.data;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

/**
 * Data Access Object (DAO) for the Worker entity.
 * This interface defines the database interactions (queries, inserts, updates, deletes)
 * for the Worker table. Room will generate the implementation for these methods.
 */
@Dao
public interface WorkerDao {
    /**
     * Inserts a new worker into the database.
     * @param w The worker to insert.
     * @return The row ID of the newly inserted worker.
     */
    @Insert long insert(Worker w);

    /**
     * Updates an existing worker in the database.
     * @param w The worker to update.
     */
    @Update void update(Worker w);

    /**
     * Deletes a worker from the database.
     * @param w The worker to delete.
     */
    @Delete void delete(Worker w);

    /**
     * Selects all workers from the database, ordered by name.
     * @return A list of all workers.
     */
    @Query("SELECT * FROM Worker ORDER BY name")
    List<Worker> getAll();

    /**
     * Selects a single worker by their ID.
     * @param id The ID of the worker to find.
     * @return The worker with the specified ID, or null if not found.
     */
    @Query("SELECT * FROM Worker WHERE id = :id LIMIT 1")
    Worker getById(int id);

    /**
     * Searches for workers whose name matches the given query.
     * @param q The search query string.
     * @return A list of workers that match the search query.
     */
    @Query("SELECT * FROM Worker WHERE name LIKE '%' || :q || '%' ORDER BY name")
    List<Worker> search(String q);
}
