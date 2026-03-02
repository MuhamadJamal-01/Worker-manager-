package com.example.workermanager;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.workermanager.data.AppDatabase;
import com.example.workermanager.data.Attendance;
import com.example.workermanager.data.Worker;
import com.example.workermanager.util.DateUtil;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;

/**
 * This Activity is responsible for taking and saving daily attendance for all workers.
 * It displays a list of workers with checkboxes to mark them as present.
 */
public class AttendanceActivity extends BaseActivity {

    // UI element to display the selected date.
    private TextView tvDate;
    // String to store the currently selected date in "yyyy-MM-dd" format.
    private String selectedDate;
    // The adapter for the RecyclerView that displays the list of workers.
    private AttendanceAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Set the layout for this activity from the XML file.
        setContentView(R.layout.activity_attendance);

        // Link the tvDate variable to the TextView in the XML layout.
        tvDate = findViewById(R.id.tvDate);

        // By default, set the selected date to today.
        selectedDate = DateUtil.todayYmd();
        // Update the TextView to show today's date.
        tvDate.setText(selectedDate);

        // --- RecyclerView Setup ---
        // Find the RecyclerView in the layout.
        RecyclerView rv = findViewById(R.id.rvAttendance);
        // Set the layout manager, which arranges the items in a vertical list.
        rv.setLayoutManager(new LinearLayoutManager(this));

        // Create a new instance of our custom adapter.
        adapter = new AttendanceAdapter();
        // Set the adapter for the RecyclerView.
        rv.setAdapter(adapter);

        // --- Button Listeners ---
        // Set a click listener for the "Pick Date" button, which will call the pickDate() method.
        findViewById(R.id.btnPickDate).setOnClickListener(v -> pickDate());
        // Set a click listener for the "Save" button, which will call the saveAttendance() method.
        findViewById(R.id.btnSaveAttendance).setOnClickListener(v -> saveAttendance());

        // Load the attendance data for the initial (today's) date.
        loadForDate(selectedDate);
    }

    /**
     * Shows a calendar dialog to allow the user to select a different date.
     */
    private void pickDate() {
        // Get a calendar instance to set the dialog's default date to today.
        Calendar cal = Calendar.getInstance();
        // Create a new DatePickerDialog.
        DatePickerDialog dlg = new DatePickerDialog(this, (view, year, month, dayOfMonth) -> {
            // This block of code runs when the user selects a date and clicks "OK".
            // Format the selected date into our standard "yyyy-MM-dd" string format.
            selectedDate = DateUtil.formatYmd(year, month + 1, dayOfMonth); // month is 0-based, so we add 1.
            // Update the TextView to show the newly selected date.
            tvDate.setText(selectedDate);
            // Reload the list of workers and their attendance for the new date.
            loadForDate(selectedDate);
        }, cal.get(Calendar.YEAR), cal.get(Calendar.MONTH), cal.get(Calendar.DAY_OF_MONTH));
        // Show the dialog to the user.
        dlg.show();
    }

    /**
     * Loads the list of all workers and their attendance status for a given date.
     * @param date The date to load data for, in "yyyy-MM-dd" format.
     */
    private void loadForDate(String date) {
        // Get a reference to the app's database.
        AppDatabase db = AppDatabase.get(this);
        // Get a fresh list of all workers.
        List<Worker> workers = db.workerDao().getAll();
        // Get any attendance records that have already been saved for the selected date.
        List<Attendance> existing = db.attendanceDao().getByDate(date);

        // Use a HashMap for an efficient way to check if a worker was present.
        // The key is the worker's ID, and the value is their attendance status (true for present).
        HashMap<Integer, Boolean> map = new HashMap<>();
        // Loop through the existing attendance records...
        for (Attendance a : existing) {
            // ...and put each worker's status into the map.
            map.put(a.workerId, a.present);
        }

        // Create a new list of Row objects for the adapter.
        List<AttendanceAdapter.Row> rows = new ArrayList<>();
        // Loop through the full list of workers.
        for (Worker w : workers) {
            // For each worker, check the map to see if they have an existing attendance record.
            // If they do, use their status. If not, default to false (absent).
            boolean present = map.containsKey(w.id) ? Boolean.TRUE.equals(map.get(w.id)) : false;
            // Add a new Row to the list with the worker and their calculated attendance status.
            rows.add(new AttendanceAdapter.Row(w, present));
        }
        // Pass the completed list of rows to the adapter to be displayed.
        adapter.setRows(rows);
    }

    /**
     * Saves the current state of the attendance checklist to the database.
     * It uses a "delete-then-insert" strategy for simplicity and reliability.
     */
    private void saveAttendance() {
        // Get a reference to the app's database.
        AppDatabase db = AppDatabase.get(this);
        // First, delete all existing attendance records for the selected date.
        db.attendanceDao().deleteByDate(selectedDate);
        // Then, loop through each row currently in the adapter.
        for (AttendanceAdapter.Row r : adapter.getRows()) {
            // For each row, create a new Attendance object with the current status...
            // ...and insert it into the database.
            db.attendanceDao().insert(new Attendance(r.worker.id, selectedDate, r.present));
        }
        // Show a confirmation message to the user.
        Toast.makeText(this, "Attendance saved", Toast.LENGTH_SHORT).show();
    }
}
