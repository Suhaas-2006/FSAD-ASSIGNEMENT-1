package com.example.hospital.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.hospital.entity.Appointment;
import com.example.hospital.repository.AppointmentRepository;

import java.util.List;

@Service
public class AppointmentService {

    @Autowired
    private AppointmentRepository repo;

    // 🔹 Sort by fee (Ascending)
    public List<Appointment> getAppointmentsAsc() {
        return repo.sortByFeeAsc();
    }

    // 🔹 Sort by fee (Descending)
    public List<Appointment> getAppointmentsDesc() {
        return repo.sortByFeeDesc();
    }

    // 🔹 Sort by date (Latest first)
    public List<Appointment> getAppointmentsByDate() {
        return repo.sortByDate();
    }

    // 🔹 Group by department
    public List<Object[]> getAppointmentsByDept() {
        return repo.groupByDepartment();
    }

    // 🔹 Filter by fee range
    public List<Appointment> getByFeeRange(double min, double max) {
        return repo.filterByFee(min, max);
    }
}