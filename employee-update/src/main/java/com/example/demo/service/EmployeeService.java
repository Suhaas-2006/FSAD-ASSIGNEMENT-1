package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Employee;
import com.example.demo.repository.EmployeeRepository;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository repo;

    public Employee updateRole(int id, String newRole) {
        Employee emp = repo.findById(id).orElse(null);

        if (emp != null) {
            emp.setRole(newRole);
            return repo.save(emp);
        }
        return null;
    }
}