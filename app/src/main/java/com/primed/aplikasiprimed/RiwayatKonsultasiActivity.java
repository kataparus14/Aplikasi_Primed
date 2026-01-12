package com.primed.aplikasiprimed;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.core.content.ContextCompat;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.widget.Toast;

// ASUMSI: Anda punya RiwayatAdapter dan RiwayatModel
import com.primed.aplikasiprimed.adapter.RiwayatAdapter;
import com.primed.aplikasiprimed.model.RiwayatModel;

import java.util.ArrayList;
import java.util.List;

public class RiwayatKonsultasiActivity extends AppCompatActivity {

    private RecyclerView rvRiwayat;
    private Button btnJadwalKonsultasi;
    private ImageView ivBack, ivProfileIcon;

    private static final Class<?> LOGIN_ACTIVITY = LoginActivity.class;
    private static final Class<?> EDIT_PROFILE_ACTIVITY = EditProfileActivity.class;
    private static final Class<?> APPOINTMENT_ACTIVITY = AppointmentActivity.class;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_riwayat_kesehatan);

        // 1. INISIALISASI VIEWS
        rvRiwayat = findViewById(R.id.rvRiwayat);
        ivBack = findViewById(R.id.ivBack);
        ivProfileIcon = findViewById(R.id.ivProfileIcon);
        btnJadwalKonsultasi = findViewById(R.id.btnJadwalKonsultasi);

        setupProfileMenu(ivProfileIcon);
        setupRecyclerView();
        setupListeners();
    }

    private void setupRecyclerView() {
        if (rvRiwayat == null) {
            Log.e("Riwayat", "RecyclerView rvRiwayat tidak ditemukan!");
            return;
        }

        List<RiwayatModel> data = new ArrayList<>();
        // ASUMSI: R.drawable.bg_dot_xxx tersedia
        data.add(new RiwayatModel("March 15, 2024", "Annual physical examination completed. Blood pressure slightly elevated, monitoring recommended.", R.drawable.bg_dot_red));
        data.add(new RiwayatModel("February 28, 2024", "Routine blood work analysis. Cholesterol levels within normal range, vitamin D supplementation advised.", R.drawable.bg_dot_orange));
        data.add(new RiwayatModel("February 10, 2024", "Dermatology consultation for skin condition. Minor eczema identified, topical treatment prescribed.", R.drawable.bg_dot_green));
        data.add(new RiwayatModel("January 22, 2024", "General wellness check-up. All vital signs normal, no immediate concerns identified.", R.drawable.bg_dot_green));
        data.add(new RiwayatModel("January 8, 2024", "Cardiovascular screening completed. Heart rate and rhythm normal, exercise routine recommended.", R.drawable.bg_dot_orange));

        // ASUMSI: RiwayatAdapter memiliki konstruktor (Context, List<RiwayatModel>)
        RiwayatAdapter adapter = new RiwayatAdapter(this, data);

        rvRiwayat.setLayoutManager(new LinearLayoutManager(this));
        rvRiwayat.setAdapter(adapter);
    }

    private void setupListeners() {
        // Tombol Kembali
        if (ivBack != null) {
            ivBack.setOnClickListener(v -> finish());
        } else {
            Log.w("Riwayat", "Tombol Kembali (ivBack) tidak ditemukan.");
        }

        // Tombol Jadwal Konsultasi
        if (btnJadwalKonsultasi != null) {
            btnJadwalKonsultasi.setOnClickListener(v -> {
                // Pastikan APPOINTMENT_ACTIVITY sudah dideklarasikan dan tersedia
                Intent intent = new Intent(this, APPOINTMENT_ACTIVITY);
                startActivity(intent);
            });
        } else {
            Log.w("Riwayat", "Tombol Jadwal Konsultasi tidak ditemukan.");
        }
    }

    // ====================================================================
    // FUNGSI POPUP MENU PROFIL (Tidak Diubah)
    // ====================================================================

    private void setupProfileMenu(ImageView profileIcon) {
        if (profileIcon != null) {
            profileIcon.setOnClickListener(this::showProfileMenu);
        }
    }

    private void showProfileMenu(View anchorView) {
        Context context = this;
        LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        View popupView = inflater.inflate(R.layout.popup_profile_menu, null); // ASUMSI: popup_profile_menu.xml ada

        final PopupWindow popupWindow = new PopupWindow(
                popupView,
                ViewGroup.LayoutParams.WRAP_CONTENT,
                ViewGroup.LayoutParams.WRAP_CONTENT,
                true
        );

        // ASUMSI: R.drawable.bg_popup_menu ada
        popupWindow.setBackgroundDrawable(ContextCompat.getDrawable(context, R.drawable.bg_popup_menu));
        popupWindow.setOutsideTouchable(true);
        popupWindow.setElevation(8f);
        popupWindow.showAsDropDown(anchorView, -300, 0);

        // ASUMSI: ID tvEditProfile dan tvNewProfile ada di popup_profile_menu.xml
        TextView tvEditProfile = popupView.findViewById(R.id.tvEditProfile);
        tvEditProfile.setOnClickListener(v -> {
            popupWindow.dismiss();
            Intent editProfileIntent = new Intent(context, EDIT_PROFILE_ACTIVITY);
            startActivity(editProfileIntent);
        });

        TextView tvNewProfile = popupView.findViewById(R.id.tvNewProfile);
        tvNewProfile.setOnClickListener(v -> {
            popupWindow.dismiss();
            Intent loginIntent = new Intent(context, LOGIN_ACTIVITY);
            loginIntent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(loginIntent);
        });
    }
}