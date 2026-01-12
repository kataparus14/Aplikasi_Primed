// File: com.primed.aplikasiprimed.HealthQuestionnaireActivity.java (KODE FINAL PERBAIKAN)
package com.primed.aplikasiprimed;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RadioGroup;
import android.widget.Toast;
import android.content.ActivityNotFoundException; // Tambahkan import ini

public class HealthQuestionnaireActivity extends AppCompatActivity {

    private RadioGroup rgQ1, rgQ2, rgQ3;
    private Button btnSubmit;
    private ImageView ivBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_health_questionnaire);

        // Inisialisasi Views
        ivBack = findViewById(R.id.ivBack);
        rgQ1 = findViewById(R.id.rgQ1);
        rgQ2 = findViewById(R.id.rgQ2);
        rgQ3 = findViewById(R.id.rgQ3);
        btnSubmit = findViewById(R.id.btnSubmit);

        // 1. Setup Listener Tombol Back (Perbaiki margin di XML untuk ivBack jika ingin 16dp)
        if (ivBack != null) {
            ivBack.setOnClickListener(v -> finish());
        }

        // 2. Setup Listener Tombol Submit
        if (btnSubmit != null) {
            btnSubmit.setOnClickListener(v -> calculateScoreAndNavigate());
        }
    }

    private void calculateScoreAndNavigate() {
        if (rgQ1 == null || rgQ2 == null || rgQ3 == null) {
            Toast.makeText(this, "Kesalahan sistem: Komponen kuesioner tidak lengkap.", Toast.LENGTH_LONG).show();
            Log.e("Questionnaire", "Satu atau lebih RadioGroup adalah NULL!");
            return;
        }

        // Cek apakah semua pertanyaan sudah dijawab
        if (rgQ1.getCheckedRadioButtonId() == -1 ||
                rgQ2.getCheckedRadioButtonId() == -1 ||
                rgQ3.getCheckedRadioButtonId() == -1) {

            Toast.makeText(this, "Mohon jawab semua pertanyaan terlebih dahulu.", Toast.LENGTH_SHORT).show();
            return;
        }

        int score = 0;

        // --- LOGIKA SKOR (sudah benar) ---
        int idQ1 = rgQ1.getCheckedRadioButtonId();
        if (idQ1 == R.id.rbQ1Yes) { score += 40; } else { score += 10; }

        int idQ2 = rgQ2.getCheckedRadioButtonId();
        if (idQ2 == R.id.rbQ2Excellent) { score += 40; }
        else if (idQ2 == R.id.rbQ2Good) { score += 30; }
        else if (idQ2 == R.id.rbQ2Fair) { score += 15; }
        else { score += 5; } // rbQ2Poor

        int idQ3 = rgQ3.getCheckedRadioButtonId();
        if (idQ3 == R.id.rbQ3No) { score += 20; } else { score += 5; } // rbQ3Yes
        // --- END LOGIKA SKOR ---

        // Navigasi ke HealthScoreActivity dengan error handling
        try {
            Intent intent = new Intent(HealthQuestionnaireActivity.this, HealthScoreActivity.class);
            intent.putExtra("HEALTH_SCORE", score);
            startActivity(intent);

            // Tutup kuesioner agar pengguna tidak kembali ke sini
            finish();
        } catch (ActivityNotFoundException e) {
            // Tampilkan pesan yang jelas jika Activity tujuan tidak ditemukan
            Log.e("Questionnaire", "CRASH: HealthScoreActivity tidak ditemukan. Pastikan sudah dideklarasikan di AndroidManifest.xml!", e);
            Toast.makeText(this, "Kesalahan navigasi. Hubungi pengembang. (Score Activity hilang)", Toast.LENGTH_LONG).show();
        }
    }
}