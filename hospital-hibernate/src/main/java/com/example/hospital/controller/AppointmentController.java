package com.example.hospital.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.hospital.entity.Appointment;
import com.example.hospital.service.AppointmentService;

import java.util.List;

@RestController
@RequestMapping("/appointments")
public class AppointmentController {

    @Autowired
    private AppointmentService service;

    @GetMapping("/asc")
    public List<Appointment> getAsc() {
        return service.getAppointmentsAsc();
    }

    @GetMapping("/desc")
    public List<Appointment> getDesc() {
        return service.getAppointmentsDesc();
    }

    @GetMapping("/date")
    public List<Appointment> getDate() {
        return service.getAppointmentsByDate();
    }

    @GetMapping("/group")
    public List<Object[]> group() {
        return service.getAppointmentsByDept();
    }

    @GetMapping("/fee")
    public List<Appointment> fee(
            @RequestParam double min,
            @RequestParam double max) {
        return service.getByFeeRange(min, max);
    }
}