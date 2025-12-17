package com.example.dao;

import java.util.List;
import com.example.entity.Employee;

public interface EmployeeDao {
    void save(Employee emp);
    List<Employee> getAll();
}
