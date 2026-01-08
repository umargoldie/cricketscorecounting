package com.example.scorecounting;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {
    EditText etUser, etPass;
    Button btnReg;
    Spinner teamSpinner; // Section 8: Advanced Control

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        etUser = findViewById(R.id.etRegUser);
        etPass = findViewById(R.id.etRegPass);
        btnReg = findViewById(R.id.btnRegister);
        teamSpinner = findViewById(R.id.teamSpinner);

        // Spinner ke liye data tayyar karna
        String[] teams = {"Pakistan", "India", "Australia", "England", "South Africa"};

        // Adapter ke zariye Spinner mein data dalna
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, teams);
        teamSpinner.setAdapter(adapter);

        btnReg.setOnClickListener(v -> {
            String user = etUser.getText().toString();
            String pass = etPass.getText().toString();
            // Spinner se selected team nikalna
            String favTeam = teamSpinner.getSelectedItem().toString();

            if (!user.isEmpty() && !pass.isEmpty()) {
                // SharedPref mein data save karna (Section 4)
                getSharedPreferences("UserPref", MODE_PRIVATE)
                        .edit()
                        .putString("user", user)
                        .putString("pass", pass)
                        .putString("favTeam", favTeam)
                        .apply();

                Toast.makeText(this, "Registered for " + favTeam, Toast.LENGTH_SHORT).show();
                startActivity(new Intent(this, MainActivity.class));
                finish();
            } else {
                Toast.makeText(this, "Fill all fields", Toast.LENGTH_SHORT).show();
            }
        });
    }
}