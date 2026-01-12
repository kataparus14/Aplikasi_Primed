package com.primed.aplikasiprimed.model; // Ganti dengan package Anda

public class RiwayatModel {
    private String tanggal;
    private String deskripsi;
    private int statusColorResId;

    public RiwayatModel(String tanggal, String deskripsi, int statusColorResId) {
        this.tanggal = tanggal;
        this.deskripsi = deskripsi;
        this.statusColorResId = statusColorResId;
    }

    // Getters
    public String getTanggal() { return tanggal; }
    public String getDeskripsi() { return deskripsi; }
    public int getStatusColorResId() { return statusColorResId; }
}