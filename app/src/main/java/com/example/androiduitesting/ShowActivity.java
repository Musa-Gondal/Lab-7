package com.example.androiduitesting; // Ensure this matches your package name [cite: 111]

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ShowActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_show);

        TextView cityNameTextView = findViewById(R.id.textview_show_city);
        Button backButton = findViewById(R.id.button_back);

        // Get the city name passed from the Intent
        String cityName = getIntent().getStringExtra("CITY_NAME");
        if (cityName != null) {
            cityNameTextView.setText(cityName);
        }

        // Handle the Back Button click
        backButton.setOnClickListener(v -> {
            finish(); // Closes this activity and returns to MainActivity
        });
    }
}