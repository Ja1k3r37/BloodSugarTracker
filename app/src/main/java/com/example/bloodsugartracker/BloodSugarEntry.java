package com.example.bloodsugartracker;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "blood_sugar_entries")
public class BloodSugarEntry {

    @PrimaryKey(autoGenerate = true)
    private int id;

    private float glucoseLevel;  // уровень сахара в крови
    private String measurementType; // до еды, после еды, натощак
    private String note;         // заметка
    private long timestamp;      // время записи

    // Конструктор
    public BloodSugarEntry(float glucoseLevel, String measurementType, String note, long timestamp) {
        this.glucoseLevel = glucoseLevel;
        this.measurementType = measurementType;
        this.note = note;
        this.timestamp = timestamp;
    }

    // Геттеры и сеттеры
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public float getGlucoseLevel() { return glucoseLevel; }
    public void setGlucoseLevel(float glucoseLevel) { this.glucoseLevel = glucoseLevel; }

    public String getMeasurementType() { return measurementType; }
    public void setMeasurementType(String measurementType) { this.measurementType = measurementType; }

    public String getNote() { return note; }
    public void setNote(String note) { this.note = note; }

    public long getTimestamp() { return timestamp; }
    public void setTimestamp(long timestamp) { this.timestamp = timestamp; }
}