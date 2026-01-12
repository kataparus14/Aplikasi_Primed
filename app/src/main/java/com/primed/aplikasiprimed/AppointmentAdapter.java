package com.primed.aplikasiprimed;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class AppointmentAdapter extends RecyclerView.Adapter<AppointmentAdapter.AppointmentViewHolder> {

    private final List<AppointmentModel> appointmentList;
    private final Context context;

    public AppointmentAdapter(Context context, List<AppointmentModel> appointmentList) {
        this.context = context;
        this.appointmentList = appointmentList;
    }

    @NonNull
    @Override
    public AppointmentViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_appointment_card, parent, false);
        return new AppointmentViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AppointmentViewHolder holder, int position) {
        AppointmentModel model = appointmentList.get(position);

        holder.tvDoctorName.setText(model.getDoctorName());
        holder.tvSpecialization.setText(model.getSpecialization());
        holder.tvDate.setText(model.getDate());
        holder.tvTime.setText(model.getTime());
        holder.tvStatus.setText(model.getStatus());

        // Logika untuk mengatur tampilan Status berdasarkan nilai
        int statusBgResId;
        int statusTextColor = Color.WHITE;

        switch (model.getStatus()) {
            case "Confirmed":
                statusBgResId = R.drawable.bg_status_confirmed; // Hijau
                break;
            case "Pending":
                statusBgResId = R.drawable.bg_status_pending; // Kuning
                statusTextColor = Color.BLACK; // Teks hitam untuk latar belakang terang
                break;
            case "Upcoming":
                statusBgResId = R.drawable.bg_status_upcoming; // Biru Muda
                statusTextColor = Color.BLACK;
                break;
            default:
                statusBgResId = R.drawable.bg_status_default; // Abu-abu
                break;
        }

        holder.tvStatus.setBackgroundResource(statusBgResId);
        holder.tvStatus.setTextColor(statusTextColor);

        // Listener tombol
        holder.btnReschedule.setOnClickListener(v ->
                Toast.makeText(context, "Reschedule janji dengan " + model.getDoctorName(), Toast.LENGTH_SHORT).show()
        );
        holder.btnCancel.setOnClickListener(v ->
                Toast.makeText(context, "Membatalkan janji dengan " + model.getDoctorName(), Toast.LENGTH_SHORT).show()
        );
    }

    @Override
    public int getItemCount() {
        return appointmentList.size();
    }

    public static class AppointmentViewHolder extends RecyclerView.ViewHolder {
        final TextView tvDoctorName;
        final TextView tvSpecialization;
        final TextView tvDate;
        final TextView tvTime;
        final TextView tvStatus;
        final Button btnReschedule;
        final Button btnCancel;

        public AppointmentViewHolder(@NonNull View itemView) {
            super(itemView);
            tvDoctorName = itemView.findViewById(R.id.tvDoctorName);
            tvSpecialization = itemView.findViewById(R.id.tvSpecialization);
            tvDate = itemView.findViewById(R.id.tvDate);
            tvTime = itemView.findViewById(R.id.tvTime);
            tvStatus = itemView.findViewById(R.id.tvStatus);
            btnReschedule = itemView.findViewById(R.id.btnReschedule);
            btnCancel = itemView.findViewById(R.id.btnCancel);
        }
    }
}