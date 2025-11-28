package com.example.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.entity.Employee;
import com.example.service.EmployeeService;

@RestController
public class EmployeeController {
	
	@Autowired
    private EmployeeService employeeService;

    @PostMapping("body")
    public String addEmployee(@RequestBody Employee employee) {
        employeeService.addEmployee(employee);
        return "✅ Employee inserted successfully!";
    }
	}

