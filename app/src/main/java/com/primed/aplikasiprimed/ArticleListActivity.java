// File: com.primed.aplikasiprimed.ArticleListActivity.java
package com.primed.aplikasiprimed;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.util.Log;

import com.primed.aplikasiprimed.adapter.HealthFeedAdapter;
import com.primed.aplikasiprimed.database.entity.ArticleEntity;
import com.primed.aplikasiprimed.viewmodel.ArticleViewModel;

public class ArticleListActivity extends AppCompatActivity {

    private RecyclerView rvArticleList;
    private ImageView ivBack;
    private ArticleViewModel articleViewModel;
    private HealthFeedAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_article_list);

        // 1. Inisialisasi Views
        rvArticleList = findViewById(R.id.rvArticleList);
        ivBack = findViewById(R.id.ivBack);

        // 2. Setup Listener Tombol Kembali
        if (ivBack != null) {
            ivBack.setOnClickListener(v -> finish());
        } else {
            Log.e("ArticleList", "ImageView ivBack tidak ditemukan!");
        }

        if (rvArticleList == null) {
            Log.e("ArticleList", "RecyclerView rvArticleList tidak ditemukan!");
            return;
        }

        // 3. Setup RecyclerView dan Adapter BARU (menggunakan Entity)
        rvArticleList.setLayoutManager(new LinearLayoutManager(this));

        // Menggunakan constructor (Context, Listener) yang sudah diperbaiki
        adapter = new HealthFeedAdapter(this, this::navigateToArticleDetail);

        rvArticleList.setAdapter(adapter);

        // 4. Inisialisasi ViewModel dan Mulai Amati Data
        articleViewModel = new ViewModelProvider(this).get(ArticleViewModel.class);
        observeArticles();
    }

    /**
     * Mengamati LiveData dari ViewModel (yang mendapatkan data dari Room/Firebase).
     */
    private void observeArticles() {
        articleViewModel.getAllArticles().observe(this, articles -> {
            // 'articles' adalah List<ArticleEntity>
            if (articles != null) {
                adapter.setData(articles);
                Log.d("ArticleList", "Data artikel diperbarui dari Room: " + articles.size() + " item.");
            }
        });
    }

    /**
     * Metode yang dipanggil dari Adapter saat sebuah item (ArticleEntity) diklik
     * untuk navigasi ke ArticleDetailActivity.
     */
    private void navigateToArticleDetail(ArticleEntity article) {
        Intent intent = new Intent(ArticleListActivity.this, ArticleDetailActivity.class);

        // Mengirim data menggunakan kunci PUBLIK dari ArticleDetailActivity
        // CATATAN: Asumsi ArticleEntity memiliki method getName() untuk Judul
        intent.putExtra(ArticleDetailActivity.KEY_TITLE, article.getName());
        intent.putExtra(ArticleDetailActivity.KEY_AUTHOR, article.getAuthor());
        intent.putExtra(ArticleDetailActivity.KEY_CONTENT, article.getContent());
        intent.putExtra(ArticleDetailActivity.KEY_DATE, article.getDate());

        startActivity(intent);
    }
}