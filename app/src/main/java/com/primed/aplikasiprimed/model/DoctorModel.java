package com.primed.aplikasiprimed.model;

public class DoctorModel {
    private final String name;

    private final String specialty;
    private final int profileResId; // Resource ID untuk gambar profil (opsional)

    public DoctorModel(String name, String specialization, int profileResId) {
        this.name = name;
        this.specialty = specialization;
        this.profileResId = profileResId;
    }

    public String getName() { return name; }
    public String getSpecialty() { return specialty; }
    public int getProfileResId() { return profileResId; }
}