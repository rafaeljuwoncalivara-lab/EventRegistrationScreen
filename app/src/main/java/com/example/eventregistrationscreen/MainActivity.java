package com.example.eventregistrationscreen;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    public static final String EXTRA_NAME = "com.example.eventregistrationscreen.EXTRA_NAME";
    public static final String EXTRA_EMAIL = "com.example.eventregistrationscreen.EXTRA_EMAIL";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText nameInput = findViewById(R.id.nameInput);
        EditText emailInput = findViewById(R.id.emailInput);
        Button registerButton = findViewById(R.id.registerButton);
        TextView statusText = findViewById(R.id.statusText);

        registerButton.setOnClickListener(v -> {
            String name = nameInput.getText().toString().trim();
            String email = emailInput.getText().toString().trim();

            if (name.isEmpty()) {
                statusText.setText(R.string.error_enter_full_name);
                return;
            }
            if (email.isEmpty()) {
                statusText.setText(R.string.error_enter_student_email);
                return;
            }

            statusText.setText(R.string.status_not_registered);
            Intent intent = new Intent(MainActivity.this, RegistrationDetailsActivity.class);
            intent.putExtra(EXTRA_NAME, name);
            intent.putExtra(EXTRA_EMAIL, email);
            startActivity(intent);
        });
    }
}
