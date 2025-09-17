package com.employee_leave_Management_System.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RestController;
import com.employee_leave_Management_System.service.AdminsService;

@RestController

public class AdminController {

	@Autowired
	private AdminsService service;

	@GetMapping("/api/leaves/pending")
	public Object getPendingLeaves() {
		return service.getPendingLeaves();
	}

	@PutMapping("/api/leaves/{id}/approve")
	public String approveLeave(@PathVariable int id) {
		return service.approveLeave(id);
	}

	@PutMapping("/api/leaves/{id}/reject")
	public String rejectLeave(@PathVariable int id) {
		return service.rejectLeave(id);
	}
}
