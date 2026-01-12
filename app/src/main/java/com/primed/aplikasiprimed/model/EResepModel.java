package com.primed.aplikasiprimed.model;

public class EResepModel {
    private final String patientName;
    private final String patientId;
    private final String drugName;
    private final String dosage; // 500mg tablet, 250mg capsule, dll.
    private final int quantity;
    // Status: "Pending", "Delivered", "Processing", "Cancelled"
    private final String status;

    public EResepModel(String patientName, String patientId, String drugName, String dosage, int quantity, String status) {
        this.patientName = patientName;
        this.patientId = patientId;
        this.drugName = drugName;
        this.dosage = dosage;
        this.quantity = quantity;
        this.status = status;
    }

    // --- Getters ---
    public String getPatientName() { return patientName; }
    public String getPatientId() { return patientId; }
    public String getDrugName() { return drugName; }
    public String getDosage() { return dosage; }
    public int getQuantity() { return quantity; }
    public String getStatus() { return status; }
}