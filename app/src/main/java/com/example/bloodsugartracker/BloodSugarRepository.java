package com.example.bloodsugartracker;

import android.app.Application;

import androidx.lifecycle.LiveData;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class BloodSugarRepository {

    private BloodSugarDao dao;
    private LiveData<List<BloodSugarEntry>> allEntries;
    private ExecutorService executor;

    public BloodSugarRepository(Application application) {
        AppDatabase db = AppDatabase.getInstance(application);
        dao = db.bloodSugarDao();
        allEntries = dao.getAllEntries();
        executor = Executors.newSingleThreadExecutor();
    }

    public void insert(BloodSugarEntry entry) {
        executor.execute(() -> dao.insert(entry));
    }

    public void delete(BloodSugarEntry entry) {
        executor.execute(() -> dao.delete(entry));
    }

    public LiveData<List<BloodSugarEntry>> getAllEntries() {
        return allEntries;
    }
}