// File: com.primed.aplikasiprimed.ArticleDetailActivity.java
package com.primed.aplikasiprimed;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import android.util.Log;

public class ArticleDetailActivity extends AppCompatActivity {

    private TextView tvTitle;
    private TextView tvMeta;
    private TextView tvContent;
    private ImageView ivBack;
    private ImageView ivArticleIllustration;

    // >>> PERBAIKAN: Kunci Intent diubah menjadi PUBLIC agar dapat diakses <<<
    public static final String KEY_TITLE = "ARTICLE_TITLE";
    public static final String KEY_AUTHOR = "ARTICLE_AUTHOR";
    public static final String KEY_CONTENT = "ARTICLE_CONTENT";
    public static final String KEY_DATE = "ARTICLE_DATE";
    // public static final String KEY_IMAGE_URL = "ARTICLE_IMAGE_URL"; // Jika Anda memiliki URL gambar di Entity

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_article_detail);

        // 1. Inisialisasi Views
        tvTitle = findViewById(R.id.tvArticleTitle);
        tvMeta = findViewById(R.id.tvArticleMeta);
        tvContent = findViewById(R.id.tvArticleContent);
        ivBack = findViewById(R.id.ivBack);
        ivArticleIllustration = findViewById(R.id.ivArticleIllustration);

        // 2. Setup Listener untuk Tombol Kembali
        if (ivBack != null) {
            ivBack.setOnClickListener(v -> finish());
        }

        // 3. Ambil dan Binding Data dari Intent
        bindArticleData();
    }

    /**
     * Mengambil data artikel dari Intent menggunakan kunci publik.
     */
    private void bindArticleData() {
        Bundle extras = getIntent().getExtras();

        if (extras != null) {
            // Ambil data menggunakan kunci PUBLIK
            String title = extras.getString(KEY_TITLE, "Judul Artikel Tidak Tersedia");
            String author = extras.getString(KEY_AUTHOR, "Penulis Tidak Diketahui");
            String content = extras.getString(KEY_CONTENT, "Konten artikel gagal dimuat.");
            String date = extras.getString(KEY_DATE, "Tanggal Tidak Tersedia");

            // Binding Data
            if (tvTitle != null) tvTitle.setText(title);
            if (tvMeta != null) {
                String metaText = "Oleh " + author + " | " + date;
                tvMeta.setText(metaText);
            }
            if (tvContent != null) tvContent.setText(content);

            // Logika memuat gambar (jika ada)
            // String imageUrl = extras.getString(KEY_IMAGE_URL, null);
            // if (ivArticleIllustration != null && imageUrl != null) { /* Load Image */ }

        } else {
            Log.w("ArticleDetail", "Tidak ada data Intent (extras) yang diterima.");
        }
    }
}