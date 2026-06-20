package com.example.bloodsugartracker;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AddEntryActivity extends AppCompatActivity {

    private EditText etGlucoseLevel, etNote;
    private Spinner spinnerType;
    private Button btnSave;
    private BloodSugarViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_entry);

        etGlucoseLevel = findViewById(R.id.etGlucoseLevel);
        etNote = findViewById(R.id.etNote);
        spinnerType = findViewById(R.id.spinnerType);
        btnSave = findViewById(R.id.btnSave);

        // Настройка Spinner
        String[] types = {"Натощак", "До еды", "После еды", "Перед сном"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_item, types);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerType.setAdapter(adapter);

        // ViewModel
        viewModel = new androidx.lifecycle.ViewModelProvider(this)
                .get(BloodSugarViewModel.class);

        btnSave.setOnClickListener(v -> saveEntry());
    }

    private void saveEntry() {
        String glucoseStr = etGlucoseLevel.getText().toString().trim();

        if (glucoseStr.isEmpty()) {
            Toast.makeText(this, "Введите уровень глюкозы", Toast.LENGTH_SHORT).show();
            return;
        }

        float glucose = Float.parseFloat(glucoseStr);

        if (glucose < 1.0f || glucose > 30.0f) {
            Toast.makeText(this, "Введите корректное значение (1.0 - 30.0)", Toast.LENGTH_SHORT).show();
            return;
        }

        String type = spinnerType.getSelectedItem().toString();
        String note = etNote.getText().toString().trim();
        long timestamp = System.currentTimeMillis();

        BloodSugarEntry entry = new BloodSugarEntry(glucose, type, note, timestamp);
        viewModel.insert(entry);

        Toast.makeText(this, "Запись сохранена", Toast.LENGTH_SHORT).show();
        finish();
    }
}