// File: com.primed.aplikasiprimed.database.entity.DoctorEntity.java
package com.primed.aplikasiprimed.database.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "doctors")
public class DoctorEntity {

    @PrimaryKey(autoGenerate = true)
    public int id;

    public String name;
    public String specialty; // Spesialisasi (misal: Spesialis Jantung)
    public String status;    // Status (misal: Available, Busy)
    // public String photoUrl; // Opsional: URL foto dokter

    public DoctorEntity(String name, String specialty, String status) {
        this.name = name;
        this.specialty = specialty;
        this.status = status;
    }

    // Getter
    public int getId() { return id; }
    public String getName() { return name; }
    public String getSpecialty() { return specialty; }
    public String getStatus() { return status; }
}