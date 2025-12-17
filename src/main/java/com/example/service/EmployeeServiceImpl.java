package com.example.service;

import java.util.List;
import com.example.entity.Employee;
import com.example.dao.EmployeeDao;

public class EmployeeServiceImpl implements EmployeeService {

    private EmployeeDao employeeDao;

    public void setEmployeeDao(EmployeeDao dao) {
        this.employeeDao = dao;
    }

    @Override
    public void save(Employee emp) {
        employeeDao.save(emp);
    }

    @Override
    public List<Employee> getAll() {
        return employeeDao.getAll();
    }
}
