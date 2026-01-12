// File: com.primed.aplikasiprimed.repository.UserRepository.java
package com.primed.aplikasiprimed.repository;

import android.content.Context;
import android.util.Log;
import androidx.lifecycle.LiveData;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;
import com.primed.aplikasiprimed.database.AppDatabase;
import com.primed.aplikasiprimed.database.dao.UserDao;
import com.primed.aplikasiprimed.database.entity.UserEntity;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public class UserRepository {
    private final UserDao userDao;
    private final Executor executor = Executors.newSingleThreadExecutor();
    private final FirebaseAuth auth;
    private final FirebaseFirestore firestore;

    public UserRepository(Context context) {
        userDao = AppDatabase.getInstance(context).userDao();
        auth = FirebaseAuth.getInstance();
        firestore = FirebaseFirestore.getInstance(); // Tambahkan inisialisasi Firestore

        startUserSynchronization(); // Ganti initializeUserCache dengan metode sinkronisasi
    }

    public LiveData<UserEntity> getUserProfile() {
        return userDao.getUserProfileLiveData();
    }

    /**
     * 1. MEMULAI SINKRONISASI (FIREBASE FIRESTORE -> ROOM)
     * Listener real-time untuk data profil dari Firestore.
     */
    private void startUserSynchronization() {
        FirebaseUser fUser = auth.getCurrentUser();
        if (fUser == null) {
            Log.e("UserRepo", "Pengguna belum login. Sinkronisasi dibatalkan.");
            return;
        }

        // Dokumen user di Firestore menggunakan UID dari Firebase Auth sebagai ID Dokumen
        DocumentReference userDocRef = firestore.collection("users").document(fUser.getUid());

        userDocRef.addSnapshotListener((snapshot, e) -> {
            if (e != null) {
                Log.w("UserRepo", "Listen user profile failed.", e);
                return;
            }

            if (snapshot != null && snapshot.exists()) {
                // Konversi data Firestore ke UserEntity
                UserEntity cloudUser = snapshot.toObject(UserEntity.class);

                if (cloudUser != null) {
                    // Update data Room (ID Room tetap 1)
                    executor.execute(() -> {
                        // Pastikan ID Room tetap 1 sesuai desain Anda
                        cloudUser.userId = 1;
                        userDao.insertUser(cloudUser);
                        Log.d("UserRepo", "User profile synced from Firestore.");
                    });
                }
            } else {
                // Jika dokumen belum ada (Pengguna baru pertama kali login), buat di Firestore dan Room
                createNewUserDocument(fUser);
            }
        });
    }

    /**
     * Membuat dokumen User baru di Firestore jika belum ada.
     */
    private void createNewUserDocument(FirebaseUser fUser) {
        Map<String, Object> newUser = new HashMap<>();
        newUser.put("name", fUser.getDisplayName() != null ? fUser.getDisplayName() : fUser.getEmail());
        newUser.put("email", fUser.getEmail());
        newUser.put("healthScore", 0);
        newUser.put("lastQuizDate", 0L);

        firestore.collection("users").document(fUser.getUid())
                .set(newUser) // Menambahkan dokumen ke Firestore
                .addOnSuccessListener(aVoid -> Log.d("UserRepo", "New user profile created in Firestore."))
                .addOnFailureListener(e -> Log.e("UserRepo", "Error creating user profile in Firestore", e));

        // Simpan juga di Room secara instan
        executor.execute(() -> {
            UserEntity initialUser = new UserEntity(fUser.getDisplayName(), fUser.getEmail(), 0, 0);
            initialUser.userId = 1;
            userDao.insertUser(initialUser);
        });
    }

    // 2. LOGIKA PENULISAN (ROOM & FIRESTORE)

    /**
     * Memperbarui Health Score dan Last Quiz Date.
     * Operasi ganda: Update Room (lokal) dan Firestore (cloud).
     */
    public void updateHealthScore(int score) {
        long timestamp = System.currentTimeMillis();

        // A. Update Room (lokal - instant)
        executor.execute(() -> {
            userDao.updateHealthScore(score, timestamp);
            Log.d("UserRepo", "Health score updated locally.");
        });

        // B. Update Firestore (cloud)
        FirebaseUser fUser = auth.getCurrentUser();
        if (fUser != null) {
            Map<String, Object> updates = new HashMap<>();
            updates.put("healthScore", score);
            updates.put("lastQuizDate", timestamp);

            firestore.collection("users").document(fUser.getUid())
                    .update(updates)
                    .addOnSuccessListener(aVoid -> Log.d("UserRepo", "Health score updated in Firestore."))
                    .addOnFailureListener(e -> Log.e("UserRepo", "Failed to update health score in Firestore.", e));
        }
    }
}