package com.example.bloodsugartracker;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface BloodSugarDao {

    @Insert
    void insert(BloodSugarEntry entry);

    @Delete
    void delete(BloodSugarEntry entry);

    @Query("SELECT * FROM blood_sugar_entries ORDER BY timestamp DESC")
    LiveData<List<BloodSugarEntry>> getAllEntries();

    @Query("SELECT * FROM blood_sugar_entries ORDER BY timestamp DESC")
    List<BloodSugarEntry> getAllEntriesSync();

    @Query("SELECT AVG(glucoseLevel) FROM blood_sugar_entries")
    float getAverageGlucose();
}