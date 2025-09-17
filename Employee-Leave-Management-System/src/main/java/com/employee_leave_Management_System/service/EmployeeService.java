package com.employee_leave_Management_System.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.employee_leave_Management_System.dao.EmployeeDao;
import com.employee_leave_Management_System.entity.Employee;

@Service
public class EmployeeService {

	@Autowired
	EmployeeDao dao;

	public String register(Employee employee) {
		boolean isRegistered = dao.register(employee);

		if (isRegistered) {
			return "Registration Successfull....!!";
		} else {
			return "Registration Failed....!!";
		}
	}

}
