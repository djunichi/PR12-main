package com.example.multiwindowapp;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Random;

public class GameActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);

        Button btnSaveRecord = findViewById(R.id.btnSaveRecord);
        btnSaveRecord.setOnClickListener(v -> {
            // Имитация завершения игры: случайное время
            int time = new Random().nextInt(200) + 1;
            SharedPreferences prefs = getSharedPreferences("com.example.multiwindowapp_preferences", MODE_PRIVATE);
            int bestTime = prefs.getInt("best_time", Integer.MAX_VALUE);
            if (time < bestTime) {
                prefs.edit().putInt("best_time", time).apply();
                Toast.makeText(this, "Новый рекорд: " + time + " сек!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Время: " + time + " сек. Рекорд: " + bestTime + " сек.", Toast.LENGTH_SHORT).show();
            }
            finish(); // вернуться на главный экран
        });
    }
}