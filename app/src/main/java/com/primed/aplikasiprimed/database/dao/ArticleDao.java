// File: com.primed.aplikasiprimed.database.dao.ArticleDao.java
package com.primed.aplikasiprimed.database.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import com.primed.aplikasiprimed.database.entity.ArticleEntity;

import java.util.List;

@Dao
public interface ArticleDao {

    // Menyimpan satu artikel (dengan REPLACE agar aman saat sinkronisasi 1-per-1)
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertArticle(ArticleEntity article);

    // Menyimpan banyak artikel (digunakan untuk sinkronisasi dari Firestore)
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertAllArticles(List<ArticleEntity> newArticles); // FIX: Added @Insert annotation here

    // Mengambil semua artikel dari tabel (tanpa LiveData - biasanya untuk proses latar belakang)
    @Query("SELECT * FROM articles ORDER BY id DESC")
    List<ArticleEntity> getAllArticles(); // FIX: This method is now correctly annotated

    // Mengambil artikel berdasarkan ID
    @Query("SELECT * FROM articles WHERE id = :articleId")
    ArticleEntity getArticleById(int articleId);

    // Opsional: Menghapus semua data (berguna saat debugging)
    @Query("DELETE FROM articles")
    void deleteAllArticles();

    @Query("SELECT * FROM articles ORDER BY id DESC") // FIX: Added @Query for the LiveData method
    LiveData<List<ArticleEntity>> getAllArticlesLiveData();
}
