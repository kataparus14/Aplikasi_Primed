package com.primed.aplikasiprimed.adapter; // Ganti dengan package Anda

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.primed.aplikasiprimed.R;
import com.primed.aplikasiprimed.model.RiwayatModel;

import java.util.List;

public class RiwayatAdapter extends RecyclerView.Adapter<RiwayatAdapter.RiwayatViewHolder> {

    private final Context context;
    private final List<RiwayatModel> riwayatList;

    public RiwayatAdapter(Context context, List<RiwayatModel> riwayatList) {
        this.context = context;
        this.riwayatList = riwayatList;
    }

    @NonNull
    @Override
    public RiwayatViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_riwayat_kesehatan, parent, false);
        return new RiwayatViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RiwayatViewHolder holder, int position) {
        RiwayatModel model = riwayatList.get(position);
        holder.tvDate.setText(model.getTanggal());
        holder.tvDescription.setText(model.getDeskripsi());

        holder.dotStatus.setBackgroundResource(model.getStatusColorResId());
    }

    @Override
    public int getItemCount() {
        return riwayatList.size();
    }

    public static class RiwayatViewHolder extends RecyclerView.ViewHolder {
        TextView tvDate;
        TextView tvDescription;
        View dotStatus;

        public RiwayatViewHolder(@NonNull View itemView) {
            super(itemView);
            tvDate = itemView.findViewById(R.id.tvDate);
            tvDescription = itemView.findViewById(R.id.tvDescription);
            dotStatus = itemView.findViewById(R.id.dotStatus);
        }
    }
}