// File: com.primed.aplikasiprimed.MainActivity.java
package com.primed.aplikasiprimed;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button; // Tambah
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast; // Tambah
import com.primed.aplikasiprimed.model.ArticleModel;
import com.primed.aplikasiprimed.KonsultasiDokterActivity;
import com.primed.aplikasiprimed.HealthQuestionnaireActivity; // Diperlukan untuk llHealthScore
import com.primed.aplikasiprimed.EResepActivity; // Diperlukan untuk Cari obat
import com.primed.aplikasiprimed.AppointmentActivity; // Diperlukan untuk Janji temu
import com.primed.aplikasiprimed.ArticleListActivity; // Masalah 5: See All
import com.primed.aplikasiprimed.ArticleDetailActivity; // Masalah 6: Health Feed item
public class MainActivity extends AppCompatActivity {

    // Views Navigasi Global
    private ImageView ivProfileIcon;
    private TextView tvGreeting; // Tambahan: digunakan di layout

    // Views Fitur Utama
    private LinearLayout llChatDoctor;
    private LinearLayout llHealthScore;
    private LinearLayout llFindMedicine;
    private LinearLayout llAppointment;

    // Views Riwayat & Mood
    private LinearLayout llConsultationHistory;
    private ImageView ivMoodHappy, ivMoodNeutral, ivMoodMask;
    private TextView tvSeeAllFeed;
    private TextView btnViewHistory; // Tambahan: button di dalam llConsultationHistory

    // Views untuk Item Health Feed Statis
    private View article1View;
    private View article2View;

    // Data Statis
    private ArticleModel article1Data;
    private ArticleModel article2Data;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // ==========================================
        // 1. INISIALISASI SEMUA VIEWS DARI XML
        // (BAGIAN KRUSIAL YANG HARUS LENGKAP)
        // ==========================================

        // Header
        ivProfileIcon = findViewById(R.id.ivProfileIcon);
        // ivIllustration = findViewById(R.id.ivIllustration); // Tidak perlu diinisialisasi jika tidak ada listener
        tvGreeting = findViewById(R.id.tvGreeting);
        // tvQuestion = findViewById(R.id.tvQuestion); // Tidak perlu

        // Mood
        ivMoodHappy = findViewById(R.id.ivMoodHappy);
        ivMoodNeutral = findViewById(R.id.ivMoodNeutral);
        ivMoodMask = findViewById(R.id.ivMoodMask);

        // Riwayat Konsultasi
        llConsultationHistory = findViewById(R.id.llConsultationHistory);
        btnViewHistory = findViewById(R.id.btnViewHistory); // Diinisialisasi di sini

        // Fitur
        llChatDoctor = findViewById(R.id.llChatDoctor);
        llHealthScore = findViewById(R.id.llHealthScore);
        llFindMedicine = findViewById(R.id.llFindMedicine);
        llAppointment = findViewById(R.id.llAppointment);

        // Health Feed
        tvSeeAllFeed = findViewById(R.id.tvSeeAllFeed);

        // Item Health Feed Statis
        article1View = findViewById(R.id.article1);
        article2View = findViewById(R.id.article2);

        // 2. Setup Data Dummy
        setupStaticArticleData();

