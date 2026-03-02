package com.example.workermanager;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.FrameLayout;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.material.navigation.NavigationView;

/**
 * This is a base Activity that other activities can extend (inherit from).
 * Its purpose is to provide a common structure, including a navigation drawer and toolbar,
 * for all the screens that use it.
 * It implements NavigationView.OnNavigationItemSelectedListener, which means it can handle clicks on the navigation menu items.
 */
public class BaseActivity extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener {

    // A variable to hold the main layout that allows the navigation drawer to slide out.
    private DrawerLayout drawerLayout;

    /**
     * This is a special, overridden version of setContentView.
     * It wraps the activity's specific layout inside our base layout (which has the drawer).
     * @param layoutResID The layout resource ID of the activity that is being displayed (e.g., R.layout.activity_dashboard).
     */
    @Override
    public void setContentView(int layoutResID) {
        // 1. Inflate (load) the base layout which contains the drawer and a placeholder for content.
        DrawerLayout fullLayout = (DrawerLayout) getLayoutInflater().inflate(R.layout.activity_base, null);
        // 2. Find the empty placeholder (a FrameLayout) inside the base layout.
        FrameLayout frameLayout = (FrameLayout) fullLayout.findViewById(R.id.content_frame);

        // 3. Inflate the activity's specific layout (e.g., activity_dashboard) and put it inside the placeholder.
        getLayoutInflater().inflate(layoutResID, frameLayout, true);

        // 4. Set the complete view (base layout + activity content) as the screen content.
        super.setContentView(fullLayout);

        // --- Now, set up the toolbar and navigation drawer --- 

        // Find the toolbar in our base layout.
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar_main);
        // Set this toolbar as the main action bar for the activity.
        setSupportActionBar(toolbar);

        // Find the drawer layout.
        drawerLayout = (DrawerLayout) findViewById(R.id.drawer_layout);
        // Create the "hamburger" icon that opens and closes the drawer.
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawerLayout, toolbar, R.string.navigation_drawer_open, R.string.navigation_drawer_close);
        // Connect the toggle icon to the drawer.
        drawerLayout.addDrawerListener(toggle);
        // Sync the state of the icon (it rotates as you open/close the drawer).
        toggle.syncState();

        // Find the navigation view (the actual menu that slides out).
        NavigationView navigationView = (NavigationView) findViewById(R.id.nav_view);
        // Set this class to be the one that handles clicks on the menu items.
        navigationV'iew.setNavigationItemSelectedListener(this);
    }

    /**
     * This method is called whenever a user taps an item in the navigation drawer menu.
     * @param item The menu item that was selected.
     * @return true to display the item as the selected item.
     */
    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        // Get the unique ID of the item that was clicked.
        int id = item.getItemId();

        // Use if/else if to check which item was clicked and start the corresponding activity.
        if (id == R.id.nav_dashboard) {
            startActivity(new Intent(this, DashboardActivity.class));
        } else if (id == R.id.nav_add_worker) {
            startActivity(new Intent(this, AddWorkerActivity.class));
        } else if (id == R.id.nav_workers_list) {
            startActivity(new Intent(this, WorkersListActivity.class));
        } else if (id == R.id.nav_attendance) {
            startActivity(new Intent(this, AttendanceActivity.class));
        } else if (id == R.id.nav_salary_calculator) {
            startActivity(new Intent(this, SalaryCalculatorActivity.class));
        } else if (id == R.id.nav_reports) {
            startActivity(new Intent(this, ReportsActivity.class));
        } else if (id == R.id.nav_settings) {
            startActivity(new Intent(this, SettingsActivity.class));
        }

        // After starting the new activity, close the navigation drawer.
        drawerLayout.closeDrawer(GravityCompat.START);
        return true;
    }

    /**
     * This method is called when the user presses the device's back button.
     */
    @Override
    public void onBackPressed() {
        // First, check if the navigation drawer is currently open.
        if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
            // If it is, just close the drawer.
            drawerLayout.closeDrawer(GravityCompat.START);
        } else {
            // If the drawer is already closed, perform the default back button action (e.g., close the activity).
            super.onBackPressed();
        }
    }
}
