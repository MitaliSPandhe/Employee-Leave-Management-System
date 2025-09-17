package com.employee_leave_Management_System.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.employee_leave_Management_System.entity.LeaveRequest;
import com.employee_leave_Management_System.service.LeaveService;

@RestController
public class LeaveController {

	@Autowired
	private LeaveService service;

	@PostMapping("/api/leaves/apply")
	public String applyLeave(@RequestBody LeaveRequest request) {
		return service.applyLeave(request);
	}

	@GetMapping("/api/leaves/mine")
	public List<LeaveRequest> getLeavesByEmployee(@RequestParam int empId) {
		return service.getLeavesByEmployee(empId);
	}
}
