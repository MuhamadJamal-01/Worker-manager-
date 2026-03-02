package com.example.workermanager;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.Toast;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.workermanager.data.AppDatabase;
import com.example.workermanager.data.Worker;

import java.util.List;

/**
 * This Activity is responsible for displaying a list of all workers.
 * It allows the user to search for workers, add new ones, edit existing ones, and delete them.
 * It implements WorkerAdapter.Listener to handle the edit and delete actions from the adapter.
 */
public class WorkersListActivity extends BaseActivity implements WorkerAdapter.Listener {

    // The adapter that manages the data for the RecyclerView.
    private WorkerAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Set the layout for this activity from the XML file.
        setContentView(R.layout.activity_workers_list);

        // Link Java variables to the views in the XML layout.
        EditText etSearch = findViewById(R.id.etSearch);
        RecyclerView rv = findViewById(R.id.rvWorkers);
        // Set the layout manager for the RecyclerView, which arranges items in a vertical list.
        rv.setLayoutManager(new LinearLayoutManager(this));

        // Create a new instance of our custom WorkerAdapter. We pass 'this' because this activity handles the clicks.
        adapter = new WorkerAdapter(this);
        // Set the adapter for the RecyclerView.
        rv.setAdapter(adapter);

        // Set a click listener on the "Add Worker" button to start the AddWorkerActivity.
        findViewById(R.id.btnAddWorker).setOnClickListener(v ->
                startActivity(new Intent(this, AddWorkerActivity.class)));

        // Add a TextWatcher to the search box to listen for user input.
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {}
            // This method is called after the text has changed.
            @Override public void afterTextChanged(Editable s) {
                // Call the load method with the new search query. This makes the list update in real-time as the user types.
                load(s.toString().trim());
            }
        });

        // Perform an initial load with an empty query to show all workers when the screen first opens.
        load("");
    }

    /**
     * This is an Android lifecycle method. It's called every time the activity comes into the foreground.
     */
    @Override
    protected void onResume() {
        super.onResume();
        // Reload the list every time the screen is shown.
        // This is important because it ensures the list is up-to-date if a worker was added or edited on another screen.
        load(((EditText) findViewById(R.id.etSearch)).getText().toString().trim());
    }

    /**
     * Loads worker data from the database based on a search query and updates the adapter.
     * @param q The search query string. If empty, all workers are loaded.
     */
    private void load(String q) {
        // Declare a list to hold the workers.
        List<Worker> list;
        // Check if the search query is null or empty.
        if (q == null || q.isEmpty()) {
            // If it is, get all workers from the database.
            list = AppDatabase.get(this).workerDao().getAll();
        } else {
            // If there is a search query, call the search method in the DAO.
            list = AppDatabase.get(this).workerDao().search(q);
        }
        // Pass the final list (either all workers or search results) to the adapter to update the UI.
        adapter.setData(list);
    }

    /**
     * This method is called from the WorkerAdapter when the user clicks the edit button on a worker.
     * It implements the onEdit method from the WorkerAdapter.Listener interface.
     * @param w The Worker object that the user wants to edit.
     */
    @Override
    public void onEdit(Worker w) {
        // Create an Intent to start the AddWorkerActivity.
        Intent i = new Intent(this, AddWorkerActivity.class);
        // Pass the worker's ID to the AddWorkerActivity. This is how it knows it's in "Edit Mode".
        i.putExtra(AddWorkerActivity.EXTRA_WORKER_ID, w.id);
        // Start the activity.
        startActivity(i);
    }

    /**
     * This method is called from the WorkerAdapter when the user clicks the delete button on a worker.
     * It implements the onDelete method from the WorkerAdapter.Listener interface.
     * @param w The Worker object that the user wants to delete.
     */
    @Override
    public void onDelete(Worker w) {
        // Tell the database to delete the worker.
        AppDatabase.get(this).workerDao().delete(w);
        // Also, delete any salary reports associated with this worker to maintain data consistency.
        AppDatabase.get(this).salaryReportDao().deleteByWorker(w.id);
        // Show a confirmation message.
        Toast.makeText(this, "Worker and associated reports deleted", Toast.LENGTH_SHORT).show();
        // Reload the list to show that the worker has been removed.
        load(((EditText) findViewById(R.id.etSearch)).getText().toString().trim());
    }
}
