package com.primed.aplikasiprimed;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

public class HealthScoreActivity extends AppCompatActivity {

    private ImageView ivBack;
    private TextView tvScore, tvHealthStatus, tvDescription;
    private Button btnCheckAgain, btnConsultDoctor;

    // Definisikan kode warna (disarankan menggunakan R.color.xxx)
    private static final int COLOR_GREEN = 0xFF4CAF50;
    private static final int COLOR_YELLOW = 0xFFFFC107;
    private static final int COLOR_RED = 0xFFF44336;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_health_score);

        // 1. Inisialisasi Views
        initializeViews();

        // 2. Ambil Skor dari Intent
        int score = getIntent().getIntExtra("HEALTH_SCORE", -1); // Gunakan -1 untuk default

        if (score == -1) {
            // Ini terjadi jika Activity diluncurkan tanpa Intent yang valid
            Toast.makeText(this, "Skor gagal dimuat. Coba ulangi kuesioner.", Toast.LENGTH_LONG).show();
            // Anda dapat mengarahkan kembali ke kuesioner jika skor -1
            // finish();
            // return;
            score = 85; // Default aman jika gagal
        }

        // 3. Tampilkan Skor dan Status (hanya jika views tidak null)
        displayScore(score);

        // 4. Setup Listeners
        setupListeners();
    }

    private void initializeViews() {
        // Header
        // KRUSIAL: Jika Anda menggunakan ivBack2 di XML, gunakan R.id.ivBack2 di sini.
        ivBack = findViewById(R.id.ivBack);
        // Score Section
        tvScore = findViewById(R.id.tvScore);
        tvHealthStatus = findViewById(R.id.tvHealthStatus);
        tvDescription = findViewById(R.id.tvDescription);
        // Buttons
        btnCheckAgain = findViewById(R.id.btnCheckAgain);
        btnConsultDoctor = findViewById(R.id.btnConsultDoctor);

        // Pengecekan krusial pada Views yang sering gagal
        if (tvScore == null || tvHealthStatus == null || tvDescription == null) {
            Log.e("HealthScore", "Salah satu TextView untuk skor gagal dimuat. Cek ID di XML.");
            // Aplikasi mungkin crash setelah ini jika null check tidak ada di displayScore
        }
    }

    private void displayScore(int score) {
        // Pastikan TextView tidak null sebelum menggunakan setText/setTextColor
        if (tvScore == null || tvHealthStatus == null || tvDescription == null) return;

        // Menampilkan skor di TextView
        tvScore.setText(String.valueOf(score));

        // Menentukan Status dan Deskripsi berdasarkan skor
        String status;
        String description;
        int color;

        if (score >= 80) {
            status = "Sehat Optimal";
            description = "Skor Anda menunjukkan kondisi yang sangat baik. Pertahankan gaya hidup sehat ini!";
            color = COLOR_GREEN;
        } else if (score >= 60) {
            status = "Sehat";
            description = "Skor kesehatan Anda menunjukkan kondisi yang baik. Pertahankan gaya hidup sehat untuk hasil yang optimal.";
            color = COLOR_GREEN;
        } else if (score >= 40) {
            status = "Perlu Perhatian";
            description = "Skor Anda menunjukkan perlunya peningkatan perhatian pada beberapa aspek kesehatan. Coba isi kuesioner secara rinci.";
            color = COLOR_YELLOW;
        } else {
            status = "Kurang Sehat";
            description = "Anda sangat disarankan untuk melakukan konsultasi dokter segera untuk mengetahui akar masalahnya.";
            color = COLOR_RED;
        }

        tvHealthStatus.setText(status);
        tvHealthStatus.setTextColor(color);
        tvDescription.setText(description);
    }

    private void setupListeners() {
        // Tombol Kembali
        if (ivBack != null) {
            ivBack.setOnClickListener(v -> finish());
        }

        // Tombol "Check Again" -> Navigasi ke Kuesioner (HealthQuestionnaireActivity)
        if (btnCheckAgain != null) {
            btnCheckAgain.setOnClickListener(v -> {
                Intent intent = new Intent(HealthScoreActivity.this, HealthQuestionnaireActivity.class);
                startActivity(intent);
                finish(); // Tutup Activity Skor
            });
        }

        // Tombol "Consult a Doctor" -> Navigasi ke Daftar Dokter (KonsultasiDokterActivity)
        if (btnConsultDoctor != null) {
            btnConsultDoctor.setOnClickListener(v -> {
                Intent intent = new Intent(HealthScoreActivity.this, KonsultasiDokterActivity.class);
                startActivity(intent);
            });
        }
    }
}