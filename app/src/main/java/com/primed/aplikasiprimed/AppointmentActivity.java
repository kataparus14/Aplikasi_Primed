package com.primed.aplikasiprimed;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.os.Bundle;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.List;

public class AppointmentActivity extends AppCompatActivity {

    private ImageView ivBack, ivProfileIcon;
    private RecyclerView rvAppointments;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_appointment);

        ivBack = findViewById(R.id.ivBack);
        if (ivBack != null) {
            ivBack.setOnClickListener(v -> finish());
        }

        ivProfileIcon = findViewById(R.id.ivProfileIcon);
        rvAppointments = findViewById(R.id.rvAppointments);

        setupListeners();
        setupRecyclerView();
    }

    private void setupListeners() {
        ivBack.setOnClickListener(v -> finish());
        // ivProfileIcon.setOnClickListener(v -> Tampilkan PopUp Menu Profile);
    }

    private void setupRecyclerView() {
        // Data Dummy (Sesuai desain androidcompact-8.png)
        List<AppointmentModel> data = new ArrayList<>();
        data.add(new AppointmentModel("Dr. Sarah Indira", "Spesialis Jantung", "15 Des 2024", "10:30 WIB", "Confirmed"));
        data.add(new AppointmentModel("Dr. Budi Santoso", "Spesialis Mata", "15 Des 2024", "10:30 WIB", "Pending"));
        data.add(new AppointmentModel("Dr. Budi Santoso", "Spesialis Mata", "15 Des 2024", "10:30 WIB", "Upcoming"));

        AppointmentAdapter adapter = new AppointmentAdapter(this, data);
        rvAppointments.setLayoutManager(new LinearLayoutManager(this));
        rvAppointments.setAdapter(adapter);
    }
}