package com.employee_leave_Management_System.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import com.employee_leave_Management_System.entity.Employee;

@Repository
public class EmployeeDao {

	@Autowired
	SessionFactory factory;

	public boolean register(Employee employee) {
		Session session = factory.openSession();
		session.save(employee);
		session.beginTransaction().commit();
		return true;
	}

}
