// File: com.primed.aplikasiprimed.adapter.DoctorAdapter.java (PERBAIKAN)
package com.primed.aplikasiprimed.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button; // Tambahkan import ini
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.primed.aplikasiprimed.R;
import com.primed.aplikasiprimed.model.DoctorModel;

import java.util.List;

public class DoctorAdapter extends RecyclerView.Adapter<DoctorAdapter.DoctorViewHolder> {

    private final Context context;
    private final List<DoctorModel> doctorList;

    public interface OnItemClickListener {
        void onItemClick(DoctorModel doctor);
    }
    private final OnItemClickListener listener;

    public DoctorAdapter(Context context, List<DoctorModel> doctorList, OnItemClickListener listener) {
        this.context = context;
        this.doctorList = doctorList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public DoctorViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_doctor_card, parent, false);
        return new DoctorViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull DoctorViewHolder holder, int position) {
        DoctorModel doctor = doctorList.get(position);

        holder.tvDoctorName.setText(doctor.getName());
        holder.tvSpecialty.setText(doctor.getSpecialty());
        // ... (views lain) ...

        // 1. Setup Listener untuk seluruh Item (opsional, jika seluruh card bisa diklik)
        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(doctor);
            }
        });

        // 2. KRUSIAL: Setup Listener untuk Tombol Chat
        holder.btnChat.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(doctor);
            }
        });
    }

    @Override
    public int getItemCount() {
        return doctorList.size();
    }

    public static class DoctorViewHolder extends RecyclerView.ViewHolder {

        TextView tvDoctorName;
        TextView tvSpecialty;
        Button btnChat; // KRUSIAL: Deklarasi Tombol Chat

        public DoctorViewHolder(@NonNull View itemView) {
            super(itemView);

            // Inisialisasi views item_doctor_card
            tvDoctorName = itemView.findViewById(R.id.tvDoctorName);
            tvSpecialty = itemView.findViewById(R.id.tvSpecialty);
            btnChat = itemView.findViewById(R.id.btnChat); // KRUSIAL: Inisialisasi Tombol Chat
        }
    }
}