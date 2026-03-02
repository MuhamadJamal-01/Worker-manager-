package com.example.workermanager;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.example.workermanager.data.AppDatabase;
import com.example.workermanager.data.SalaryReport;
import com.example.workermanager.data.Worker;
import com.example.workermanager.util.DateUtil;
import com.example.workermanager.util.Prefs;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

/**
 * This Activity is responsible for calculating a worker's salary for a specific month
 * and optionally saving the result as a permanent report.
 */
public class SalaryCalculatorActivity extends BaseActivity {

    // UI elements: Spinners for selection and TextViews for displaying results.
    private Spinner spWorker, spMonth;
    private TextView tvPresent, tvAbsent, tvDaily, tvTotal;

    // A list to hold the worker data fetched from the database.
    private List<Worker> workers = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Set the layout for this activity from the XML file.
        setContentView(R.layout.activity_salary_calculator);

        // Link the Java variables to the views in the XML layout.
        spWorker = findViewById(R.id.spWorker);
        spMonth = findViewById(R.id.spMonth);
        tvPresent = findViewById(R.id.tvDaysPresent);
        tvAbsent = findViewById(R.id.tvDaysAbsent);
        tvDaily = findViewById(R.id.tvDailySalary);
        tvTotal = findViewById(R.id.tvTotalSalary);

        // Load the worker and month data into the spinners.
        loadWorkers();
        setupMonths();

        // Find the two main action buttons.
        Button btnCalc = findViewById(R.id.btnCalculate);
        Button btnSave = findViewById(R.id.btnSaveReport);

        // Set listeners for the buttons. Both call the same 'calculate' method,
        // but pass a different boolean to indicate whether to save the report or not.
        btnCalc.setOnClickListener(v -> calculate(false)); // false = just calculate, don't save.
        btnSave.setOnClickListener(v -> calculate(true));  // true = calculate AND save.
    }

    /**
     * Fetches all workers from the database and populates the worker spinner.
     */
    private void loadWorkers() {
        // Get all workers from the database.
        workers = AppDatabase.get(this).workerDao().getAll();
        // Create a list of just their names for display in the spinner.
        List<String> names = new ArrayList<>();
        for (Worker w : workers) names.add(w.name);

        // Create an ArrayAdapter to display the names in the spinner.
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, names);
        spWorker.setAdapter(adapter);

        // Show a message if there are no workers to calculate salary for.
        if (workers.isEmpty()) {
            Toast.makeText(this, "Add workers first", Toast.LENGTH_SHORT).show();
        }
    }

    /**
     * Populates the month spinner with the names of the months and sets the current month as default.
     */
    private void setupMonths() {
        // Create an array of month names.
        String[] months = {"January","February","March","April","May","June","July","August","September","October","November","December"};
        // Create an ArrayAdapter to display the months in the spinner.
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, months);
        spMonth.setAdapter(adapter);

        // Get the current month (0 for January, 1 for February, etc.).
        int currentMonth = Calendar.getInstance().get(Calendar.MONTH); // 0..11
        // Set the spinner's default selection to the current month.
        spMonth.setSelection(currentMonth);
    }

    /**
     * The main logic method. It calculates the salary and can optionally save it as a report.
     * @param saveReport A boolean flag. If true, the result is saved to the database. If false, it's just displayed.
     */
    private void calculate(boolean saveReport) {
        // Stop if there are no workers in the database.
        if (workers.isEmpty()) {
            Toast.makeText(this, "No workers", Toast.LENGTH_SHORT).show();
            return;
        }

        // Get the index of the selected worker from the spinner.
        int wIndex = spWorker.getSelectedItemPosition();
        // Get the selected month (1 for January, 12 for December).
        int month1to12 = spMonth.getSelectedItemPosition() + 1;
        // Get the current year.
        int year = Calendar.getInstance().get(Calendar.YEAR);

        // Get the full Worker object for the selected worker.
        Worker w = workers.get(wIndex);

        // Get the start and end dates for the selected month and year using our utility class.
        String start = DateUtil.monthStart(year, month1to12);
        String end = DateUtil.monthEnd(year, month1to12);

        // Query the database to count the present and absent days for the worker within that date range.
        int present = AppDatabase.get(this).attendanceDao().countPresent(w.id, start, end);
        int absent = AppDatabase.get(this).attendanceDao().countAbsent(w.id, start, end);

        // Calculate the total salary.
        double total = present * w.dailySalary;

        // Update the TextViews on the screen to show the results of the calculation.
        tvPresent.setText(String.valueOf(present));
        tvAbsent.setText(String.valueOf(absent));
        tvDaily.setText(String.valueOf(w.dailySalary));
        tvTotal.setText(total + " " + Prefs.getCurrency(this));

        // --- This block only runs if the "Save Report" button was clicked ---
        if (saveReport) {
            // First, check if a report for this worker, month, and year already exists to prevent duplicates.
            if (AppDatabase.get(this).salaryReportDao().countReports(w.id, month1to12, year) > 0) {
                Toast.makeText(this, "Report already exists for this worker, month, and year", Toast.LENGTH_SHORT).show();
                return; // Stop the method if a report already exists.
            }
            // Create a new SalaryReport object with all the calculated data.
            SalaryReport r = new SalaryReport(
                    w.id,
                    month1to12,
                    year,
                    present,
                    absent,
                    w.dailySalary,
                    total,
                    Prefs.getCurrency(this),
                    System.currentTimeMillis() // Use the current time as the creation timestamp.
            );
            // Insert the new report object into the database.
            AppDatabase.get(this).salaryReportDao().insert(r);
            // Show a confirmation message to the user.
            Toast.makeText(this, "Report saved", Toast.LENGTH_SHORT).show();
        }
    }
}
