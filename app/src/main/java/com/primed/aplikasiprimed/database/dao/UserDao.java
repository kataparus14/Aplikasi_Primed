// File: com.primed.aplikasiprimed.database.dao.UserDao.java
package com.primed.aplikasiprimed.database.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import androidx.room.OnConflictStrategy;

import com.primed.aplikasiprimed.database.entity.UserEntity;

@Dao
public interface UserDao {

    // Menyimpan atau memperbarui data profil pengguna (ID=1)
    // Jika data sudah ada, akan diganti (REPLACE)
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertUser(UserEntity user);

    // Mengambil data profil pengguna (berdasarkan ID=1)
    @Query("SELECT * FROM users WHERE userId = 1")
    UserEntity getUserProfile();

    // Memperbarui hanya skor kesehatan
    @Query("UPDATE users SET healthScore = :score, lastQuizDate = :date WHERE userId = 1")
    void updateHealthScore(int score, long date);

    // [FIXED] Add the @Query annotation here
    @Query("SELECT * FROM users WHERE userId = 1")
    LiveData<UserEntity> getUserProfileLiveData();
}
