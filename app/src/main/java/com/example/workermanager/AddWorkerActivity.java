package com.example.workermanager;

import android.os.Bundle;
import android.util.Log;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.example.workermanager.data.AppDatabase;
import com.example.workermanager.data.Worker;

/**
 * This Activity is responsible for both adding a new worker and editing an existing one.
 * It displays a form for the worker's details and determines its mode (Add vs. Edit) based on an incoming Intent extra.
 */
public class AddWorkerActivity extends BaseActivity {

    // A public constant used as a key when passing the worker's ID via an Intent.
    public static final String EXTRA_WORKER_ID = "worker_id";
    // A tag for logging, to easily filter messages in Logcat for debugging this specific activity.
    private static final String TAG = "AddWorkerActivity";

    // UI elements for the input fields.
    private EditText etName, etPhone, etDaily, etJob;
    // Variable to store the ID of the worker being edited. It's 0 if we are in "Add Mode".
    private int workerId = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Set the layout for this activity from the R.layout.activity_add_worker XML file.
        setContentView(R.layout.activity_add_worker);

        // Link the Java variables to the views in the XML layout.
        TextView tvTitle = findViewById(R.id.tvHeader);
        etName = findViewById(R.id.etName);
        etPhone = findViewById(R.id.etPhone);
        etDaily = findViewById(R.id.etDailySalary);
        etJob = findViewById(R.id.etJobType);

        // --- This is the key logic to determine if we are in ADD or EDIT mode. ---
        // Get the worker ID passed from the previous activity. If no ID is passed, it defaults to 0.
        workerId = getIntent().getIntExtra(EXTRA_WORKER_ID, 0);
        // Log the workerId for debugging purposes.
        Log.d(TAG, "workerId: " + workerId);

        // If workerId is not 0, it means we are in "Edit Mode".
        if (workerId != 0) {
            // Set the screen title to "Edit Worker".
            tvTitle.setText("Edit Worker");
            // Fetch the worker's data from the database using the ID.
            Worker w = AppDatabase.get(this).workerDao().getById(workerId);
            // Make sure the worker was actually found in the database.
            if (w != null) {
                // Log the details for debugging.
                Log.d(TAG, "Worker details: " + w.name + ", " + w.phone + ", " + w.dailySalary + ", " + w.jobType);
                // Populate the input fields with the worker's existing data.
                etName.setText(w.name == null ? "" : w.name);
                etPhone.setText(w.phone == null ? "" : w.phone);
                etDaily.setText(String.valueOf(w.dailySalary));
                etJob.setText(w.jobType == null ? "" : w.jobType);
            } else {
                // Log an error if no worker was found with the given ID. The screen will appear empty.
                Log.e(TAG, "Worker not found with id: " + workerId);
            }
        } else {
            // If workerId is 0, we are in "Add Mode".
            tvTitle.setText("Add Worker");
        }

        // Set a click listener on the "Save" button. When clicked, it will call the saveWorker() method.
        findViewById(R.id.btnSave).setOnClickListener(v -> saveWorker());
    }

    /**
     * This method is called when the "Save" button is clicked.
     * It validates the user's input, and then either inserts a new worker or updates an existing one.
     */
    private void saveWorker() {
        // Get the text from the input fields and remove leading/trailing whitespace.
        String name = etName.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();
        String job = etJob.getText().toString().trim();

        // --- Input Validation --- 
        // Check if the name field is empty.
        if (name.isEmpty()) {
            // If it is, show a short message (a Toast) to the user and stop the method.
            Toast.makeText(this, "Enter worker name", Toast.LENGTH_SHORT).show();
            return;
        }

        double daily;
        try {
            // Try to convert the daily salary text into a number (a double).
            daily = Double.parseDouble(etDaily.getText().toString().trim());
        } catch (Exception e) {
            // If it fails (e.g., the field is empty or contains non-numeric text), show an error and stop.
            Toast.makeText(this, "Enter daily salary", Toast.LENGTH_SHORT).show();
            return;
        }

        // --- Save to Database --- 
        // If we are in "Add Mode" (workerId is still 0).
        if (workerId == 0) {
            // Create a new Worker object and insert it into the database.
            AppDatabase.get(this).workerDao().insert(new Worker(name, phone, daily, job));
            // Show a confirmation message.
            Toast.makeText(this, "Worker saved", Toast.LENGTH_SHORT).show();
        } else {
            // If we are in "Edit Mode".
            // First, get the existing worker from the database to make sure it still exists.
            Worker w = AppDatabase.get(this).workerDao().getById(workerId);
            // If the worker exists...
            if (w != null) {
                // Update the worker object's properties with the new values from the form.
                w.name = name;
                w.phone = phone;
                w.dailySalary = daily;
                w.jobType = job;
                // Save the updated worker object to the database.
                AppDatabase.get(this).workerDao().update(w);
                // Show a confirmation message.
                Toast.makeText(this, "Worker updated", Toast.LENGTH_SHORT).show();
            } else {
                // Log an error if the worker to be updated couldn't be found.
                Log.e(TAG, "Worker not found with id: " + workerId + ", cannot update");
            }
        }

        // Close this activity and go back to the previous screen.
        finish();
    }
}
