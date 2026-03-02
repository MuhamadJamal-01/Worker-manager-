package com.example.workermanager;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatDelegate;

import com.example.workermanager.util.Prefs;

/**
 * This Activity is responsible for managing the application's settings.
 * It allows the user to change the currency, toggle dark mode, change their password, and log out.
 */
public class SettingsActivity extends BaseActivity {

    // UI elements for the settings controls.
    private Spinner spCurrency;
    private Switch swDark;
    private EditText etNewPass;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Set the layout for this activity from the R.layout.activity_settings XML file.
        setContentView(R.layout.activity_settings);

        // Link the Java variables to the views in the XML layout.
        spCurrency = findViewById(R.id.spCurrency);
        swDark = findViewById(R.id.swDark);
        etNewPass = findViewById(R.id.etNewPassword);

        // --- Currency Spinner Setup ---
        // Define the currency options that will be displayed in the spinner.
        String[] curr = new String[]{"IQD", "USD"};
        // Create an ArrayAdapter to display the currency options.
        spCurrency.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, curr));
        // Set the spinner's initial selection based on the currency saved in SharedPreferences (via Prefs class).
        spCurrency.setSelection(Prefs.getCurrency(this).equals("USD") ? 1 : 0);

        // --- Dark Mode Switch Setup ---
        // Set the switch's initial state (on/off) based on the value saved in Prefs.
        swDark.setChecked(Prefs.isDark(this));
        // Set a listener that triggers when the user flips the switch.
        swDark.setOnCheckedChangeListener((buttonView, isChecked) -> {
            // 1. Save the new dark mode preference to SharedPreferences.
            Prefs.setDark(this, isChecked);
            // 2. Apply the theme change immediately to the entire app.
            AppCompatDelegate.setDefaultNightMode(isChecked ? AppCompatDelegate.MODE_NIGHT_YES : AppCompatDelegate.MODE_NIGHT_NO);
            // 3. Recreate the activity to apply the theme change visually without a full app restart.
            recreate();
        });

        // --- Button Listeners ---
        // Set a listener on the "Save" button to call the saveSettings() method.
        findViewById(R.id.btnSavePassword).setOnClickListener(v -> saveSettings());
        // Set a listener on the "Logout" button to call the logout() method.
        findViewById(R.id.btnLogout).setOnClickListener(v -> logout());
    }

    /**
     * This method is called when the "Save" button is clicked.
     * It saves the selected currency and the new password (if entered).
     */
    private void saveSettings() {
        // Get the currency currently selected in the spinner.
        String selected = (String) spCurrency.getSelectedItem();
        // Save the selected currency to SharedPreferences.
        Prefs.setCurrency(this, selected);

        // Get the new password from the EditText.
        String newPass = etNewPass.getText().toString().trim();
        // Check if the user has actually entered a new password.
        if (!newPass.isEmpty()) {
            // Validate that the password is at least 4 characters long.
            if (newPass.length() < 4) {
                Toast.makeText(this, "Password must be at least 4 characters", Toast.LENGTH_SHORT).show();
                return; // Stop the method if validation fails.
            }
            // Save the new password to SharedPreferences.
            Prefs.changePassword(this, newPass);
            // Clear the EditText for security and good user experience.
            etNewPass.setText("");
        }

        // Show a confirmation message that the settings were saved.
        Toast.makeText(this, "Settings saved", Toast.LENGTH_SHORT).show();
    }

    /**
     * This method is called when the "Logout" button is clicked.
     * It clears the user's session and navigates back to the LoginActivity.
     */
    private void logout() {
        // Set the logged-in status in SharedPreferences to false.
        Prefs.setLoggedIn(this, false);
        // Create an Intent to go back to the LoginActivity.
        Intent i = new Intent(this, LoginActivity.class);
        // Add special flags to the Intent. This clears the entire stack of open activities (the "back history").
        // This is crucial to prevent the user from pressing the back button to get back into the app after logging out.
        i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        // Start the LoginActivity.
        startActivity(i);
        // Finish the current SettingsActivity.
        finish();
    }
}
