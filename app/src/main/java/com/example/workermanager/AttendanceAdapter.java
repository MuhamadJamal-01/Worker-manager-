package com.example.workermanager;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.workermanager.data.Worker;

import java.util.ArrayList;
import java.util.List;

/**
 * Adapter to display a list of workers and their attendance status in a RecyclerView.
 * This adapter is responsible for creating the views for each item, binding the data to those views,
 * and handling user interaction (like checking a box).
 */
public class AttendanceAdapter extends RecyclerView.Adapter<AttendanceAdapter.VH> {

    /**
     * A simple data class to hold the information for a single row in the RecyclerView.
     * It contains the worker object and their attendance status.
     */
    public static class Row {
        public Worker worker;
        public boolean present;

        /**
         * Constructs a new Row.
         * @param worker The worker for this row.
         * @param present The initial attendance status.
         */
        public Row(Worker worker, boolean present) {
            this.worker = worker;
            this.present = present;
        }
    }

    // This list holds the data that the adapter will display.
    private final List<Row> rows = new ArrayList<>();

    /**
     * Updates the data in the adapter and notifies the RecyclerView to refresh itself.
     * @param newRows The new list of rows to display.
     */
    public void setRows(List<Row> newRows) {
        // Clear the old data.
        rows.clear();
        // Add the new data if it's not null.
        if (newRows != null) {
            rows.addAll(newRows);
        }
        // Notify the adapter that the entire dataset has changed, so it should redraw the list.
        notifyDataSetChanged();
    }

    /**
     * Returns the current list of rows from the adapter.
     * This is useful for getting the updated attendance data after the user has interacted with the checkboxes.
     * @return The current list of rows.
     */
    public List<Row> getRows() {
        return rows;
    }

    /**
     * Called by RecyclerView when it needs a new ViewHolder to represent an item.
     * This is only called for the first few items that are visible on the screen.
     * As the user scrolls, RecyclerView reuses these ViewHolders.
     * @param parent The ViewGroup into which the new View will be added after it is bound to an adapter position.
     * @param viewType The view type of the new View.
     * @return A new VH that holds a View for an item.
     */
    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Inflate the XML layout for a single row (item_attendance.xml).
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_attendance, parent, false);
        // Create a new ViewHolder and pass the inflated view to it.
        return new VH(v);
    }

    /**
     * Called by RecyclerView to display the data at the specified position.
     * This method updates the contents of the ViewHolder to reflect the item at the given position.
     * @param h The ViewHolder which should be updated to represent the contents of the item at the given position.
     * @param position The position of the item within the adapter's data set.
     */
    @Override
    public void onBindViewHolder(@NonNull VH h, int position) {
        // Get the data model for this position.
        Row r = rows.get(position);

        // Set the worker's name in the TextView.
        h.tvName.setText(r.worker.name);

        // IMPORTANT: Remove the listener before changing the checked state.
        // This prevents the listener from being triggered accidentally when RecyclerView reuses views.
        h.cbPresent.setOnCheckedChangeListener(null);

        // Set the checkbox state based on the data in the 'Row' object.
        h.cbPresent.setChecked(r.present);

        // Set a new listener to update the data model when the user clicks the checkbox.
        h.cbPresent.setOnCheckedChangeListener((buttonView, isChecked) -> {
            // Update the 'present' status in our data model directly.
            r.present = isChecked;
        });
    }

    /**
     * Returns the total number of items in the data set held by the adapter.
     * @return The total number of items in this adapter.
     */
    @Override
    public int getItemCount() {
        return rows.size();
    }

    /**
     * The ViewHolder class. It holds references to the UI components for a single row.
     * This improves performance by avoiding repeated calls to 'findViewById'.
     */
    static class VH extends RecyclerView.ViewHolder {
        TextView tvName;
        CheckBox cbPresent;

        /**
         * Constructor for the ViewHolder.
         * @param itemView The view for a single row (inflated in onCreateViewHolder).
         */
        VH(@NonNull View itemView) {
            super(itemView);
            // Find the UI elements within the itemView and store references to them.
            tvName = itemView.findViewById(R.id.tvWorkerName);
            cbPresent = itemView.findViewById(R.id.cbPresent);
        }
    }
}
