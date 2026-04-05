package com.example.hospital;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import org.springframework.context.annotation.Bean;
import org.springframework.boot.CommandLineRunner;

import java.util.Date;

import com.example.hospital.entity.Patient;
import com.example.hospital.entity.Appointment;
import com.example.hospital.repository.PatientRepository;
import com.example.hospital.repository.AppointmentRepository;

@SpringBootApplication
public class HospitalHibernateApplication {

    public static void main(String[] args) {
        SpringApplication.run(HospitalHibernateApplication.class, args);
    }

    // ✅ ADD HERE (inside class, outside main)
    @Bean
    CommandLineRunner run(PatientRepository pRepo, AppointmentRepository aRepo) {
        return args -> {

            // Patients
            Patient p1 = new Patient(1,"Ravi",25,"Male","Flu");
            Patient p2 = new Patient(2,"Anita",40,"Female","Diabetes");
            Patient p3 = new Patient(3,"Kiran",35,"Male","Heart Disease");

            pRepo.save(p1);
            pRepo.save(p2);
            pRepo.save(p3);

            // Appointments
            aRepo.save(new Appointment(1,"Dr.Smith","Cardiology",new Date(),1200,p2));
            aRepo.save(new Appointment(2,"Dr.John","Neurology",new Date(),800,p3));
            aRepo.save(new Appointment(3,"Dr.Alex","Orthopedics",new Date(),500,p1));
        };
    }
}