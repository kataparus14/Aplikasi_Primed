// File: com.primed.aplikasiprimed.database.entity.UserEntity.java
package com.primed.aplikasiprimed.database.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "users")
public class UserEntity {

    // Karena hanya menyimpan satu profil, kita bisa menggunakan ID tetap
    @PrimaryKey
    public int userId = 1;

    public String name;
    public String email;
    public int healthScore; // Skor kesehatan terakhir dari kuesioner
    public long lastQuizDate; // Timestamp kapan kuesioner terakhir diisi

    public UserEntity() {
    }

    public UserEntity(String name, String email, int healthScore, long lastQuizDate) {
        this.name = name;
        this.email = email;
        this.healthScore = healthScore;
        this.lastQuizDate = lastQuizDate;
    }

    // Getter
    public int getUserId() { return userId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public int getHealthScore() { return healthScore; }
    public long getLastQuizDate() { return lastQuizDate; }

    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setHealthScore(int healthScore) { this.healthScore = healthScore; }
    public void setLastQuizDate(long lastQuizDate) { this.lastQuizDate = lastQuizDate; }
}