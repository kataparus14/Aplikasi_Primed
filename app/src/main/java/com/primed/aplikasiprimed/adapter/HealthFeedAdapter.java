// File: com.primed.aplikasiprimed.adapter.HealthFeedAdapter.java
package com.primed.aplikasiprimed.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.primed.aplikasiprimed.R;
import com.primed.aplikasiprimed.database.entity.ArticleEntity; // Pastikan menggunakan Entity
// Hapus import com.primed.aplikasiprimed.model.ArticleModel; jika tidak digunakan

import java.util.ArrayList;
import java.util.List;

public class HealthFeedAdapter extends RecyclerView.Adapter<HealthFeedAdapter.ArticleViewHolder> {

    private final Context context;
    private List<ArticleEntity> articleList = new ArrayList<>(); // Menggunakan Entity
    private final OnArticleClickListener listener;

    /**
     * PERBAIKAN KRUSIAL: Interface harus menggunakan ArticleEntity
     * Jika Anda sebelumnya menggunakan ArticleModel di sini, itulah sumber error.
     */
    public interface OnArticleClickListener {
        void onArticleClick(ArticleEntity article);
    }

    /**
     * Constructor yang Diharapkan: Hanya Context dan Listener
     */
    public HealthFeedAdapter(Context context, OnArticleClickListener listener) {
        this.context = context;
        this.listener = listener;
        // List data diinisialisasi sebagai ArrayList kosong di atas
    }

    /**
     * Metode untuk menerima data LiveData dari ViewModel
     */
    public void setData(List<ArticleEntity> newArticles) {
        if (newArticles != null) {
            this.articleList = newArticles;
            notifyDataSetChanged();
        }
    }


    @NonNull
    @Override
    public ArticleViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_health_feed, parent, false);
        return new ArticleViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ArticleViewHolder holder, int position) {
        final ArticleEntity article = articleList.get(position); // Menggunakan Entity

        // 1. Binding Data
        if (holder.tvTitle != null) {
            // ASUMSI: ArticleEntity memiliki getName() atau getTitle()
            holder.tvTitle.setText(String.valueOf(article.getName()));
        }

        String excerpt = article.getContent();
        if (excerpt != null) {
            if (excerpt.length() > 100) {
                excerpt = excerpt.substring(0, 100) + "...";
            }
        } else {
            excerpt = "";
        }
        if (holder.tvExcerpt != null) {
            holder.tvExcerpt.setText(excerpt);
        }

        // 2. Setup Listener (Menggunakan ArticleEntity)
        holder.itemView.setOnClickListener(v -> listener.onArticleClick(article));
        if (holder.tvReadMore != null) {
            holder.tvReadMore.setOnClickListener(v -> listener.onArticleClick(article));
        }
    }

    @Override
    public int getItemCount() {
        return articleList.size();
    }

    // ==============================================
    // INNER CLASS: VIEWHOLDER
    // ==============================================
    public static class ArticleViewHolder extends RecyclerView.ViewHolder {

        TextView tvTitle;
        TextView tvExcerpt;
        ImageView ivThumbnail;
        TextView tvReadMore;

        public ArticleViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvArticleTitle);
            tvExcerpt = itemView.findViewById(R.id.tvArticleExcerpt);
            ivThumbnail = itemView.findViewById(R.id.ivThumbnail);
            tvReadMore = itemView.findViewById(R.id.tvReadMore);
        }
    }
}