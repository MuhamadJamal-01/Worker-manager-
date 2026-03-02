package com.example.workermanager;

import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;

import com.example.workermanager.util.Prefs;

/**
 * This Activity is responsible for handling user login.
 * It presents a form for username and password entry and validates the credentials.
 * NOTE: This extends BaseActivity, which gives it a navigation drawer.
 * A real-world login screen would typically extend AppCompatActivity directly to avoid this.
 */
public class LoginActivity extends BaseActivity {

    // UI elements for the username and password input fields.
    private EditText etUser, etPass;

    /**
     * This method is called when the activity is first created.
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Set the layout for this activity from the R.layout.activity_login XML file.
        setContentView(R.layout.activity_login);

        // Link the Java variables to the EditText views in the XML layout.
        etUser = findViewById(R.id.etUsername);
        etPass = findViewById(R.id.etPassword);

        // Find the login button and set a click listener.
        // When the button is clicked, it will call the doLogin() method.
        findViewById(R.id.btnLogin).setOnClickListener(v -> doLogin());
    }

    /**
     * This method contains the logic for validating the user's credentials.
     */
    private void doLogin() {
        // Get the text from the input fields and remove any leading/trailing whitespace.
        String u = etUser.getText().toString().trim();
        String p = etPass.getText().toString().trim();

        // --- Input Validation ---
        // Check if either the username or password field is empty.
        if (u.isEmpty() || p.isEmpty()) {
            // If so, show an error message and stop the login process.
            Toast.makeText(this, "Enter username and password", Toast.LENGTH_SHORT).show();
            return;
        }

        // --- Credential Check ---
        // Check if the entered username and password match the ones saved in SharedPreferences (via the Prefs utility class).
        if (u.equals(Prefs.getUsername(this)) && p.equals(Prefs.getPassword(this))) {
            // If the login is successful:
            // 1. Save the logged-in state to SharedPreferences.
            Prefs.setLoggedIn(this, true);
            // 2. Create an Intent to start the main DashboardActivity.
            startActivity(new Intent(this, DashboardActivity.class));
            // 3. Close the LoginActivity so the user cannot navigate back to it by pressing the back button.
            finish();
        } else {
            // If the login fails, show an error message.
            Toast.makeText(this, "Wrong username or password", Toast.LENGTH_SHORT).show();
        }
    }
}