        // 3. Setup Listeners
        setupListeners();
    }

    private void setupStaticArticleData() {
        // ... (Kode setupStaticArticleData() Anda, tidak berubah) ...
        String content1 = "12 November 2025 - Lorem ipsum dolor sit amet, consectetur adipiscing elit. Nulla ultricies nisi in magna tristique rutrum. Proin ante felis, hendrerit eget orci porttitor, sodales pellentesque elit. Curabitur convallis facilisis tellus, et scelerisque nisl lobortis non. Nulla lectus sem, facilisis id nunc eu, luctus elementum ligula. Cras ullamcorper nulla felis, id condimentum libero lacinia quis. Quisque ut rutrum tellus. Aenean ac gravida lectus. Maecenas egestas lobortis sapien, in venenatis massa fermentum a. Nam sed aliquet lorem. Nullam at lacinia ipsum.";
        article1Data = new ArticleModel(
                "Understanding Heart Health: Key Signs to Watch",
                "Dr. Sarah Indra",
                content1,
                "12 November 2025"
        );
        String content2 = "Nutrition Guidelines for Better Immunity: Discover essential nutrients and dietary habits that can strengthen your immune system and improve overall wellness. Ut eget leo a nisl efficitur tempor. Nam vitae eros velit. Donec eget ante vel mi viverra posuere. Sed a mi eget metus ultrices posuere.";
        article2Data = new ArticleModel(
                "Nutrition Guidelines for Better Immunity",
                "Ahli Gizi Rina",
                content2,
                "15 November 2025"
        );
    }

    private void navigateToArticleDetail(ArticleModel article) {
        // ... (Kode navigateToArticleDetail() Anda, tidak berubah) ...
        Intent intent = new Intent(MainActivity.this, ArticleDetailActivity.class);
        intent.putExtra("ARTICLE_TITLE", article.getTitle());
        intent.putExtra("ARTICLE_AUTHOR", article.getAuthor());
        intent.putExtra("ARTICLE_CONTENT", article.getContent());
        intent.putExtra("ARTICLE_DATE", article.getDate());
        startActivity(intent);
    }

    private void setupListeners() {

        // 1. Navigasi Global
        if (ivProfileIcon != null) {
            ivProfileIcon.setOnClickListener(v -> {
                startActivity(new Intent(MainActivity.this, EditProfileActivity.class));
            });
        }


        // 2. Mood Tracker (Wajib pakai null check)
        View.OnClickListener moodListener = v -> {
            String mood;
            if (v != null) {
                if (v.getId() == R.id.ivMoodHappy) {
                    mood = "Senang";
                } else if (v.getId() == R.id.ivMoodNeutral) {
                    mood = "Biasa Saja";
                } else { // ivMoodMask
                    mood = "Kurang Enak Badan";
                }
                Toast.makeText(MainActivity.this, "Mood Anda tercatat: " + mood, Toast.LENGTH_SHORT).show();
            }
        };

        if (ivMoodHappy != null) ivMoodHappy.setOnClickListener(moodListener);
        if (ivMoodNeutral != null) ivMoodNeutral.setOnClickListener(moodListener);
        if (ivMoodMask != null) ivMoodMask.setOnClickListener(moodListener);


        // 3. Riwayat Konsultasi (Wajib pakai null check)
        View.OnClickListener historyClickListener = v -> {
            startActivity(new Intent(MainActivity.this, RiwayatKonsultasiActivity.class));
        };

        if (llConsultationHistory != null) {
            llConsultationHistory.setOnClickListener(historyClickListener);
        }

        if (btnViewHistory != null) {
            btnViewHistory.setOnClickListener(historyClickListener);
        }


        // 4. Fitur Utama (Wajib pakai null check)
        if (llChatDoctor != null) {
            llChatDoctor.setOnClickListener(v -> {
                startActivity(new Intent(MainActivity.this, KonsultasiDokterActivity.class));
            });
        }

        if (llHealthScore != null) {
            llHealthScore.setOnClickListener(v -> {
                startActivity(new Intent(MainActivity.this, HealthQuestionnaireActivity.class));
            });
        }

        if (llFindMedicine != null) {
            llFindMedicine.setOnClickListener(v -> {
                startActivity(new Intent(MainActivity.this, EResepActivity.class));
            });
        }

        if (llAppointment != null) {
            llAppointment.setOnClickListener(v -> {
                startActivity(new Intent(MainActivity.this, AppointmentActivity.class));
            });
        }


        // 5. Health Feed See All
        if (tvSeeAllFeed != null) {
            tvSeeAllFeed.setOnClickListener(v -> {
                startActivity(new Intent(MainActivity.this, ArticleListActivity.class));
            });
        }

        // 6. Listener Item Health Feed Statis (Pastikan View dan Data tidak null)
        if (article1View != null && article1Data != null) {
            article1View.setOnClickListener(v -> {
                navigateToArticleDetail(article1Data);
            });
        }

        if (article2View != null && article2Data != null) {
            article2View.setOnClickListener(v -> {
                navigateToArticleDetail(article2Data);
            });
        }
    }
}