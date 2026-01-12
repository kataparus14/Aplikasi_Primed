package com.primed.aplikasiprimed.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.primed.aplikasiprimed.model.EResepModel;
import com.primed.aplikasiprimed.R;

import java.util.List;

public class EResepAdapter extends RecyclerView.Adapter<EResepAdapter.EResepViewHolder> {

    private final List<EResepModel> eresepList;
    private final Context context;

    public EResepAdapter(Context context, List<EResepModel> eresepList) {
        this.context = context;
        this.eresepList = eresepList;
    }

    @NonNull
    @Override
    public EResepViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_eresep_card, parent, false);
        return new EResepViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull EResepViewHolder holder, int position) {
        EResepModel model = eresepList.get(position);

        holder.tvPatientName.setText(model.getPatientName());
        holder.tvPatientId.setText(String.format("ID: %s", model.getPatientId()));
        holder.tvDrugName.setText(model.getDrugName());
        holder.tvDosage.setText(model.getDosage());
        holder.tvQuantity.setText(String.valueOf(model.getQuantity()));
        holder.tvStatus.setText(model.getStatus());

        // Logika untuk mengatur tampilan Status
        int statusBgResId;
        String btnText;

        switch (model.getStatus()) {
            case "Pending":
                statusBgResId = R.drawable.bg_status_pending_eresep;
                btnText = "Update";
                break;
            case "Delivered":
                statusBgResId = R.drawable.bg_status_delivered;
                btnText = "Updated";
                holder.btnUpdate.setEnabled(false); // Disable setelah Delivered
                holder.btnUpdate.setBackgroundColor(context.getResources().getColor(android.R.color.darker_gray));
                break;
            case "Processing":
                statusBgResId = R.drawable.bg_status_processing;
                btnText = "Update";
                break;
            case "Cancelled":
                statusBgResId = R.drawable.bg_status_cancelled;
                btnText = "Cancelled";
                holder.btnUpdate.setEnabled(false); // Disable setelah Cancelled
                holder.btnUpdate.setBackgroundColor(context.getResources().getColor(android.R.color.darker_gray));
                break;
            default:
                statusBgResId = R.drawable.bg_status_default;
                btnText = "Check";
                break;
        }

        holder.tvStatus.setBackgroundResource(statusBgResId);
        holder.btnUpdate.setText(btnText);

        holder.btnUpdate.setOnClickListener(v ->
                Toast.makeText(context, "Membuka detail update untuk " + model.getDrugName(), Toast.LENGTH_SHORT).show()
        );
    }

    @Override
    public int getItemCount() {
        return eresepList.size();
    }

    public static class EResepViewHolder extends RecyclerView.ViewHolder {
        final TextView tvPatientName;
        final TextView tvPatientId;
        final TextView tvDrugName;
        final TextView tvDosage;
        final TextView tvQuantity;
        final TextView tvStatus;
        final Button btnUpdate;

        public EResepViewHolder(@NonNull View itemView) {
            super(itemView);
            tvPatientName = itemView.findViewById(R.id.tvPatientName);
            tvPatientId = itemView.findViewById(R.id.tvPatientId);
            tvDrugName = itemView.findViewById(R.id.tvDrugName);
            tvDosage = itemView.findViewById(R.id.tvDosage);
            tvQuantity = itemView.findViewById(R.id.tvQuantity);
            tvStatus = itemView.findViewById(R.id.tvStatus);
            btnUpdate = itemView.findViewById(R.id.btnUpdate);
        }
    }
}