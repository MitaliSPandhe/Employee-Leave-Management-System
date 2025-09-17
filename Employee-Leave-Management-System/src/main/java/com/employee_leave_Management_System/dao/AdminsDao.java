package com.employee_leave_Management_System.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.employee_leave_Management_System.entity.LeaveRequest;
import com.employee_leave_Management_System.enums.LeaveStatus;

@Repository
public class AdminsDao {

	@Autowired
	private SessionFactory factory;

	public List<LeaveRequest> getPendingLeaves() {
		Session session = factory.openSession();
		session.beginTransaction().commit();
		return session.createQuery("from LeaveRequest where status = :status")
				.setParameter("status", LeaveStatus.PENDING).list();
	}

	public LeaveRequest getLeaveById(int leaveId) {
		Session session = factory.openSession();
		session.beginTransaction().commit();
		return session.get(LeaveRequest.class, leaveId);
	}

	public void updateLeaveStatus(int leaveId, LeaveStatus status) {
		Session session = factory.openSession();
		LeaveRequest leave = session.get(LeaveRequest.class, leaveId);
		if (leave != null) {
			leave.setStatus(status);
			session.update(leave);
		}
		session.beginTransaction().commit();
	}
}
