package com.primed.aplikasiprimed;

public class AppointmentModel {
    private final String doctorName;
    private final String specialization;
    private final String date;
    private final String time;
    // Status: "Confirmed", "Pending", "Upcoming"
    private final String status;

    public AppointmentModel(String doctorName, String specialization, String date, String time, String status) {
        this.doctorName = doctorName;
        this.specialization = specialization;
        this.date = date;
        this.time = time;
        this.status = status;
    }

    // --- Getters ---
    public String getDoctorName() { return doctorName; }
    public String getSpecialization() { return specialization; }
    public String getDate() { return date; }
    public String getTime() { return time; }
    public String getStatus() { return status; }
}