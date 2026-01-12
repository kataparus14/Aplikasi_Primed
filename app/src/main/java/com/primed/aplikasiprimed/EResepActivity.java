// File: com.primed.aplikasiprimed.EResepActivity.java
package com.primed.aplikasiprimed;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.os.Bundle;
import android.widget.ImageView;

import com.primed.aplikasiprimed.adapter.EResepAdapter;
import com.primed.aplikasiprimed.model.EResepModel;

import java.util.ArrayList;
import java.util.List;

public class EResepActivity extends AppCompatActivity {

    private ImageView ivBack, ivProfileIcon;
    private RecyclerView rvEResep; // KRUSIAL: Variabel ini harus ada

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_eresep); // PASTIKAN MEMUAT FILE E-RESEP

        ivBack = findViewById(R.id.ivBack);
        ivProfileIcon = findViewById(R.id.ivProfileIcon);
        // Baris ini sekarang AMAN karena ID-nya sudah ditambahkan di XML
        rvEResep = findViewById(R.id.rvEResep);

        setupListeners();
        setupRecyclerView();
    }
    // ... (setupListeners dan setupRecyclerView tetap sama, tidak ada perubahan) ...
    private void setupListeners() {
        if (ivBack != null) {
            ivBack.setOnClickListener(v -> finish());
        }
        // ... (Logika PopUp Profile, dsb.) ...
    }

    private void setupRecyclerView() {
        if (rvEResep == null) return;

        List<EResepModel> data = new ArrayList<>();
        data.add(new EResepModel("Ahmad Rizki", "P001234", "Paracetamol", "500mg tablet", 30, "Pending"));
        data.add(new EResepModel("Siti Nurhaliza", "P001235", "Amoxicillin", "250mg capsule", 21, "Delivered"));
        data.add(new EResepModel("Budi Santoso", "P001236", "Omeprazole", "20mg tablet", 14, "Processing"));
        data.add(new EResepModel("Maya Indira", "P001237", "Metformin", "500mg tablet", 60, "Cancelled"));

        EResepAdapter adapter = new EResepAdapter(this, data);

        rvEResep.setLayoutManager(new LinearLayoutManager(this));
        rvEResep.setAdapter(adapter);
    }
}