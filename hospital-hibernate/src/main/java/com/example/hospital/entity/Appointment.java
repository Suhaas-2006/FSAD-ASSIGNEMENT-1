package com.example.hospital.entity;

import jakarta.persistence.*;
import java.util.Date;

@Entity
public class Appointment {

    @Id
    private int appointmentId;

    private String doctorName;
    private String department;

    @Temporal(TemporalType.DATE)
    private Date appointmentDate;

    private double consultationFee;

    @ManyToOne
    @JoinColumn(name = "patient_id")
    private Patient patient;

    // ✅ Default constructor (REQUIRED)
    public Appointment() {
    }

    // ✅ Parameterized constructor
    public Appointment(int appointmentId, String doctorName, String department,
                       Date appointmentDate, double consultationFee, Patient patient) {
        this.appointmentId = appointmentId;
        this.doctorName = doctorName;
        this.department = department;
        this.appointmentDate = appointmentDate;
        this.consultationFee = consultationFee;
        this.patient = patient;
    }

    // getters & setters
    public int getAppointmentId() { return appointmentId; }
    public void setAppointmentId(int appointmentId) { this.appointmentId = appointmentId; }

    public String getDoctorName() { return doctorName; }
    public void setDoctorName(String doctorName) { this.doctorName = doctorName; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public Date getAppointmentDate() { return appointmentDate; }
    public void setAppointmentDate(Date appointmentDate) { this.appointmentDate = appointmentDate; }

    public double getConsultationFee() { return consultationFee; }
    public void setConsultationFee(double consultationFee) { this.consultationFee = consultationFee; }

    public Patient getPatient() { return patient; }
    public void setPatient(Patient patient) { this.patient = patient; }
}