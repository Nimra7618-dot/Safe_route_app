package com.example.safe_route_application;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import android.content.Intent;
import android.widget.EditText;
import android.widget.Button;
import android.widget.Toast;
public class ResetPasswordActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_reset_password);

        EditText etNewPassword = findViewById(R.id.etNewPassword);
        EditText etConfirmPassword = findViewById(R.id.etConfirmPassword);

        Button btnReset = findViewById(R.id.btnReset);

        btnReset.setOnClickListener(v -> {

            String newPassword = etNewPassword.getText().toString().trim();
            String confirmPassword = etConfirmPassword.getText().toString().trim();

            if (newPassword.isEmpty()) {
                etNewPassword.setError("New password is required");
            }
            else if (newPassword.length() < 6) {
                etNewPassword.setError("Password must be at least 6 characters");
            }
            else if (confirmPassword.isEmpty()) {
                etConfirmPassword.setError("Please confirm your password");
            }
            else if (!newPassword.equals(confirmPassword)) {
                etConfirmPassword.setError("Passwords do not match");
            }
            else {

                Toast.makeText(ResetPasswordActivity.this,
                        "Password Reset Successful!",
                        Toast.LENGTH_SHORT).show();

                Intent intent = new Intent(
                        ResetPasswordActivity.this,
                        LoginActivity.class
                );

                startActivity(intent);
                finish();
            }

        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}