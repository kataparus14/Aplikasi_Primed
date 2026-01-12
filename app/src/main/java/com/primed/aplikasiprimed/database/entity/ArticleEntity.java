// File: com.primed.aplikasiprimed.database.entity.ArticleEntity.java
package com.primed.aplikasiprimed.database.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "articles")
public class ArticleEntity {

    @PrimaryKey(autoGenerate = true)
    public int id; // ID unik untuk setiap baris

    @ColumnInfo(name = "article_name") // Or whatever you named it in the table
    private String name;

    public String title;
    public String author;
    public String content;
    public String date;
    // Tambahkan kolom lain seperti 'imageUrl' jika diperlukan

    // Konstruktor
    public ArticleEntity(String title, String author, String content, String date) {
        this.title = title;
        this.author = author;
        this.content = content;
        this.date = date;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    public void setContent(String content) {
        this.content = content;
    }

    public void setId(int id) {
        this.id = id;
    }

    // Anda juga perlu menambahkan Getter untuk mengakses properti
    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getContent() { return content; }
    public String getDate() { return date; }


    // Catatan: Jika Anda ingin menggunakan setter, tambahkan juga di sini.
}