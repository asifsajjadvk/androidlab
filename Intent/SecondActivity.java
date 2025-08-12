package com.example.intent;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {
    @SuppressLint("SetTextI18n")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        TextView textViewUser = findViewById(R.id.textViewUser);

        // Get data from Intent
        String username = getIntent().getStringExtra("username");

        if (username != null) {
            textViewUser.setText("Hello, " + username + "!");
        } else {
            textViewUser.setText("Hello, Guest!");
        }
    }
}
