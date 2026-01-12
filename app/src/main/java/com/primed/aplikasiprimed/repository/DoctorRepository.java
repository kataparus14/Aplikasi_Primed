// File: com.primed.aplikasiprimed.repository.DoctorRepository.java
package com.primed.aplikasiprimed.repository;

import android.util.Log;

import androidx.lifecycle.LiveData;

import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.primed.aplikasiprimed.database.dao.DoctorDao;
import com.primed.aplikasiprimed.database.entity.DoctorEntity;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor; // Import Executor
import java.util.concurrent.Executors; // Import Executors (untuk contoh)

public class DoctorRepository {

    private final FirebaseFirestore firestore;
    private final DoctorDao doctorDao;
    private final Executor executor; // Tambahkan Executor untuk operasi DAO

    // Constructor yang BENAR (Menginisialisasi semua field final)
    public DoctorRepository(DoctorDao doctorDao, FirebaseFirestore firestore) {
        this.doctorDao = doctorDao;
        this.firestore = firestore;
        // Inisialisasi Executor (bisa diganti dengan AppExecutors jika Anda punya)
        this.executor = Executors.newSingleThreadExecutor();

        // Panggil sinkronisasi saat Repository diinisialisasi
        listenForDoctorUpdates();
    }

    // Constructor public DoctorRepository(Application application) telah dihapus

    // Metode untuk mengembalikan data dari Room ke ViewModel (melalui LiveData)
    public LiveData<List<DoctorEntity>> getAllDoctors() {
        // ViewModel hanya perlu mengamati data dari Room, bukan langsung dari Firestore
        return (LiveData<List<DoctorEntity>>) doctorDao.getAllDoctors();
    }

    // KRUSIAL: Metode untuk sinkronisasi data dari Firestore ke Room
    private void listenForDoctorUpdates() {
        firestore.collection("doctors")
                .addSnapshotListener((snapshots, e) -> {
                    if (e != null) {
                        Log.w("DoctorRepo", "Listen failed.", e);
                        return;
                    }

                    if (snapshots != null) {
                        List<DoctorEntity> doctors = new ArrayList<>();

                        for (QueryDocumentSnapshot document : snapshots) {
                            // 1. Konversi Firestore Document ke objek DoctorEntity
                            // Pastikan DoctorEntity memiliki constructor default (no-arg)
                            // agar document.toObject() bisa berfungsi.
                            DoctorEntity doctor = document.toObject(DoctorEntity.class);
                            doctors.add(doctor);
                        }

                        // 2. Masukkan semua data yang diperbarui/baru ke Room menggunakan Executor
                        executor.execute(() -> {
                            doctorDao.insertAll(doctors);
                            Log.d("DoctorRepo", "Doctors data synced to Room: " + doctors.size());
                        });
                    }
                });
    }
}