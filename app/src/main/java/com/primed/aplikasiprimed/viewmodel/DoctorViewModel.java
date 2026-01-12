// File: com.primed.aplikasiprimed.viewmodel.DoctorViewModel.java
package com.primed.aplikasiprimed.viewmodel;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.google.firebase.firestore.FirebaseFirestore; // Import Firebase
import com.primed.aplikasiprimed.database.AppDatabase; // Asumsi Anda punya AppDatabase
import com.primed.aplikasiprimed.database.entity.DoctorEntity;
import com.primed.aplikasiprimed.repository.DoctorRepository;

import java.util.List;

public class DoctorViewModel extends AndroidViewModel {
    private final DoctorRepository repository;
    private final LiveData<List<DoctorEntity>> allDoctors;

    public DoctorViewModel(Application application) {
        super(application);

        // 1. Dapatkan instance Room Database dan DAO
        AppDatabase database = AppDatabase.getDatabase(application);

        // 2. Dapatkan instance Firebase Firestore
        FirebaseFirestore firestore = FirebaseFirestore.getInstance();

        // 3. Inisialisasi Repository dengan semua dependensi yang diperlukan
        repository = new DoctorRepository(database.doctorDao(), firestore);

        // Dapatkan LiveData dari Repository
        allDoctors = repository.getAllDoctors();
    }

    public LiveData<List<DoctorEntity>> getAllDoctors() {
        return allDoctors;
    }

    // Anda bisa menambahkan method filterDoctorsBySpecialty di sini jika diperlukan.
    // Contoh:
    /*
    public LiveData<List<DoctorEntity>> filterDoctors(String specialty) {
        return repository.filterDoctorsBySpecialty(specialty);
    }
    */
}