package com.example.multiwindowapp;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class RecordsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_records);

        TextView tvRecords = findViewById(R.id.tvRecords);
        SharedPreferences prefs = getSharedPreferences("com.example.multiwindowapp_preferences", MODE_PRIVATE);
        int bestTime = prefs.getInt("best_time", -1);
        if (bestTime == -1) {
            tvRecords.setText("Рекордов пока нет");
        } else {
            tvRecords.setText("Лучшее время: " + bestTime + " секунд");
        }
    }
}