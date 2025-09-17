package com.employee_leave_Management_System.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.employee_leave_Management_System.dao.LeaveDao;
import com.employee_leave_Management_System.entity.Employee;
import com.employee_leave_Management_System.entity.LeaveRequest;
import com.employee_leave_Management_System.enums.LeaveStatus;


@Service
public class LeaveService {

    @Autowired
    private LeaveDao dao;

    public String applyLeave(LeaveRequest request) {
    	 try {
             Employee emp = dao.getEmployeeById(request.getEmployee().getId());
             if (emp == null) {
                 return "Employee not found with id: " + request.getEmployee().getId();
             }

             if (request.getStartDate().isAfter(request.getEndDate())) {
                 return "Start date must be before end date";
             }

             request.setEmployee(emp);
             request.setStatus(LeaveStatus.PENDING);
             dao.saveLeave(request);

             return "Leave applied successfully!";
         } catch (Exception e) {
             return "Server Error";
         }
    }

    public List<LeaveRequest> getLeavesByEmployee(int empId) {
        Employee emp = dao.getEmployeeById(empId);
        if (emp == null) {
            throw new RuntimeException("Employee not found");
        }
        return dao.getLeavesByEmployee(emp);
    }
}
