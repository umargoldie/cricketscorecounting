package com.example.scorecounting;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    EditText etUser, etPass;
    Button btnLogin;
    TextView tvRegister, tvForgot;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // --- AUTHENTICATION FLAG (Auto-Login) ---
        SharedPreferences userPref = getSharedPreferences("UserPref", MODE_PRIVATE);
        if (userPref.getBoolean("isLoggedIn", false)) {
            startActivity(new Intent(MainActivity.this, DashboardActivity.class));
            finish();
            return;
        }

        setContentView(R.layout.activity_main);

        etUser = findViewById(R.id.etUsername);
        etPass = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        tvRegister = findViewById(R.id.tvRegister);
        tvForgot = findViewById(R.id.tvForgetPassword);

        btnLogin.setOnClickListener(v -> {
            String inputUser = etUser.getText().toString();
            String inputPass = etPass.getText().toString();

            // Registered user ka data uthana
            SharedPreferences regPref = getSharedPreferences("UserReg", MODE_PRIVATE);
            String savedUser = regPref.getString("user", "admin");
            String savedPass = regPref.getString("pass", "123");

            if (inputUser.equals(savedUser) && inputPass.equals(savedPass)) {
                // Session save karna
                userPref.edit().putBoolean("isLoggedIn", true).apply();
                startActivity(new Intent(MainActivity.this, DashboardActivity.class));
                finish();
            } else {
                Toast.makeText(this, "Invalid Credentials!", Toast.LENGTH_SHORT).show();
            }
        });

        tvRegister.setOnClickListener(v -> startActivity(new Intent(this, RegisterActivity.class)));
        tvForgot.setOnClickListener(v -> startActivity(new Intent(this, ForgetPasswordActivity.class)));
    }
}