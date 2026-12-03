package com.example.smartserve;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.smartserve.model.SessionManager;

public class LoginActivity extends AppCompatActivity {

    private TextView tvAuthTitle, tvAuthSubtitle, tvSwitchPrompt, tvSwitchAction;
    private LinearLayout layoutNameField;
    private EditText etFullName, etEmail, etPassword;
    private Spinner spRole;
    private CheckBox cbRememberMe, cbTerms;
    private Button btnContinue;

    private boolean isSignUpMode = false;
    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        sessionManager = new SessionManager(this);

        tvAuthTitle = findViewById(R.id.tvAuthTitle);
        tvAuthSubtitle = findViewById(R.id.tvAuthSubtitle);
        tvSwitchPrompt = findViewById(R.id.tvSwitchPrompt);
        tvSwitchAction = findViewById(R.id.tvSwitchAction);

        layoutNameField = findViewById(R.id.layoutNameField);
        etFullName = findViewById(R.id.etFullName);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        spRole = findViewById(R.id.spRole);

        cbRememberMe = findViewById(R.id.cbRememberMe);
        cbTerms = findViewById(R.id.cbTerms);
        btnContinue = findViewById(R.id.btnContinue);

        String[] roles = {"Customer", "Government Provider", "Private Provider", "Admin"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_item, roles);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spRole.setAdapter(adapter);

        tvSwitchAction.setOnClickListener(v -> toggleMode(!isSignUpMode));
        btnContinue.setOnClickListener(v -> handleContinue());
    }

    private void toggleMode(boolean signUp) {
        isSignUpMode = signUp;

        if (isSignUpMode) {
            tvAuthTitle.setText("Create Your\nNew Account");
            tvAuthSubtitle.setText("Join SmartServe for fast service bookings.");
            layoutNameField.setVisibility(View.VISIBLE);
            cbRememberMe.setVisibility(View.GONE);
            cbTerms.setVisibility(View.VISIBLE);
            tvSwitchPrompt.setText("Already have an account? ");
            tvSwitchAction.setText("Sign in");
        } else {
            tvAuthTitle.setText("Welcome Back!");
            tvAuthSubtitle.setText("Sign in or create an account to continue.");
            layoutNameField.setVisibility(View.GONE);
            cbRememberMe.setVisibility(View.VISIBLE);
            cbTerms.setVisibility(View.GONE);
            tvSwitchPrompt.setText("Don't have an account? ");
            tvSwitchAction.setText("Create Account");
        }
    }

    private void handleContinue() {
        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();
        String role = spRole.getSelectedItem().toString();

        String name;
        if (isSignUpMode) {
            name = etFullName.getText().toString().trim();
            if (TextUtils.isEmpty(name)) {
                etFullName.setError("Enter your name");
                etFullName.requestFocus();
                return;
            }
        } else {
            String typedName = etFullName.getText().toString().trim();
            String savedName = sessionManager.getUserName();
            if (!TextUtils.isEmpty(typedName)) {
                name = typedName;
            } else if (savedName != null && !savedName.trim().isEmpty()) {
                name = savedName;
            } else if (email.contains("@")) {
                name = email.substring(0, email.indexOf("@"));
            } else {
                name = "User";
            }
        }

        if (TextUtils.isEmpty(email)) {
            etEmail.setError("Enter your email");
            etEmail.requestFocus();
            return;
        }
        if (TextUtils.isEmpty(password)) {
            etPassword.setError("Enter a password");
            etPassword.requestFocus();
            return;
        }
        if (isSignUpMode && !cbTerms.isChecked()) {
            Toast.makeText(this, "Please agree to Terms & Conditions", Toast.LENGTH_SHORT).show();
            return;
        }

        sessionManager.saveUser(name, email, role);
        Toast.makeText(this, "Welcome " + name + " (" + role + ")", Toast.LENGTH_SHORT).show();

        Intent intent = new Intent(LoginActivity.this, MainActivity.class);
        startActivity(intent);
        finish();
    }
}