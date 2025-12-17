package com.example.controller;

import java.util.List;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.Controller;
import com.example.entity.Employee;
import com.example.service.EmployeeService;

public class ListController implements Controller {

    private EmployeeService employeeService;
    public void setEmployeeService(EmployeeService s) { this.employeeService = s; }

    @Override
    public ModelAndView handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {
        List<Employee> list = employeeService.getAll();
        return new ModelAndView("employee-list", "employees", list);
    }
}
