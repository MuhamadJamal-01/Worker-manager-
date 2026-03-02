package com.example.workermanager;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.workermanager.data.Worker;

import java.util.ArrayList;
import java.util.List;

/**
 * This is the Adapter for the RecyclerView in WorkersListActivity.
 * It is responsible for taking a list of Worker objects and displaying them.
 * It also handles the edit and delete actions for each worker.
 */
public class WorkerAdapter extends RecyclerView.Adapter<WorkerAdapter.VH> {

    /**
     * An interface (a contract) that allows this adapter to communicate back to the hosting Activity (WorkersListActivity).
     * This is the proper way to handle item clicks in an adapter.
     */
    public interface Listener {
        /**
         * This method will be called when the edit button on a worker is clicked.
         * @param w The Worker object that should be edited.
         */
        void onEdit(Worker w);
        /**
         * This method will be called when the delete button on a worker is clicked.
         * @param w The Worker object that should be deleted.
         */
        void onDelete(Worker w);
    }

    // A reference to the listener (which will be the WorkersListActivity).
    private final Listener listener;
    // The list that holds the worker data to be displayed.
    private final List<Worker> data = new ArrayList<>();

    /**
     * The constructor for the adapter.
     * @param listener The activity or fragment that will listen for events from this adapter.
     */
    public WorkerAdapter(Listener listener) {
        this.listener = listener;
    }

    /**
     * A public method to update the data in the adapter.
     * @param workers The new list of Worker objects to be displayed.
     */
    public void setData(List<Worker> workers) {
        // First, clear the old data.
        data.clear();
        // If the new list is not null, add all its items to our list.
        if (workers != null) data.addAll(workers);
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
        // Inflate (create) the view for a single row from the item_worker.xml layout file.
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_worker, parent, false);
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
        // Get the Worker object for the current row.
        Worker w = data.get(position);
        // Set the text for the name and salary TextViews.
        h.tvName.setText(w.name);
        h.tvSalary.setText("Daily: " + w.dailySalary);

        // Set a click listener on the edit button.
        // When clicked, it calls the onEdit method on our listener, passing the current Worker object.
        h.btnEdit.setOnClickListener(v -> listener.onEdit(w));
        // Set a click listener on the delete button.
        // When clicked, it calls the onDelete method on our listener, passing the current Worker object.
        h.btnDelete.setOnClickListener(v -> listener.onDelete(w));
    }

    /**
     * Returns the total number of items in the list.
     * @return The size of the data list.
     */
    @Override
    public int getItemCount() {
        return data.size();
    }

    /**
     * The ViewHolder class. It holds references to the views inside a single row's layout.
     * This is a performance optimization, as it avoids calling findViewById() repeatedly.
     */
    static class VH extends RecyclerView.ViewHolder {
        // TextViews to display worker info and to act as buttons.
        TextView tvName, tvSalary, btnEdit, btnDelete;
        VH(@NonNull View itemView) {
            super(itemView);
            // Find the views within the row's layout once and store them.
            tvName = itemView.findViewById(R.id.tvName);
            tvSalary = itemView.findViewById(R.id.tvSub);
            btnEdit = itemView.findViewById(R.id.btnEdit);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }
}
