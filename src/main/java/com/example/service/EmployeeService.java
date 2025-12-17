package com.example.service;

import java.util.List;
import com.example.entity.Employee;

public interface EmployeeService {
    void save(Employee emp);
    List<Employee> getAll();
}
