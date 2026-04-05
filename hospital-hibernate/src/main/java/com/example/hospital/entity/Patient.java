package com.example.hospital.entity;

import jakarta.persistence.*;

@Entity
public class Patient {

    @Id
    private int patientId;

    private String patientName;
    private int age;
    private String gender;
    private String disease;

    // ✅ Default constructor (REQUIRED)
    public Patient() {
    }

    // ✅ Parameterized constructor
    public Patient(int patientId, String patientName, int age, String gender, String disease) {
        this.patientId = patientId;
        this.patientName = patientName;
        this.age = age;
        this.gender = gender;
        this.disease = disease;
    }

    // getters & setters
    public int getPatientId() { return patientId; }
    public void setPatientId(int patientId) { this.patientId = patientId; }

    public String getPatientName() { return patientName; }
    public void setPatientName(String patientName) { this.patientName = patientName; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public String getDisease() { return disease; }
    public void setDisease(String disease) { this.disease = disease; }
}