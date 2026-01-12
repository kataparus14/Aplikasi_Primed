// File: com.primed.aplikasiprimed.repository.ArticleRepository.java
package com.primed.aplikasiprimed.repository;

import android.content.Context;
import android.util.Log;
import androidx.lifecycle.LiveData;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.primed.aplikasiprimed.database.AppDatabase;
import com.primed.aplikasiprimed.database.dao.ArticleDao;
import com.primed.aplikasiprimed.database.entity.ArticleEntity;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public class ArticleRepository {
    private final ArticleDao articleDao;
    private final CollectionReference articlesRef;
    private final Executor executor = Executors.newSingleThreadExecutor();

    public ArticleRepository(Context context) {
        articleDao = AppDatabase.getInstance(context).articleDao();
        FirebaseFirestore db = FirebaseFirestore.getInstance();
        articlesRef = db.collection("articles");
        startListeningForCloudUpdates();
    }

    public LiveData<List<ArticleEntity>> getAllArticles() {
        // Source of Truth: Room LiveData
        return articleDao.getAllArticlesLiveData();
    }

    private void startListeningForCloudUpdates() {
        articlesRef.addSnapshotListener((snapshots, e) -> {
            if (e != null) { Log.w("ArticleRepo", "Listen failed.", e); return; }
            if (snapshots != null && !snapshots.isEmpty()) {
                List<ArticleEntity> newArticles = new ArrayList<>();
                for (DocumentSnapshot document : snapshots.getDocuments()) {
                    try {
                        String title = document.getString("title");
                        String author = document.getString("author");
                        String content = document.getString("content");
                        String date = document.getString("date");

                        if (title != null) {
                            ArticleEntity entity = new ArticleEntity(title, author, content, date);
                            entity.id = document.getId().hashCode();
                            newArticles.add(entity);
                        }
                    } catch (Exception ex) { Log.e("ArticleRepo", "Gagal konversi dokumen", ex); }
                }
                executor.execute(() -> articleDao.insertAllArticles(newArticles));
            }
        });
    }
}