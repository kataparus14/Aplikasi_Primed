// File: com.primed.aplikasiprimed.database.dao.DoctorDao.java
package com.primed.aplikasiprimed.database.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import androidx.room.OnConflictStrategy;

import com.primed.aplikasiprimed.database.entity.DoctorEntity;

import java.util.List;

@Dao
public interface DoctorDao {

    // Menyimpan dokter baru. Jika ada konflik (berdasarkan PrimaryKey), ganti yang lama.
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertDoctor(DoctorEntity doctor);

    // Mengambil semua daftar dokter
    @Query("SELECT * FROM doctors ORDER BY name ASC")
    List<DoctorEntity> getAllDoctors();

    // Mengambil dokter berdasarkan spesialisasi
    @Query("SELECT * FROM doctors WHERE specialty = :specialty")
    List<DoctorEntity> getDoctorsBySpecialty(String specialty);

    // Memperbarui status dokter (misal: dari Available menjadi Busy)
    @Update
    void updateDoctor(DoctorEntity doctor);

    // Opsional: Menghapus semua data dokter
    @Query("DELETE FROM doctors")
    void deleteAllDoctors();

    // FIXED: Added @Query annotation
    @Query("SELECT * FROM doctors ORDER BY name ASC")
    LiveData<List<DoctorEntity>> getAllDoctorsLiveData();

    // NOTE: This method seems redundant. If you need it, add a @Query.
    // If not, you can safely remove it.
    // @Query("SELECT * FROM doctors")
    // LiveData<List<DoctorEntity>> getAll();

    // FIXED: Corrected the insertAll method signature
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertAll(List<DoctorEntity> doctors);
}
