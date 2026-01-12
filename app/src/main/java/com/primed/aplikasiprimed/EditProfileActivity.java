package com.primed.aplikasiprimed;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

public class EditProfileActivity extends AppCompatActivity {

    private ImageView ivBack, ivEditName, ivAddDisease;
    private Button btnDone, btnLogout;
    private TextView tvUsername;

    // Definisikan Activity tujuan
    private static final Class<?> LOGIN_ACTIVITY = LoginActivity.class;
    private static final Class<?> HOME_ACTIVITY = MainActivity.class;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_profile);

        // Inisialisasi Views
        ivBack = findViewById(R.id.ivBack);
        ivEditName = findViewById(R.id.ivEditName);
        ivAddDisease = findViewById(R.id.ivAddDisease);
        btnDone = findViewById(R.id.btnDone);
        btnLogout = findViewById(R.id.btnLogout);
        tvUsername = findViewById(R.id.tvUsername);

        // Inisialisasi Input Data Fisik (Mengambil TextView dari item_profile_input yang di-include)
        // Tinggi Badan
        View inputHeightView = findViewById(R.id.inputHeight);
        TextView tvHeightLabel = inputHeightView.findViewById(R.id.tvLabel);
        TextView tvHeightValue = inputHeightView.findViewById(R.id.tvValue);

        // Berat Badan
        View inputWeightView = findViewById(R.id.inputWeight);
        TextView tvWeightLabel = inputWeightView.findViewById(R.id.tvLabel);
        TextView tvWeightValue = inputWeightView.findViewById(R.id.tvValue);

        // BMI
        View inputBMIView = findViewById(R.id.inputBMI);
        TextView tvBMILabel = inputBMIView.findViewById(R.id.tvLabel);
        TextView tvBMIValue = inputBMIView.findViewById(R.id.tvValue);

        // Inisialisasi Riwayat Penyakit (Contoh untuk baris pertama)
        View diseaseRow1 = findViewById(R.id.diseaseRow1);
        TextView tvDisease1Name = diseaseRow1.findViewById(R.id.tvDiseaseName);
        TextView tvDisease1Status = diseaseRow1.findViewById(R.id.tvStatus);

        // Setup Data Awal
        setupInitialData(tvHeightLabel, tvHeightValue, tvWeightLabel, tvWeightValue, tvBMILabel, tvBMIValue, tvDisease1Name, tvDisease1Status);

        // Setup Listeners
        setupListeners();
    }

    private void setupInitialData(TextView heightLabel, TextView heightValue, TextView weightLabel, TextView weightValue, TextView bmiLabel, TextView bmiValue, TextView diseaseName1, TextView diseaseStatus1) {
        // Set Data Statis (Sesuai dengan desain androidcompact-12.png)
        tvUsername.setText("Lorem Ipsum");

        heightLabel.setText("Tinggi Badan");
        heightValue.setText("174 cm");

        weightLabel.setText("Berat Badan");
        weightValue.setText("70 KG");

        bmiLabel.setText("BMI");
        bmiValue.setText("Ideal");

        diseaseName1.setText("GERD");
        diseaseStatus1.setText("Tidak");

        // Lanjutkan untuk baris penyakit lainnya (Maag, Asma) jika diperlukan
        // ...
    }


    private void setupListeners() {
        // Tombol Kembali
        ivBack = findViewById(R.id.ivBack);
        if (ivBack != null) {
            ivBack.setOnClickListener(v -> finish());
        }


        // Ikon Edit Nama (Aksi: Munculkan Dialog untuk edit nama)
        ivEditName.setOnClickListener(v ->
                Toast.makeText(this, "Aksi: Menampilkan dialog Edit Nama", Toast.LENGTH_SHORT).show()
        );

        // Input Data Fisik (Aksi: Munculkan Dialog/Activity edit data)
        findViewById(R.id.inputHeight).setOnClickListener(v -> Toast.makeText(this, "Aksi: Edit Tinggi Badan", Toast.LENGTH_SHORT).show());
        findViewById(R.id.inputWeight).setOnClickListener(v -> Toast.makeText(this, "Aksi: Edit Berat Badan", Toast.LENGTH_SHORT).show());
        findViewById(R.id.inputBMI).setOnClickListener(v -> Toast.makeText(this, "Aksi: Kalkulator BMI/Edit Status", Toast.LENGTH_SHORT).show());

        // Tombol Tambah Riwayat Penyakit
        ivAddDisease.setOnClickListener(v ->
                Toast.makeText(this, "Aksi: Menambahkan riwayat penyakit baru", Toast.LENGTH_SHORT).show()
        );

        // Tombol Done (Aksi: Simpan perubahan dan kembali ke Home)
        btnDone.setOnClickListener(v -> {
            // Logika menyimpan data ke server/Shared Prefs
            Toast.makeText(this, "Data profil berhasil disimpan!", Toast.LENGTH_SHORT).show();
            // Kembali ke Home atau tutup Activity
            finish();
        });

        // Tombol Logout (Aksi: Kembali ke Login Screen)
        btnLogout.setOnClickListener(v -> {
            // Bersihkan sesi pengguna (Shared Prefs, dll.)
            Toast.makeText(this, "Anda telah Logout.", Toast.LENGTH_SHORT).show();

            // Navigasi ke Login Activity dan hapus semua Activity sebelumnya
            Intent logoutIntent = new Intent(EditProfileActivity.this, LOGIN_ACTIVITY);
            logoutIntent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(logoutIntent);
        });
    }
}