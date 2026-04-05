package com.example.hospital.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import com.example.hospital.entity.Appointment;

import java.util.List;

public interface AppointmentRepository extends JpaRepository<Appointment, Integer> {

    @Query("from Appointment order by consultationFee asc")
    List<Appointment> sortByFeeAsc();

    @Query("from Appointment order by consultationFee desc")
    List<Appointment> sortByFeeDesc();

    @Query("from Appointment order by appointmentDate desc")
    List<Appointment> sortByDate();

    @Query("select department, count(*) from Appointment group by department")
    List<Object[]> groupByDepartment();

    @Query("from Appointment where consultationFee between :min and :max")
    List<Appointment> filterByFee(double min, double max);
}