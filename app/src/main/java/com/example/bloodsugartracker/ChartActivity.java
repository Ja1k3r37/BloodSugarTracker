package com.example.bloodsugartracker;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ChartActivity extends AppCompatActivity {

    private LineChart lineChart;
    private BloodSugarViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chart);

        lineChart = findViewById(R.id.lineChart);
        viewModel = new ViewModelProvider(this).get(BloodSugarViewModel.class);

        viewModel.getAllEntries().observe(this, entries -> {
            if (entries == null || entries.isEmpty()) return;

            // Сортируем по времени
            List<BloodSugarEntry> sorted = new ArrayList<>(entries);
            Collections.sort(sorted, (a, b) -> Long.compare(a.getTimestamp(), b.getTimestamp()));

            // Создаём точки графика
            List<Entry> chartEntries = new ArrayList<>();
            for (int i = 0; i < sorted.size(); i++) {
                chartEntries.add(new Entry(i, sorted.get(i).getGlucoseLevel()));
            }

            // Настройка линии
            LineDataSet dataSet = new LineDataSet(chartEntries, "Уровень сахара (ммоль/л)");
            dataSet.setColor(0xFF2196F3);
            dataSet.setCircleColor(0xFF2196F3);
            dataSet.setLineWidth(2f);
            dataSet.setCircleRadius(4f);
            dataSet.setValueTextSize(10f);

            // Настройка графика
            LineData lineData = new LineData(dataSet);
            lineChart.setData(lineData);
            lineChart.getDescription().setEnabled(false);
            lineChart.getXAxis().setPosition(XAxis.XAxisPosition.BOTTOM);
            lineChart.animateX(1000);
            lineChart.invalidate();
        });
    }
}