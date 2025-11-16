package com.example.myappibanez;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class SignupActivity extends AppCompatActivity {

    // UI elements from activity_signup.xml
    private EditText editEmail, editPassword, editConfirmPassword;
    private Button btnSignup;
    private TextView textGoToLogin;
    private ProgressBar progressBar;

    // Auth manager instance
    private AuthManager authManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Link to the dedicated signup layout
        setContentView(R.layout.activity_signup);

        // Initialize the singleton AuthManager
        authManager = AuthManager.getInstance(this);

        initViews();
        setListeners();
    }

    private void initViews() {
        // Get references to all necessary views
        editEmail = findViewById(R.id.edit_email);
        editPassword = findViewById(R.id.edit_password);
        editConfirmPassword = findViewById(R.id.edit_confirm_password);
        btnSignup = findViewById(R.id.btn_signup);
        textGoToLogin = findViewById(R.id.text_go_to_login);
        progressBar = findViewById(R.id.progress_bar);
    }

    private void setListeners() {
        // Set up the button click listener
        btnSignup.setOnClickListener(v -> handleSignup());

        // Set up the TextView click listener to navigate back to Login
        textGoToLogin.setOnClickListener(v -> {
            // Simply finish this activity to go back to LoginActivity,
            // assuming LoginActivity is already in the back stack.
            finish();
        });
    }

    /**
     * Handles user input validation and initiates the Firebase signup process.
     */
    private void handleSignup() {
        String email = editEmail.getText().toString().trim();
        String password = editPassword.getText().toString().trim();
        String confirmPassword = editConfirmPassword.getText().toString().trim();

        // 1. Basic Validation
        if (email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
            Toast.makeText(this, "All fields are required.", Toast.LENGTH_SHORT).show();
            return;
        }

        // 2. Password Match Check
        if (!password.equals(confirmPassword)) {
            Toast.makeText(this, "Passwords do not match!", Toast.LENGTH_SHORT).show();
            return;
        }

        // 3. Initiate Signup
        setLoading(true);

        authManager.signUp(email, password, new AuthManager.AuthCallback() {
            @Override
            public void onSuccess(com.google.firebase.auth.AuthResult result) {
                setLoading(false);
                Toast.makeText(SignupActivity.this, "Sign up successful! Welcome, Shinobi!", Toast.LENGTH_SHORT).show();

                // On success, navigate to the main content area (MainActivity)
                Intent intent = new Intent(SignupActivity.this, ContentAdapter.class);
                // Clear the back stack so the user cannot press back to return to auth screens
                intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK | Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(intent);
            }

            @Override
            public void onFailure(String errorMessage) {
                setLoading(false);
                Toast.makeText(SignupActivity.this, "Sign up Error: " + errorMessage, Toast.LENGTH_LONG).show();
            }
        });
    }

    /**
     * Toggles the UI state between loading and active input.
     */
    private void setLoading(boolean isLoading) {
        if (isLoading) {
            progressBar.setVisibility(View.VISIBLE);
            btnSignup.setEnabled(false);
            textGoToLogin.setEnabled(false);
        } else {
            progressBar.setVisibility(View.GONE);
            btnSignup.setEnabled(true);
            textGoToLogin.setEnabled(true);
        }
    }
}