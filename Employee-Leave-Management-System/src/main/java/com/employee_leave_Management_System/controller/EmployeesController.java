package com.employee_leave_Management_System.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.employee_leave_Management_System.entity.Employee;
import com.employee_leave_Management_System.service.EmployeeService;

@RestController
public class EmployeesController {

	@Autowired
	EmployeeService service;

	@PostMapping("/register/employee")
	public String register(@RequestBody Employee employee) {
		return service.register(employee);
	}

}
