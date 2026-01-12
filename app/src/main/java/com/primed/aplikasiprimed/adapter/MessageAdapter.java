package com.primed.aplikasiprimed.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.primed.aplikasiprimed.model.MessageModel;
import com.primed.aplikasiprimed.R;

import java.util.List;

public class MessageAdapter extends RecyclerView.Adapter<MessageAdapter.MessageViewHolder> {

    private final List<MessageModel> messageList;
    private final Context context;

    public MessageAdapter(Context context, List<MessageModel> messageList) {
        this.context = context;
        this.messageList = messageList;
    }

    @Override
    public int getItemViewType(int position) {
        return messageList.get(position).getSenderType();
    }

    @NonNull
    @Override
    public MessageViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        if (viewType == MessageModel.TYPE_USER) {
            // Layout pesan yang dikirim oleh pengguna (Kanan)
            view = LayoutInflater.from(context).inflate(R.layout.item_chat_message_user, parent, false);
        } else {
            // Layout pesan yang dikirim oleh dokter (Kiri)
            view = LayoutInflater.from(context).inflate(R.layout.item_chat_message_doctor, parent, false);
        }
        return new MessageViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MessageViewHolder holder, int position) {
        MessageModel model = messageList.get(position);
        holder.tvContent.setText(model.getContent());
        holder.tvTimestamp.setText(model.getTimestamp());
    }

    @Override
    public int getItemCount() {
        return messageList.size();
    }

    // Metode untuk menambahkan pesan baru
    public void addMessage(MessageModel message) {
        messageList.add(message);
        notifyItemInserted(messageList.size() - 1);
        // Penting: Scroll ke pesan terbaru di Activity
    }

    // ViewHolder Class
    public static class MessageViewHolder extends RecyclerView.ViewHolder {
        final TextView tvContent;
        final TextView tvTimestamp;

        public MessageViewHolder(@NonNull View itemView) {
            super(itemView);
            tvContent = itemView.findViewById(R.id.tvMessageContent);
            tvTimestamp = itemView.findViewById(R.id.tvTimestamp);
        }
    }
}