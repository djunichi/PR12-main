package com.example.multiwindowapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private TextView tvCurrentSettings;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnGame = findViewById(R.id.btnGame);
        Button btnSettings = findViewById(R.id.btnSettings);
        Button btnRecords = findViewById(R.id.btnRecords);
        Button btnShowSettings = findViewById(R.id.btnShowSettings);
        tvCurrentSettings = findViewById(R.id.tvCurrentSettings);

        btnGame.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, GameActivity.class));
        });

        btnSettings.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, SettingsActivity.class));
        });

        btnRecords.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, RecordsActivity.class));
        });

        btnShowSettings.setOnClickListener(v -> loadSettings());
        loadSettings(); // показать настройки сразу при запуске
    }

    private void loadSettings() {
        SharedPreferences prefs = getSharedPreferences("com.example.multiwindowapp_preferences", MODE_PRIVATE);
        String playerName = prefs.getString("player_name", "Не указано");
        String difficulty = prefs.getString("difficulty", "medium");
        boolean soundEnabled = prefs.getBoolean("sound_enabled", true);

        String difficultyText;
        switch (difficulty) {
            case "easy": difficultyText = "Лёгкая"; break;
            case "medium": difficultyText = "Средняя"; break;
            case "hard": difficultyText = "Сложная"; break;
            default: difficultyText = difficulty;
        }

        String text = "Имя: " + playerName + "\nСложность: " + difficultyText +
                "\nЗвук: " + (soundEnabled ? "вкл" : "выкл");
        tvCurrentSettings.setText(text);
    }
}