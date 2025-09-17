package com.employee_leave_Management_System.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.employee_leave_Management_System.dao.AdminsDao;
import com.employee_leave_Management_System.entity.LeaveRequest;
import com.employee_leave_Management_System.enums.LeaveStatus;

@Service
public class AdminsService {

	@Autowired
	private AdminsDao dao;

	public Object getPendingLeaves() {
		List<LeaveRequest> pending = dao.getPendingLeaves();
		if (pending.isEmpty()) {
			return "No pending leave requests found";
		}
		return pending;
	}

	public String approveLeave(int leaveId) {
		LeaveRequest leave = dao.getLeaveById(leaveId);
		if (leave == null) {
			return "Leave request not found with id: " + leaveId;
		}

		dao.updateLeaveStatus(leaveId, LeaveStatus.APPROVED);
		return "Leave approved successfully!";
	}

	public String rejectLeave(int leaveId) {
		LeaveRequest leave = dao.getLeaveById(leaveId);
		if (leave == null) {
			return "Leave request not found with id: " + leaveId;
		}

		dao.updateLeaveStatus(leaveId, LeaveStatus.REJECTED);
		return "Leave rejected successfully!";
	}
}
