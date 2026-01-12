// File: com.primed.aplikasiprimed.KonsultasiDokterActivity.java
package com.primed.aplikasiprimed;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.os.Bundle;
import android.widget.ImageView;
import android.content.Intent;
import android.util.Log;

import com.primed.aplikasiprimed.model.DoctorModel;
import com.primed.aplikasiprimed.adapter.DoctorAdapter;

// Tambahkan import untuk Activity chat Anda
import com.primed.aplikasiprimed.ChatActivity;

import java.util.ArrayList;
import java.util.List;

public class KonsultasiDokterActivity extends AppCompatActivity {

    private ImageView ivBack, ivProfileIcon;
    private RecyclerView rvDoctors;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_konsultasi_dokter);

        // 1. Inisialisasi Views
        ivBack = findViewById(R.id.ivBack);
        ivProfileIcon = findViewById(R.id.ivProfileIcon);
        rvDoctors = findViewById(R.id.rvDoctors);

        // 2. Setup Listeners dan RecyclerView
        setupListeners();
        setupRecyclerView();
    }

    private void setupListeners() {
        if (ivBack != null) {
            ivBack.setOnClickListener(v -> finish());
        }
    }

    private List<DoctorModel> generateDoctorData() {
        List<DoctorModel> data = new ArrayList<>();
        // Data Dummy
        data.add(new DoctorModel("Dr. Sarah Indira", "Spesialis Jantung", 0));
        data.add(new DoctorModel("Dr. Maya Sari", "Spesialis Kulit", 0));
        data.add(new DoctorModel("Dr. Budi Santoso", "Spesialis Mata", 0));
        data.add(new DoctorModel("Dr. Vania Angela", "Dokter Umum", 0));
        data.add(new DoctorModel("Drg. Nurfitri Amaliah Sp.PM", "Spesialis Gigi", 0));
        return data;
    }

    private void setupRecyclerView() {
        if (rvDoctors == null) {
            Log.e("KonsultasiDokter", "RecyclerView rvDoctors tidak ditemukan!");
            return;
        }

        List<DoctorModel> data = generateDoctorData();

        // Meneruskan metode navigateToChatRoom sebagai listener klik item
        DoctorAdapter adapter = new DoctorAdapter(this, data, this::navigateToChatRoom);

        rvDoctors.setLayoutManager(new LinearLayoutManager(this));
        rvDoctors.setAdapter(adapter);
    }

    /**
     * Metode yang dipanggil oleh DoctorAdapter saat item dokter diklik.
     * Melakukan navigasi ke ruang chat.
     */
    private void navigateToChatRoom(DoctorModel doctor) {
        Intent intent = new Intent(KonsultasiDokterActivity.this, ChatActivity.class);

        // Meneruskan data dokter yang dipilih (menggunakan getSpecialty())
        intent.putExtra("DOCTOR_NAME", doctor.getName());
        intent.putExtra("DOCTOR_SPECIALTY", doctor.getSpecialty());

        startActivity(intent);
    }
}