package com.employee_leave_Management_System.dao;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import com.employee_leave_Management_System.entity.Employee;
import com.employee_leave_Management_System.entity.LeaveRequest;

@Repository
public class LeaveDao {

	@Autowired
	private SessionFactory factory;

	public Employee getEmployeeById(int empId) {
		Session session = factory.openSession();
		session.beginTransaction().commit();
		return session.get(Employee.class, empId);
	}

	public void saveLeave(LeaveRequest leave) {
		Session session = factory.openSession();
		session.save(leave);
		session.beginTransaction().commit();
	}

	public List<LeaveRequest> getLeavesByEmployee(Employee emp) {
		Session session = factory.openSession();
		session.beginTransaction().commit();
		return session.createQuery("from LeaveRequest where employee = :emp").setParameter("emp", emp).list();

	}
}
