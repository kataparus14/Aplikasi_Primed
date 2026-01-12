// File: com.primed.aplikasiprimed.viewmodel.ArticleViewModel.java
package com.primed.aplikasiprimed.viewmodel;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import com.primed.aplikasiprimed.database.entity.ArticleEntity;
import com.primed.aplikasiprimed.repository.ArticleRepository;
import java.util.List;

public class ArticleViewModel extends AndroidViewModel {
    private final ArticleRepository repository;
    private final LiveData<List<ArticleEntity>> allArticles;

    public ArticleViewModel(Application application) {
        super(application);
        repository = new ArticleRepository(application);
        allArticles = repository.getAllArticles();
    }

    public LiveData<List<ArticleEntity>> getAllArticles() {
        return allArticles;
    }
    // Tidak perlu method insert/update/delete karena Repository menangani sinkronisasi.
}