package com.primed.aplikasiprimed.model;

import java.io.Serializable; // Penting untuk mengirim objek melalui Intent (jika diperlukan)

// Pastikan kelas ini mengimplementasikan Serializable jika Anda ingin mengirim seluruh objek
public class ArticleModel implements Serializable {

    private String title;
    private String author;
    private String content;
    private String date;

    // KRUSIAL: KONSTRUKTOR 4 PARAMETER YANG DIGUNAKAN DI ArticleListActivity
    public ArticleModel(String title, String author, String content, String date) {
        this.title = title;
        this.author = author;
        this.content = content;
        this.date = date;
    }

    // Metode Getter
    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getContent() {
        return content;
    }

    public String getDate() {
        return date;
    }

    // Metode Setter (Jika diperlukan, tetapi tidak wajib untuk kasus ini)
    public void setTitle(String title) {
        this.title = title;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setDate(String date) {
        this.date = date;
    }

    /**
     * Metode untuk mengambil ringkasan (excerpt) konten
     * Digunakan oleh HealthFeedAdapter untuk tvArticleExcerpt
     */
    public String getExcerpt() {
        if (content == null || content.length() < 100) {
            return content;
        }
        // Mengambil 100 karakter pertama sebagai ringkasan
        return content.substring(0, 100) + "...";
    }
}