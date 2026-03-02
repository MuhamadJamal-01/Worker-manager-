package com.example.workermanager;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.annotation.Nullable;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/**
 * This is the main dashboard or home screen of the application.
 * It provides a grid of cards that act as shortcuts to the other main features of the app.
 * It extends BaseActivity, so it automatically gets the navigation drawer and toolbar.
 */
public class DashboardActivity extends BaseActivity {

    /**
     * This method is called when the activity is first created.
     * @param savedInstanceState If the activity is being re-initialized after previously being shut down,
     *                           this Bundle contains the data it most recently supplied in onSaveInstanceState(Bundle).
     *                           Otherwise it is null.
     */
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        // Always call the superclass's method first.
        super.onCreate(savedInstanceState);
        // Set the layout for this activity from the R.layout.activity_dashboard XML file.
        // Because this extends BaseActivity, this layout will be placed inside the base layout's content frame.
        setContentView(R.layout.activity_dashboard);

        // Find the TextView that will display the date.
        TextView tvDate = findViewById(R.id.tvDate);
        // Create a date format (e.g., "📅 Tuesday, 28 May 2024") and set the current date as the text.
        tvDate.setText(new SimpleDateFormat("\ud83d\udcc5 EEEE, dd MMMM yyyy", Locale.getDefault()).format(new Date()));

        // --- Set up click listeners for all the shortcut cards --- //

        // Find the "Add Worker" card and set a listener. When clicked, it opens AddWorkerActivity.
        findViewById(R.id.cardAddWorker).setOnClickListener(v ->
                startActivity(new Intent(this, AddWorkerActivity.class)));

        // Find the "Attendance" card and set a listener. When clicked, it opens AttendanceActivity.
        findViewById(R.id.cardAttendance).setOnClickListener(v ->
                startActivity(new Intent(this, AttendanceActivity.class)));

        // Find the "Salary Calculator" card and set a listener. When clicked, it opens SalaryCalculatorActivity.
        findViewById(R.id.cardSalary).setOnClickListener(v ->
                startActivity(new Intent(this, SalaryCalculatorActivity.class)));

        // Find the "Workers List" card and set a listener. When clicked, it opens WorkersListActivity.
        findViewById(R.id.cardWorkersList).setOnClickListener(v ->
                startActivity(new Intent(this, WorkersListActivity.class)));

        // Find the "Reports" card and set a listener. When clicked, it opens ReportsActivity.
        findViewById(R.id.cardReports).setOnClickListener(v ->
                startActivity(new Intent(this, ReportsActivity.class)));

        // Find the "Settings" card and set a listener. When clicked, it opens SettingsActivity.
        findViewById(R.id.cardSettings).setOnClickListener(v ->
                startActivity(new Intent(this, SettingsActivity.class)));
    }
}
