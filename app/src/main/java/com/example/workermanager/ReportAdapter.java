package com.example.workermanager;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

/**
 * This is the Adapter for the RecyclerView in ReportsActivity.
 * It is responsible for taking a list of report data and displaying it as a scrollable list.
 * It also handles the delete action for each report.
 */
public class ReportAdapter extends RecyclerView.Adapter<ReportAdapter.VH> {

    /**
     * An interface (a contract) that allows this adapter to communicate back to the hosting Activity (ReportsActivity).
     * This is the proper way to handle events like clicks in an adapter.
     */
    public interface Listener {
        /**
         * This method will be called when the delete button on a report is clicked.
         * @param reportId The ID of the report to be deleted.
         */
        void onDelete(int reportId);
    }

    /**
     * A simple data class to hold all the information needed to display a single row.
     */
    public static class ReportRow {
        public int id;
        public String title;
        public String subtitle;
        public String amount;

        public ReportRow(int id, String title, String subtitle, String amount) {
            this.id = id;
            this.title = title;
            this.subtitle = subtitle;
            this.amount = amount;
        }
    }

    // A reference to the listener (which will be the ReportsActivity).
    private final Listener listener;
    // The list that holds the data to be displayed.
    private final List<ReportRow> rows = new ArrayList<>();

    /**
     * The constructor for the adapter.
     * @param listener The activity or fragment that will listen for events from this adapter.
     */
    public ReportAdapter(Listener listener) {
        this.listener = listener;
    }

    /**
     * A public method to update the data in the adapter.
     * @param list The new list of ReportRow objects to be displayed.
     */
    public void submit(List<ReportRow> list) {
        // Clear the old data.
        rows.clear();
        // If the new list is not null, add all its items to our list.
        if (list != null) rows.addAll(list);
        // Notify the RecyclerView that the entire data set has changed and it needs to refresh the view.
        notifyDataSetChanged();
    }

    /**
     * Called by RecyclerView when it needs to create a new ViewHolder (a new row view).
     * @return A new VH instance.
     */
    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Inflate (create) the view for a single row from the item_report.xml layout file.
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_report, parent, false);
        // Create and return a new ViewHolder for that view.
        return new VH(v);
    }

    /**
     * Called by RecyclerView to display the data for a specific row.
     * @param h The ViewHolder for the row to be updated.
     * @param position The position of the row in the list.
     */
    @Override
    public void onBindViewHolder(@NonNull VH h, int position) {
        // Get the data for the current row.
        ReportRow r = rows.get(position);
        // Set the text for the title, subtitle, and amount TextViews.
        h.tvTitle.setText(r.title);
        h.tvSubtitle.setText(r.subtitle);
        h.tvAmount.setText(r.amount);
        // Set a click listener on the delete button.
        // When clicked, it calls the onDelete method on our listener, passing the ID of the current report.
        h.btnDelete.setOnClickListener(v -> listener.onDelete(r.id));
    }

    /**
     * Returns the total number of items in the list.
     * @return The size of the rows list.
     */
    @Override
    public int getItemCount() {
        return rows.size();
    }

    /**
     * The ViewHolder class. It holds references to the views inside a single row's layout.
     * This is a performance optimization, as it avoids calling findViewById() repeatedly.
     */
    static class VH extends RecyclerView.ViewHolder {
        TextView tvTitle, tvSubtitle, tvAmount, btnDelete;
        VH(@NonNull View itemView) {
            super(itemView);
            // Find the views within the row's layout once and store them.
            tvTitle = itemView.findViewById(R.id.tvReportTitle);
            tvSubtitle = itemView.findViewById(R.id.tvReportSubtitle);
            tvAmount = itemView.findViewById(R.id.tvReportAmount);
            btnDelete = itemView.findViewById(R.id.btnDeleteReport);
        }
    }
}
