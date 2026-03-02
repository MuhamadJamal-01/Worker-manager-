package com.example.workermanager;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;

import com.example.workermanager.util.Prefs;

/**
 * This is the first screen the user sees when they launch the application.
 * It displays a splash screen for a short period and then navigates to the appropriate next screen.
 * NOTE: This extends BaseActivity, which gives it a navigation drawer.
 * A real-world splash screen would typically extend AppCompatActivity directly to have a clean, simple layout.
 */
public class SplashActivity extends BaseActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Set the layout for this activity from the R.layout.activity_splash XML file.
        setContentView(R.layout.activity_splash);

        // Create a Handler associated with the main UI thread.
        // This is used to schedule a task to run after a delay without blocking the main thread.
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            // This block of code will be executed after the delay (2000 milliseconds).

            // Declare an Intent variable to hold the next screen we want to navigate to.
            Intent next;
            // Check the user's login status using the Prefs utility class.
            if (Prefs.isLoggedIn(this)) {
                // If the user is already logged in, prepare to go to the main DashboardActivity.
                next = new Intent(this, DashboardActivity.class);
            } else {
                // If the user is not logged in, prepare to go to the LoginActivity.
                next = new Intent(this, LoginActivity.class);
            }
            // Start the activity that was decided in the if/else block.
            startActivity(next);
            // Finish the SplashActivity so the user cannot navigate back to it by pressing the back button.
            finish();
        }, 2000); // The delay in milliseconds (2000ms = 2 seconds).
    }
}
