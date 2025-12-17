package com.example.controller;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.Controller;
import com.example.entity.Employee;
import com.example.service.EmployeeService;

public class SaveController implements Controller {

    private EmployeeService employeeService;
    public void setEmployeeService(EmployeeService s) { this.employeeService = s; }

    @Override
    public ModelAndView handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String salaryStr = request.getParameter("salary");
        Double salary = null;
        try {
            salary = salaryStr != null && !salaryStr.isEmpty() ? Double.valueOf(salaryStr) : null;
        } catch (NumberFormatException e) { salary = null; }

        Employee e = new Employee();
        e.setName(name);
        e.setEmail(email);
        e.setSalary(salary);

        employeeService.save(e);
        return new ModelAndView("redirect:/list");
    }
}
