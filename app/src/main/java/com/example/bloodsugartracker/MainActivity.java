package com.example.bloodsugartracker;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import android.widget.TextView;
import androidx.work.PeriodicWorkRequest;
import androidx.work.WorkManager;
import java.util.concurrent.TimeUnit;
import android.Manifest;
import android.content.pm.PackageManager;
import android.os.Build;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import android.widget.Button;

public class MainActivity extends AppCompatActivity {

    private BloodSugarViewModel viewModel;
    private BloodSugarAdapter adapter;
    private TextView tvAverage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        // Запрос разрешения на уведомления (Android 13+)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(this,
                    Manifest.permission.POST_NOTIFICATIONS)
                    != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this,
                        new String[]{Manifest.permission.POST_NOTIFICATIONS}, 1);
            }
        }
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvAverage = findViewById(R.id.tvAverage);
        Button btnChart = findViewById(R.id.btnChart);
        btnChart.setOnClickListener(v -> {
            Intent intent = new Intent(this, ChartActivity.class);
            startActivity(intent);
        });
        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        FloatingActionButton fab = findViewById(R.id.fab);

        // Настройка RecyclerView
        adapter = new BloodSugarAdapter(entry -> {
            viewModel.delete(entry);
        });
        recyclerView.setAdapter(adapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // ViewModel
        viewModel = new ViewModelProvider(this).get(BloodSugarViewModel.class);

        // Наблюдаем за данными
        viewModel.getAllEntries().observe(this, entries -> {
            adapter.setEntries(entries);

            // Считаем среднее
            if (entries != null && !entries.isEmpty()) {
                float sum = 0;
                for (BloodSugarEntry entry : entries) {
                    sum += entry.getGlucoseLevel();
                }
                float avg = sum / entries.size();
                tvAverage.setText(String.format("Среднее значение: %.1f ммоль/л | Записей: %d",
                        avg, entries.size()));
            } else {
                tvAverage.setText("Записей пока нет. Нажмите + чтобы добавить");
            }
        });
        // Запуск напоминаний каждые 8 часов
        PeriodicWorkRequest reminderRequest = new PeriodicWorkRequest.Builder(
                ReminderWorker.class, 15, TimeUnit.MINUTES)
                .build();
        // Разовое уведомление сразу для демонстрации
        androidx.work.OneTimeWorkRequest oneTimeRequest =
                new androidx.work.OneTimeWorkRequest.Builder(ReminderWorker.class)
                        .build();
        WorkManager.getInstance(this).enqueue(oneTimeRequest);
        WorkManager.getInstance(this).enqueueUniquePeriodicWork(
                "reminder",
                androidx.work.ExistingPeriodicWorkPolicy.KEEP,
                reminderRequest);
        // Кнопка добавления
        fab.setOnClickListener(v -> {
            Intent intent = new Intent(this, AddEntryActivity.class);
            startActivity(intent);
        });
    }
}