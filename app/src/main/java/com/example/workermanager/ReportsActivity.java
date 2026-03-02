package com.example.workermanager;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.workermanager.data.AppDatabase;
import com.example.workermanager.data.SalaryReport;
import com.example.workermanager.data.Worker;

import java.text.DateFormatSymbols;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

/**
 * This Activity is responsible for displaying a list of salary reports.
 * It allows the user to filter the reports by worker, month, and year.
 * It also allows the user to delete reports.
 */
public class ReportsActivity extends BaseActivity implements ReportAdapter.Listener {

    // UI elements for the filter dropdowns.
    private Spinner spWorker, spMonth, spYear;
    // The RecyclerView to display the list of reports.
    private RecyclerView rv;
    // The adapter that manages the data for the RecyclerView.
    private ReportAdapter adapter;
    // A list to hold all worker data, used to populate the worker filter spinner.
    private List<Worker> allWorkers;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Set the layout for this activity from the XML file.
        setContentView(R.layout.activity_reports);

        // Link the Java variables to the views in the XML layout.
        spWorker = findViewById(R.id.spWorkerFilter);
        spMonth = findViewById(R.id.spMonthFilter);
        spYear = findViewById(R.id.spYearFilter);
        rv = findViewById(R.id.rvReports);

        // --- RecyclerView Setup ---
        // Set the layout manager, which arranges the items in a vertical list.
        rv.setLayoutManager(new LinearLayoutManager(this));
        // Create a new instance of our custom ReportAdapter. We pass 'this' because this activity handles the delete action.
        adapter = new ReportAdapter(this);
        // Set the adapter for the RecyclerView.
        rv.setAdapter(adapter);

        // Get all workers from the database to be used in the filter.
        allWorkers = AppDatabase.get(this).workerDao().getAll();
        // Call the methods to set up the filter spinners and load the initial report data.
        setupFilters();
        loadReports();

        // Set listeners for each spinner. Whenever an item is selected, the loadReports() method will be called.
        spWorker.setOnItemSelectedListener(SimpleListeners.onItemSelected(() -> loadReports()));
        spMonth.setOnItemSelectedListener(SimpleListeners.onItemSelected(() -> loadReports()));
        spYear.setOnItemSelectedListener(SimpleListeners.onItemSelected(() -> loadReports()));
    }

    /**
     * Populates the filter spinners with the appropriate data.
     */
    private void setupFilters() {
        // --- Worker Spinner ---
        List<String> workerNames = new ArrayList<>();
        workerNames.add("All Workers"); // Add an option to show reports for all workers.
        for (Worker w : allWorkers) workerNames.add(w.name);
        spWorker.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, workerNames));

        // --- Month Spinner ---
        List<String> months = new ArrayList<>();
        months.add("All Months"); // Add an option to show reports for all months.
        String[] m = new DateFormatSymbols().getMonths();
        for (int i = 0; i < 12; i++) months.add((i + 1) + " - " + m[i]);
        spMonth.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, months));

        // --- Year Spinner ---
        // Populate with the current year and the last 2 years.
        int y = Calendar.getInstance().get(Calendar.YEAR);
        List<String> years = new ArrayList<>();
        years.add(String.valueOf(y));
        years.add(String.valueOf(y - 1));
        years.add(String.valueOf(y - 2));
        spYear.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, years));
    }

    /**
     * Loads reports from the database based on the current filter selections and displays them.
     */
    private void loadReports() {
        // Get a reference to the database.
        AppDatabase db = AppDatabase.get(this);

        // Get the selected position from each spinner.
        int workerPos = spWorker.getSelectedItemPosition(); // 0 means "All Workers"
        int monthPos = spMonth.getSelectedItemPosition();   // 0 means "All Months"
        int year = Integer.parseInt((String) spYear.getSelectedItem());

        // Determine the worker ID to filter by. If "All Workers" is selected, use 0.
        int workerId = workerPos == 0 ? 0 : allWorkers.get(workerPos - 1).id;

        // Fetch the filtered reports from the database using the flexible DAO method.
        List<SalaryReport> reports = db.salaryReportDao().getFilteredReports(workerId, monthPos, year);

        // Prepare a list of ReportRow objects for the adapter.
        List<ReportAdapter.ReportRow> rows = new ArrayList<>();
        for (SalaryReport r : reports) {
            // Get the worker's details for each report.
            Worker w = db.workerDao().getById(r.workerId);
            String wName = w != null ? w.name : ("Worker #" + r.workerId);

            // Construct the strings to be displayed in the report row.
            String title = wName + "  (" + r.month + "/" + r.year + ")";
            String subtitle = "Present: " + r.daysPresent + " | Absent: " + r.daysAbsent + " | Daily: " + r.dailySalary;
            String amount = "Total: " + r.getTotalSalary() + " " + r.currency;

            // Add the formatted row data to the list.
            rows.add(new ReportAdapter.ReportRow(r.id, title, subtitle, amount));
        }

        // Submit the final list of rows to the adapter, which will update the UI.
        adapter.submit(rows);
    }

    /**
     * This method is called from the ReportAdapter when the user clicks the delete button on a report.
     * It implements the method required by the ReportAdapter.Listener interface.
     * @param reportId The ID of the report to be deleted.
     */
    @Override
    public void onDelete(int reportId) {
        // Tell the database to delete the report by its ID.
        AppDatabase.get(this).salaryReportDao().deleteById(reportId);
        // Show a confirmation message.
        Toast.makeText(this, "Report deleted", Toast.LENGTH_SHORT).show();
        // Reload the reports to show that the item has been removed.
        loadReports();
    }

    /**
     * A small helper class to reduce boilerplate code for creating OnItemSelectedListeners.
     * It allows using a simple lambda expression for the onItemSelected event.
     */
    static class SimpleListeners {
        interface Run { void run(); }
        static android.widget.AdapterView.OnItemSelectedListener onItemSelected(Run r) {
            return new android.widget.AdapterView.OnItemSelectedListener() {
                @Override public void onItemSelected(android.widget.AdapterView<?> parent, android.view.View view, int position, long id) { r.run(); }
                @Override public void onNothingSelected(android.widget.AdapterView<?> parent) {}
            };
        }
    }
}
