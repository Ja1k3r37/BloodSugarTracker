package com.example.bloodsugartracker;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import java.util.List;

public class BloodSugarViewModel extends AndroidViewModel {

    private BloodSugarRepository repository;
    private LiveData<List<BloodSugarEntry>> allEntries;

    public BloodSugarViewModel(@NonNull Application application) {
        super(application);
        repository = new BloodSugarRepository(application);
        allEntries = repository.getAllEntries();
    }

    public void insert(BloodSugarEntry entry) {
        repository.insert(entry);
    }

    public void delete(BloodSugarEntry entry) {
        repository.delete(entry);
    }

    public LiveData<List<BloodSugarEntry>> getAllEntries() {
        return allEntries;
    }
}